# Credits and provenance

## Sounds and music

The sound effects and music listed below were made by the author for the Simple Mods. They are distributed
with the mods under the project license (`LICENSE`, LicenseRef-SimpleMods-ARR).

| Mod | Folder | Content |
|---|---|---|
| Simple Mobs | `modules/simplemobs/shared/resources/assets/simplemobs/sounds/entity/hollow_howler`, `.../sounds/item/trumpet` | Hollow Howler voice takes, trumpet samples |
| Simple Music | `modules/simplemusic/shared/resources/assets/simplemusic/sounds/records`, `.../sounds/press` | ten music discs (six structure discs; four shop discs with A- and B-side from 12.11.2026: browsing_bossa, coin_lounge, window_shopping, bargain_bin; the bargain_bin B-side is a medley of two takes), press sounds |
| Simple Dinos | `modules/simpledinos/shared/resources/assets/simpledinos/sounds/entity` (trex, triceratops, stegosaurus, parasaurolophus) | dinosaur voices: ambient, hurt, death, roar/angry, two takes each; not the `utahraptor` folder, which is synthesized by `tools/sounds/make_raptor_sounds.py` |
| Simple Animals | `modules/simpleanimals/shared/resources/assets/simpleanimals/sounds/entity` (deer, hedgehog) | deer and hedgehog voices: ambient, hurt, death (deer); ambient, hurt, death, curl up, uncurl (hedgehog); two takes each |
| Simple Lib | `modules/simplelib/shared/resources/assets/simplelib/sounds/legendary1.ogg`, `legendary2.ogg` | legendary choir sounds |
| Simple Fun | `modules/simplefun/shared/resources/assets/simplefun/sounds/toys` (squeak1-2, clap1-2) | rubber duck squeak and high-five clap; all other Simple Fun sounds are Vanilla events |
| Simple Layers | `modules/simplelayers/shared/resources/assets/simplelayers/sounds/ambient` (backrooms_hum, backrooms_knock1-3, cloud_sea_wind, listener_steps1-2), `.../sounds/block` (neon_buzz1-2) | nine layer ambience and block sounds |
| Simple Ores | `modules/simpleores/shared/resources/assets/simpleores/sounds/block/tin` (cry1-2), `.../sounds/block/astralit_lamp`, `.../sounds/block/nihilith_lamp` | the "tin cry" crackle of the tin blocks, lamp sounds of the Astralit and Nihilith lamps; all other metal sounds are Vanilla events referenced by name at other pitches |
| Simple Building (26.3 overlay) | `mc26_3/overlay/resources/assets/simplebuilding/sounds/records` | record tracks |

All other sounds are procedurally synthesized by scripts in `tools/sounds/` (own work, covered by the project license) or are Minecraft events
reused by name (no Mojang audio files are included).

## Textures

Textures are our own pixel art, or are derived from Minecraft textures at build time only: such outputs are listed in
`tools/textures/vanilla_derived.py`, are generated from the local client jar and are never committed. The current
repository state contains no Mojang textures or sounds (older commits of the unpublished 1.21.11 line did; a few
functional JSON files such as block models or tags can match Vanilla byte for byte). Large listing icons (`docs/release/icons`) are 128 and 512 px nearest-neighbour
copies of our own 16x16 mod icons (`tools/textures/mod_icons_large.py`).

## Libraries

Fabric API (Apache-2.0), Fabric Loader, Cloth Config (LGPL-3.0, optional), Mod Menu (MIT, optional) and, for the other
loaders, NeoForge / Forge and their config APIs, as declared in the mods' dependency metadata. JEI is used only as a
compile-time plugin API. Their licenses stay with their authors.

## Project license

The Simple Mods are source-available, all rights reserved (`LICENSE`, SPDX `LicenseRef-SimpleMods-ARR`); releases
before its effective date stay CC0 1.0. Contributions only under the [CLA](CLA.md), see `CONTRIBUTING.md`.

## Deutsch (Kurzfassung)

Klänge und Musik der Tabelle oben wurden vom Autor für die Simple Mods erstellt und stehen unter der
Projektlizenz. Texturen sind eigene Pixelkunst oder werden erst beim
Bauen aus Minecraft-Texturen abgeleitet (nie eingecheckt); keine Mojang-Assets im Repository. Bibliotheken
(Fabric API, Cloth Config, Mod Menu usw.) behalten ihre eigenen Lizenzen. Die Mods selbst: alle Rechte vorbehalten,
Quelltext einsehbar (`LICENSE`, Erläuterung `docs/release/LIZENZ-ERKLAERUNG.md`); ältere Versionen bleiben CC0.
