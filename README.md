# Tra Client — Minecraft Java 1.21.11 / Fabric

Starter client-side mod project. It creates a custom dark/red settings menu opened by **M** or closed by **M / Esc**.

## Included
- Fabric client entrypoint and M keybind
- Custom Tra Client menu screen
- Toggle UI for compact HUD, FPS display, nametag display, low particles and PvP info
- Java 21 and Minecraft 1.21.11 project configuration

## Build on Windows
1. Install Minecraft Java 1.21.11 and Fabric Loader for 1.21.11.
2. Install **Java 21 JDK** and Gradle (or open the folder in IntelliJ IDEA and import as a Gradle project).
3. In this folder run `gradle build`.
4. The mod jar will be in `build/libs/tra-client-0.1.0.jar`.
5. Put the jar in `.minecraft/mods` and launch the Fabric 1.21.11 profile. Fabric API for 1.21.11 must also be installed.

## Important
This is a source starter, not a prebuilt tested JAR. The toggle UI is wired to settings fields; actual FPS/render optimizations and HUD overlays need to be implemented in follow-up code. It intentionally does not include server-cheating features such as aim assistance, reach hacks, or automated combat.

## Project versions
- Minecraft: 1.21.11
- Yarn mappings: 1.21.11+build.3
- Fabric Loader: 0.18.4
- Fabric API: 0.141.7+1.21.11
- Java: 21
