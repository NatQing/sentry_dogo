package com.nathenq.smartdogs;

import java.util.Map;
import java.util.WeakHashMap;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.monster.Enemy;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/**
 * Adds lightweight server-side behavior to vanilla tamed wolves.
 *
 * <p>No custom entities, sounds, textures, or network messages are needed: the
 * server moves the vanilla wolf and broadcasts its vanilla alert sound.</p>
 */
@EventBusSubscriber(modid = SmartDogs.MOD_ID)
public final class DogBehaviorHandler {
    private static final double OWNER_SEARCH_RADIUS = 32.0D;
    private static final double ALERT_RADIUS = 10.0D;
    private static final double CLOSE_FOLLOW_DISTANCE_SQUARED = 3.5D * 3.5D;
    private static final double FOLLOW_SPEED = 1.25D;
    private static final int UPDATE_INTERVAL_TICKS = 10;
    private static final int BARK_COOLDOWN_TICKS = 80;

    private static final Map<Wolf, Integer> LAST_BARK_TICKS = new WeakHashMap<>();

    private DogBehaviorHandler() {
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)
                || player.tickCount % UPDATE_INTERVAL_TICKS != 0) {
            return;
        }

        var nearbyWolves = player.serverLevel().getEntitiesOfClass(
                Wolf.class,
                player.getBoundingBox().inflate(OWNER_SEARCH_RADIUS),
                wolf -> wolf.isAlive() && wolf.isTame() && wolf.isOwnedBy(player));

        for (Wolf wolf : nearbyWolves) {
            alertToNearbyHostiles(wolf);
            followOwnerMoreClosely(wolf, player);
        }
    }

    private static void alertToNearbyHostiles(Wolf wolf) {
        boolean hostileNearby = !wolf.level().getEntitiesOfClass(
                LivingEntity.class,
                wolf.getBoundingBox().inflate(ALERT_RADIUS),
                entity -> entity instanceof Enemy && entity.isAlive()).isEmpty();

        if (!hostileNearby) {
            return;
        }

        int lastBark = LAST_BARK_TICKS.getOrDefault(wolf, Integer.MIN_VALUE / 2);
        if (wolf.tickCount - lastBark >= BARK_COOLDOWN_TICKS) {
            wolf.playSound(
                    SoundEvents.WOLF_GROWL,
                    1.0F,
                    0.9F + wolf.getRandom().nextFloat() * 0.2F);
            LAST_BARK_TICKS.put(wolf, wolf.tickCount);
        }
    }

    private static void followOwnerMoreClosely(Wolf wolf, ServerPlayer owner) {
        if (wolf.isOrderedToSit()
                || wolf.isPassenger()
                || wolf.isLeashed()
                || wolf.getTarget() != null
                || wolf.distanceToSqr(owner) <= CLOSE_FOLLOW_DISTANCE_SQUARED) {
            return;
        }

        wolf.getNavigation().moveTo(owner, FOLLOW_SPEED);
    }
}
