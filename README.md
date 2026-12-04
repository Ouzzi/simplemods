# Simple Mods

A family of 60 Minecraft mods for building, crafting, the world and quality of life. Every mod can be played on
its own next to Vanilla; the super mods (SimpleBuilding, Simple Quality of Life, Simple Aesthetics, Simple Optimization)
bundle the mods that belong together.

- Website: https://simplemods.de/
- Wiki (every item, block, recipe and config option): https://wiki.simplemods.de/
- Downloads: Modrinth and CurseForge, linked from https://simplemods.de/
- Report a bug: https://simplemods.de/bugs
- License: https://simplemods.de/license

Current release: **v2.0.0-beta.1** (beta) for Minecraft 26.3 on Fabric.

## License

The Simple Mods are **source-available, all rights reserved** ([LICENSE](LICENSE), SPDX `LicenseRef-SimpleMods-ARR`).
You may read the code, play the mods (also on servers) and include them in modpacks that download them from Modrinth or
CurseForge. Re-uploading, forks and derived releases need written permission. Contributions are welcome under the
[Contributor License Agreement](CLA.md); see [CONTRIBUTING.md](CONTRIBUTING.md). Credits for third-party material:
[CREDITS.md](CREDITS.md).

## Building

Java 25 and the Gradle wrapper:

    ./gradlew :mc26_3:fabric:jar          # SimpleBuilding for Fabric 26.3
    ./gradlew :modules:<id>:fabric:jar    # one mod, e.g. :modules:simpleores:fabric:jar

Some textures and sounds are drawn from the local Minecraft client at build time (they are not part of this
repository). Without Python 3 with Pillow and numpy the build uses grey placeholders and says so at the end.

## The mods

| Mod | ID |
|---|---|
| [SimpleBuilding](https://wiki.simplemods.de/simplebuilding/) | `simplebuilding` |
| [Simple Money](https://wiki.simplemods.de/simplemoney/) | `simplemoney` |
| [Simple Riding](https://wiki.simplemods.de/simpleriding/) | `simpleriding` |
| [Simple Models](https://wiki.simplemods.de/simplemodels/) | `simplemodels` |
| [Simple Fun](https://wiki.simplemods.de/simplefun/) | `simplefun` |
| [Simple Visuals](https://wiki.simplemods.de/simplevisuals/) | `simplevisuals` |
| [Simple Sounds](https://wiki.simplemods.de/simplesounds/) | `simplesounds` |
| [Simple Quality of Life](https://wiki.simplemods.de/simplequalityoflife/) | `simplequalityoflife` |
| [Simple Tweaks](https://wiki.simplemods.de/simpletweaks/) | `simpletweaks` |
| [Simple Dimensions](https://wiki.simplemods.de/simpledimensions/) | `simpledimensions` |
| [Simple Sandwiches](https://wiki.simplemods.de/simplesandwiches/) | `simplesandwiches` |
| [SimpleLib](https://wiki.simplemods.de/simplelib/) | `simplelib` |
| [Simple Interfaces](https://wiki.simplemods.de/simpleinterfaces/) | `simpleinterfaces` |
| [Simple Maps](https://wiki.simplemods.de/simplemaps/) | `simplemaps` |
| [Simple Livemap](https://wiki.simplemods.de/simplelivemap/) | `simplelivemap` |
| [Simple Trims](https://wiki.simplemods.de/simpletrims/) | `simpletrims` |
| [Simple Mobs](https://wiki.simplemods.de/simplemobs/) | `simplemobs` |
| [Simple Weather](https://wiki.simplemods.de/simpleweather/) | `simpleweather` |
| [Simple Movement](https://wiki.simplemods.de/simplemovement/) | `simplemovement` |
| [Simple Tools](https://wiki.simplemods.de/simpletools/) | `simpletools` |
| [Simple Farming](https://wiki.simplemods.de/simplefarming/) | `simplefarming` |
| [Simple Mob Manners](https://wiki.simplemods.de/simplemobmanners/) | `simplemobmanners` |
| [Simple Loot](https://wiki.simplemods.de/simpleloot/) | `simpleloot` |
| [Simple Questionary](https://wiki.simplemods.de/simplequestionary/) | `simplequestionary` |
| [Simple Aesthetics](https://wiki.simplemods.de/simpleaesthetics/) | `simpleaesthetics` |
| [Simple End Dragon Fight](https://wiki.simplemods.de/simpleenddragonfight/) | `simpleenddragonfight` |
| [Simple End](https://wiki.simplemods.de/simpleend/) | `simpleend` |
| [Simple Respawn](https://wiki.simplemods.de/simplerespawn/) | `simplerespawn` |
| [Simple Beacons](https://wiki.simplemods.de/simplebeacons/) | `simplebeacons` |
| [Simple Ovens](https://wiki.simplemods.de/simpleovens/) | `simpleovens` |
| [Simple Mobheads](https://wiki.simplemods.de/simplemobheads/) | `simplemobheads` |
| [Simple Shops](https://wiki.simplemods.de/simpleshops/) | `simpleshops` |
| [Simple Wanderers](https://wiki.simplemods.de/simplewanderers/) | `simplewanderers` |
| [Simple Stats](https://wiki.simplemods.de/simplestats/) | `simplestats` |
| [Simple Blocks](https://wiki.simplemods.de/simpleblocks/) | `simpleblocks` |
| [Simple Crucibles](https://wiki.simplemods.de/simplecrucibles/) | `simplecrucibles` |
| [Simple Octets](https://wiki.simplemods.de/simpleoctets/) | `simpleoctets` |
| [Simple Hammers](https://wiki.simplemods.de/simplehammers/) | `simplehammers` |
| [Simple Optimization](https://wiki.simplemods.de/simpleoptimization/) | `simpleoptimization` |
| [Simple Opt Render](https://wiki.simplemods.de/simpleoptrender/) | `simpleoptrender` |
| [Simple Opt Memory](https://wiki.simplemods.de/simpleoptmemory/) | `simpleoptmemory` |
| [Simple Opt Server](https://wiki.simplemods.de/simpleoptserver/) | `simpleoptserver` |
| [Simple Storage](https://wiki.simplemods.de/simplestorage/) | `simplestorage` |
| [Simple Music](https://wiki.simplemods.de/simplemusic/) | `simplemusic` |
| [Simple Lights](https://wiki.simplemods.de/simplelights/) | `simplelights` |
| [Simple Gadgets](https://wiki.simplemods.de/simplegadgets/) | `simplegadgets` |
| [Simple Earth](https://wiki.simplemods.de/simpleearth/) | `simpleearth` |
| [Simple Challenges](https://wiki.simplemods.de/simplechallenges/) | `simplechallenges` |
| [Simple Animals](https://wiki.simplemods.de/simpleanimals/) | `simpleanimals` |
| [Simple Dinosaurs](https://wiki.simplemods.de/simpledinos/) | `simpledinos` |
| [Simple Ores](https://wiki.simplemods.de/simpleores/) | `simpleores` |
| [Simple Machines](https://wiki.simplemods.de/simplemachines/) | `simplemachines` |
| [Simple Arrows](https://wiki.simplemods.de/simplearrows/) | `simplearrows` |
| [Simple Resonance](https://wiki.simplemods.de/simpleresonance/) | `simpleresonance` |
| [Simple Foundry](https://wiki.simplemods.de/simplefoundry/) | `simplefoundry` |
| [Simple Enchanting](https://wiki.simplemods.de/simpleenchanting/) | `simpleenchanting` |
| [Simple Pads](https://wiki.simplemods.de/simplepads/) | `simplepads` |
| [Simple Building Tools](https://wiki.simplemods.de/simplebuildingtools/) | `simplebuildingtools` |
| [Simple Chisels](https://wiki.simplemods.de/simplechisels/) | `simplechisels` |
| [Simple Slabs](https://wiki.simplemods.de/simpleslabs/) | `simpleslabs` |

Minecraft is a trademark of Mojang/Microsoft. This project is not affiliated with Mojang or Microsoft.
