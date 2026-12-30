# CreativeHotkeyFix

Allows quick swapping for non-number hotkeys in the creative mode search menu.

## Supported versions

Fabric, Minecraft 1.20 through 26.4.1:

- **1.20.x**: 1.20, 1.20.1, 1.20.2, 1.20.3, 1.20.4, 1.20.5, 1.20.6
- **1.21.x**: 1.21, 1.21.1, 1.21.2, 1.21.3, 1.21.4, 1.21.5, 1.21.6, 1.21.7, 1.21.8, 1.21.9, 1.21.10, 1.21.11
- **26.x**: 26.1, 26.1.1, 26.1.2, 26.2, 26.3, 26.4, 26.4.1

This is a [Stonecutter](https://stonecutter.kikugie.dev/) project: one shared source tree and one Gradle node per Minecraft version.

## Building

- Build a single version: `./gradlew :<mc version>:build` (for example `./gradlew :1.20.1:build`)
- Build every supported version: `./gradlew chiseledBuild`
- Jars are written to `versions/<mc version>/build/libs/`

Requires JDK 25 to run Gradle. Each version is compiled with `--release` for its own Java level
(17 for 1.20 - 1.20.4, 21 for 1.20.5 - 1.21.11, 25 for 26.x), so no extra JDKs are needed.

## Layout

- `src/` shared source for every version
- `versions/<mc version>/gradle.properties` per-version dependencies (Minecraft, Fabric API, Java level, loader requirement)
- `build.gradle` shared build script, applied by Stonecutter to every version node
- `stonecutter.gradle`, `settings.gradle` Stonecutter setup

## License

See [LICENSE](LICENSE).
