# Smart Dogs

A small NeoForge mod for Minecraft Java 1.21.1 that improves tamed wolves
without adding any new assets.

## Behavior

- A tamed wolf growls to alert its owner when a hostile mob comes within 10
  blocks. Alerts have a four-second cooldown so a group of mobs does not create
  continuous noise.
- A standing tamed wolf starts moving toward its owner at 3.5 blocks instead of
  waiting for vanilla's larger follow distance.
- Sitting, leashed, mounted, and actively fighting wolves are left alone.
- All logic runs on the server, so the mod works in single-player and on
  dedicated servers. Clients joining a modded server should also install it so
  their mod list matches.

## Build

Install a Java 21 JDK, then run:

```sh
./gradlew build
```

The installable JAR is created at `build/libs/smartdogs-1.0.0.jar`.

## Install

Install NeoForge 21.1.235 or newer for Minecraft 1.21.1, then copy the built JAR
into the game's `mods` directory.
