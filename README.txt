Everything Burns – Fabric 1.21.1 (source project)

What it does:
At mod initialization, it iterates over registered blocks and adds each to Fabric's FlammableBlockRegistry with burn=5 and spread=20 (the standard vanilla wooden-plank values).

Build requirements:
- Java 21
- Gradle 8.10.2 or compatible Gradle 8.x
- Internet access for Gradle to download Fabric Loom, Minecraft mappings, Fabric Loader and Fabric API

Build:
1. Open a terminal in this project folder.
2. Run: gradle build
3. The remapped mod JAR will be in build/libs/.

Install:
Put the resulting JAR in .minecraft/mods. Install Fabric Loader and Fabric API for Minecraft 1.21.1.

WARNING:
This can destroy builds and parts of worlds, including blocks that normally cannot burn. Test in a separate world and make a backup first. It assigns flammability values; fire still follows Minecraft's normal tick and spread rules, so blocks do not all ignite instantly.
