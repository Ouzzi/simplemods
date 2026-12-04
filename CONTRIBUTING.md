# Contributing to Simple Mods

Thank you for your interest. The Simple Mods are **source-available, all rights reserved** (see `LICENSE`,
SPDX `LicenseRef-SimpleMods-ARR`). Pull requests are welcome under the following rules.

## Contributor License Agreement (required)

Every contributor must agree to the [Contributor License Agreement](CLA.md) before a pull request can be merged.
You keep your copyright; you grant the Author the rights listed in the CLA, including the right to relicense.

How to sign: open your pull request, then post this comment once:

    I have read the CLA Document and I hereby sign the CLA

The `CLA` check (`.github/workflows/cla.yml`) records the signature and turns green. One signature covers all your
future pull requests to this repository. Pull requests without a signature are not merged.

## What to contribute

- Bug fixes, translations, tests, documentation; for larger features open an issue first.
- No Minecraft/Mojang assets and no third-party code or art whose license does not allow it. Flag any third-party
  material in the pull request.
- Keep every module playable on its own: a mod may use another Simple mod only when it declares that dependency, and
  optional integrations must not break the game when the other mod is missing.

## Issues

Use the issue templates (bug report, feature request, compatibility report). Security problems: see `SECURITY.md`,
never in a public issue.

## Build and test before you open a pull request

    ./gradlew :mc26_3:fabric:jar                     # SimpleBuilding, Fabric 26.3
    ./gradlew :modules:<id>:fabric:jar               # a single module

Test the change in a game and describe in the pull request what you tried.

## Build setup

- Java 25 (Temurin or Zulu); Gradle comes with `gradlew`, nothing else to install for it.
- Python 3.8+ with Pillow and numpy (`python3 -m pip install pillow numpy`, Windows `py -3 -m pip install pillow numpy`).
- Textures and sounds derived from Vanilla are not part of the repository. The build draws them locally from the
  Minecraft 26.3 client jar, which Gradle downloads on the first 26.3 build (the official launcher's
  `versions/26.3/26.3.jar` also counts). Without Python or the jar the build still finishes but ships grey checker
  placeholders and prints a `GREY PLACEHOLDER TEXTURES` error block; install the requirements and build again.

## Kurz auf Deutsch

Beiträge sind willkommen, aber nur mit unterschriebener [CLA](CLA.md): im Pull Request einmal den Satz oben als
Kommentar posten. Keine Mojang-Assets, keine fremden Inhalte ohne passende Lizenz.
