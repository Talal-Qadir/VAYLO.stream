# Dependencies Analysis

## Core Android

Dependencies include core KTX, AppCompat, Activity KTX, Fragment KTX, Compose BOM, Compose UI/Material 3, Navigation Compose, Lifecycle, and Material icons. These support the Compose UI and player activities.

## Networking and Parsing

- OkHttp 4.12.0 and logging-interceptor
- OkHttp DNS-over-HTTPS and URL connection modules
- Retrofit 2.9.0 and Gson converter
- Gson 2.10.1
- Jsoup 1.17.2
- Kotlin serialization JSON 1.7.1

## Media

- Media3 ExoPlayer, HLS, DASH, UI, session, common, and OkHttp datasource 1.10.1
- NextLib Media3 extension 1.10.1-0.13.0
- LibVLC 3.6.2
- NewPipe Extractor v0.26.3
- Coil Compose 2.6.0

## Advertising and Analytics

- Start.io InApp SDK 5.0.2
- Firebase BOM 34.19.0
- Firebase Analytics

## Testing

- JUnit 4.13.2
- AndroidX JUnit 1.1.5
- Espresso 3.5.1
- Compose UI tooling/test dependencies

## Build Plugins

- Android application plugin
- Kotlin Android plugin
- Kotlin Compose plugin
- Kotlin serialization plugin
- Google Services plugin

## Version and Dependency Risks

- The version catalog lists older Compose/Media3 versions, while `app/build.gradle.kts` directly declares a newer Compose BOM and Media3 1.10.1. The source does not consistently use the catalog.
- Root `build.gradle.kts` should be audited for repositories and plugin versions.
- R8 intentionally disables optimization and obfuscation while keeping broad CineTheta packages. This increases APK size and limits protection.
- Start.io and Firebase account/project ownership must be transferred or replaced for VAYLO.
