# Simply TPA

Simply TPA is a LabyMod 4 addon designed to make sending teleport requests to your friends faster and more convenient. Instead of having to type a player's name manually every time, the goal is to let you send a request directly from your LabyMod friends list with a single click.

The planned friends-list interface provides two actions for each friend:

- **TPA** – sends a teleport request to that player using `/tpa <player>`.
- **TPAHERE** – asks that player to teleport to you using `/tpahere <player>`.

This is intended to make playing together easier, reduce typing errors, and provide quick access to both teleport request types without leaving the friends interface.

## Current implementation

The addon currently includes these chat commands:

- `/stpa <player>` – sends `/tpa <player>`.
- `/stpahere <player>` – sends `/tpahere <player>`.

Player names are validated before a command is sent.

**Note:** The buttons integrated directly into the built-in LabyMod Friends tab, as shown in the project concept, are not implemented yet. The current version provides the commands above. The public addon API does not currently document a supported way to inject custom buttons into each native friends-list row, so this feature requires further API research or another reliable implementation approach.

## Build

Use JDK 25, then run:

```bash
gradle build
gradle createReleaseJar
```

The release JAR is generated in `build/libs/*-release.jar`.

## Minecraft compatibility

The project uses the LabyMod addon-template Gradle setup. The Minecraft version matrix is configured in `gradle.properties`. Compatibility depends on the versions supported by the LabyMod build tooling and should be kept up to date as new versions are added.

## Project structure

- `api/` – public API module for future integrations.
- `core/` – addon implementation, configuration, and commands.
- `.github/workflows/build.yml` – automated GitHub Actions build.
