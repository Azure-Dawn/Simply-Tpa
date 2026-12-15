# Simply TPA

A LabyMod 4 addon built on the official, current LabyMod addon-template structure.

## Commands

- `/stpa <Spieler>` sends `/tpa <Spieler>`
- `/stpahere <Spieler>` sends `/tpahere <Spieler>`

The player name is validated before anything is sent.

## Build

Use JDK 25 (the official template's current CI setup), then run:

```bash
gradle build
gradle createReleaseJar
```

The release jar is written to `build/libs/*-release.jar`.

## Compatibility

The Minecraft version list in `gradle.properties` follows the current official LabyMod/addon-template version matrix at the time this project was initialized. Update that list when the template adds versions.

## Friend-list UI status

The screenshot-style inline TPA/TPAHERE buttons inside the built-in LabyMod Friends tab are **not implemented yet**. The public addon API documents custom Activities and Widgets, but does not document a supported extension point for injecting controls into each native Friends-tab row. This initial version therefore provides working commands rather than using brittle mixins against internal UI classes. A custom Simply TPA Activity can be added as a separate screen, but that is not the same as modifying the native Friends tab.
