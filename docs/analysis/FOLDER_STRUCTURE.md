# Folder Structure

## Repository-Level Areas

- `app/`: Android application module
- `gradle/`: Gradle version catalog and wrapper configuration
- `docs/`: Existing website and analysis documentation
- `Screenshots/`: App screenshots
- `scratch/`, root `test*.py`, `test*.java`, `test*.kt`: ad-hoc scripts and API experiments
- `base/`: repository/reference metadata
- `cinetheta-release.jks`: release signing keystore

## Main Source Packages

- `app/src/main/java/com/cinetheta/app`: activities, navigation, UI, app-layer data and DI
- `app/src/main/java/com/cinetheta/core`: HTTP, caching, network detection, parsers, logging, constants
- `app/src/main/java/com/cinetheta/domain`: domain models and repository/use-case interfaces
- `app/src/main/java/com/cinetheta/engine`: search/matching, stream collection, extraction selection, quality, retry, health, download engines
- `app/src/main/java/com/cinetheta/extractors`: host-specific and shared stream extractors
- `app/src/main/java/com/cinetheta/providers`: provider implementations and configuration
- `app/src/main/java/com/cinetheta/player`: Media3/VLC hybrid player, player UI, episodes, tracks, resume state
- `app/src/main/java/com/cinetheta/data`: JSON/download storage and app data implementations

## Resources

- `app/src/main/res/drawable*`: icons and vectors
- `app/src/main/res/mipmap*`: launcher assets
- `app/src/main/res/xml`: backup rules, data extraction rules, FileProvider paths
- `app/src/main/res/values`: app name, theme, and colors
- `app/src/main/res/raw`: player HRTF asset and app media resources

## Build and Test Areas

- `app/src/test`: unit tests, if present
- `app/src/androidTest`: example and MovieBox instrumentation tests
- `app/build`: generated/build outputs and should not be source-controlled
- `.gradle/`: local Gradle caches

## Structural Risk

Generated build output, keystore files, local properties, Gradle caches, and ad-hoc test scripts are mixed with source-controlled project content. A VAYLO migration should add a complete `.gitignore` audit and verify that secrets are not tracked.
