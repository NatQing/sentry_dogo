# Smarter Dogs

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
  dedicated servers. Because it adds no client assets or network protocol,
  vanilla clients can join a server that has the mod installed.
- The behavior check runs only twice per second and only searches around each
  player, keeping the cost low even on dedicated servers.

## Build

Install a Java 21 JDK, then run:

```sh
./gradlew build
```

The installable JAR is created at `build/libs/smarterdogs-1.0.0.jar`.

## Install

Install any stable NeoForge 21.1 release for Minecraft 1.21.1, then copy the
built JAR into the game's `mods` directory. The project compiles against
NeoForge 21.1.235 but does not require that specific patch release at runtime.
