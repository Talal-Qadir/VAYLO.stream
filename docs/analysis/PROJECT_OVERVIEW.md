# Project Overview

## Application Summary

The project is a native Android OTT-style streaming and downloading client currently branded as **Cine θ**. It combines TMDB metadata, provider-specific search/details, stream extraction, Media3/LibVLC playback, local history/bookmarks, downloads, live channels, and Start.io ad support.

## Technology Baseline

- Kotlin: 350 source files under `app/src/main/java`
- UI: Jetpack Compose and Material 3
- Minimum SDK: 24
- Target SDK: 34
- Compile SDK: 36
- Java/Kotlin target: 17
- Package/namespace: `com.cinetheta.app`
- Application ID: `com.cinetheta.app`
- Version: `1.0.8`, version code `13`
- Build system: Gradle 8.13.2 / Android Gradle Plugin 8.13.2

## Main Implementations

- Entry point: `app/src/main/java/com/cinetheta/app/CineThetaApplication.kt`
- Main activity and dependency startup: `app/src/main/java/com/cinetheta/app/MainActivity.kt`
- Compose navigation: `app/src/main/java/com/cinetheta/app/ui/navigation/AppNavigation.kt`
- Metadata: `app/src/main/java/com/cinetheta/app/data/metadata`
- Provider engine: `app/src/main/java/com/cinetheta/providers`, `app/src/main/java/com/cinetheta/engine`, `app/src/main/java/com/cinetheta/domain`
- Player: `app/src/main/java/com/cinetheta/player`
- Downloads: `app/src/main/java/com/cinetheta/engine/download`, `app/src/main/java/com/cinetheta/data/local/download`
- Database/history: `app/src/main/java/com/cinetheta/app/data/local`

## External Dependencies

Primary external services include TMDB, OpenSubtitles Stremio, GitHub Releases, GitHub-hosted provider/extractor manifests, Firebase Analytics dependencies, Start.io, and many provider-specific websites or APIs. The app also includes live stream sources, news/support links, Cloudflare resolution, DNS-over-HTTPS providers, and NewPipe extraction support.

## Feature State

The app has working code paths for browse/search, movie/TV details, provider switching, episode playback, direct/local video playback, history, bookmarks, downloads, live TV/sports, settings, themes, subtitles, app updates, and ad support.

## Migration Recommendation

Retain the provider engine, stream resolver, Compose UI shell, Media3/LibVLC hybrid player, and download engine, but migrate them behind a VAYLO naming and configuration layer. Replace or reconfigure CinTheta TMDB keys, Start.io account IDs, Firebase project, GitHub updater endpoints, signing key, package ID, and all brand resources before release.
