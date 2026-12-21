# VAYLO

<p align="center">
  <img src="app/src/main/res/drawable-nodpi/vaylo_logo.png" width="150" alt="VAYLO app logo">
</p>

<p align="center">
  <strong>A native Android movie and TV streaming application built with Jetpack Compose.</strong>
</p>

<p align="center">
  <a href="https://app.nexoradev.sbs">Official Website</a>
  ·
  <a href="https://github.com/Talal-Qadir/VAYLO.stream/releases/latest">Latest Release</a>
  ·
  <a href="https://github.com/Talal-Qadir/VAYLO.stream/issues">Report an Issue</a>
</p>

---

## About VAYLO

VAYLO is a modern Android application for discovering movies and TV shows and finding playable streams through provider integrations. It combines TMDB metadata, provider search and resolution, native playback engines, local media management, and a Jetpack Compose interface.

VAYLO is a streaming client. It does not host or distribute movie or TV media files.

## Features

- Movie and TV show discovery using TMDB metadata
- Home categories, explore pages, and dedicated see-all collections
- Search across the catalog and provider-specific search
- Registered streaming provider integrations
- Stream resolution, merging, filtering, and fallback handling
- Media3/ExoPlayer and LibVLC playback engines
- HLS and direct stream playback support
- Picture-in-Picture, fullscreen, and aspect-ratio controls
- Multi-audio track and subtitle selection where provided by a stream
- Episode navigation and next-episode support
- Continue-watching playback progress
- My List/bookmarks and local watch/search history
- Download queue and local downloads management
- Live TV and sports-related screens
- YouTube/provider search support
- Light and dark theme options
- GitHub Releases update checking
- Optional AdMob integration controlled through local build configuration

## Movies and TV Shows

VAYLO uses TMDB for movie and TV metadata, including:

- Popular and trending titles
- Genre, language, region, and network collections
- Search results
- Movie and show details
- Seasons and episode information
- Similar-title suggestions
- Artwork and backdrop imagery

Provider-specific search and detail flows are separate from catalog metadata and may expose additional sources or episode data.

## Streaming Experience

The app includes a hybrid player that can use Media3/ExoPlayer or LibVLC according to runtime settings and stream format. The player can expose available audio tracks and subtitles, adjust playback speed and aspect ratio, resume previously watched positions, navigate TV episodes, and enter Picture-in-Picture mode.

Subtitle sources include provider-provided subtitles and OpenSubtitles integration when a matching IMDB identifier and stream information are available.

## Screenshots

<table>
  <tr>
    <td align="center"><b>Home - Dark</b></td>
    <td align="center"><b>Home - Light</b></td>
  </tr>
  <tr>
    <td><img src="Screenshots/home%20page/homepage-dark.jpg" width="300" alt="VAYLO dark home screen"></td>
    <td><img src="Screenshots/home%20page/homepage-light.jpg" width="300" alt="VAYLO light home screen"></td>
  </tr>
  <tr>
    <td align="center"><b>Search</b></td>
    <td align="center"><b>Media Details</b></td>
  </tr>
  <tr>
    <td><img src="Screenshots/Search/Screenshot_20260913-123520.jpg" width="300" alt="VAYLO search screen"></td>
    <td><img src="Screenshots/detail%20card/Screenshot_20260913-123618.jpg" width="300" alt="VAYLO media details"></td>
  </tr>
  <tr>
    <td align="center"><b>Video Player</b></td>
    <td align="center"><b>Audio and Subtitles</b></td>
  </tr>
  <tr>
    <td><img src="Screenshots/player/overall-player.jpg" width="300" alt="VAYLO video player"></td>
    <td><img src="Screenshots/player/multi-audio.jpg" width="300" alt="VAYLO audio and subtitle controls"></td>
  </tr>
</table>

## Technology Stack

| Area | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose and Material 3 |
| Navigation | Jetpack Navigation Compose |
| Media | AndroidX Media3/ExoPlayer and LibVLC |
| Networking | OkHttp and Retrofit |
| Data formats | Gson and Kotlin Serialization |
| Local data | SQLite, DAOs, and SharedPreferences |
| Metadata | TMDB |
| Subtitles | OpenSubtitles-compatible Stremio endpoint and provider subtitles |
| Images | Coil |
| HTML parsing | Jsoup |
| Extraction | NewPipe Extractor and provider-specific extractors |
| Build | Gradle Kotlin DSL |
| Android | Minimum SDK 24, target SDK 34 |

## Architecture

VAYLO uses a Compose UI with MVVM-style ViewModels and hand-written dependency modules. Streaming functionality is organized into provider, domain, engine, extractor, and player layers.

```text
app/src/main/java/com/cinetheta/
├── app/
│   ├── ui/            Compose screens and ViewModels
│   ├── data/          Repositories, metadata, bookmarks, and history
│   └── di/            Application dependency wiring
├── core/              Networking, caching, and shared utilities
├── domain/            Models and repository interfaces
├── engine/            Matching, stream merging, and downloads
├── providers/         Provider implementations
├── extractors/        Stream host extractors
├── player/            Media3/VLC player, tracks, and resume state
└── data/              Local JSON/download storage
```

The package and namespace retain the original `com.cinetheta` source identity as an implementation detail. The application name and public-facing brand are **VAYLO**.

## Registered Integrations

The source registers provider implementations for:

- Castle TV
- UHD Movies
- PirateXplay
- MovieBox
- NetMirror
- AnimeDekho
- ToonStream
- HDHub
- 4K HDHub
- YouTube/NewPipe

Provider availability, region support, links, and resolution behavior can vary. Provider authorization should be reviewed before redistribution or release.

## API Integrations and Configuration

### TMDB

TMDB is used for movie and TV metadata. Configure a TMDB API key locally:

```properties
# local.properties
TMDB_API_KEY=YOUR_TMDB_API_KEY
```

### GitHub Releases

The in-app updater reads GitHub configuration from `local.properties`:

```properties
GITHUB_OWNER=Talal-Qadir
GITHUB_REPO=VAYLO-android
```

### Optional AdMob

AdMob support is compile-time configuration and is disabled by default. Do not commit production credentials or IDs.

```properties
ADMOB_ENABLED=false
ADMOB_APP_ID=YOUR_ADMOB_APP_ID
ADMOB_BANNER_ID=YOUR_ADMOB_BANNER_ID
ADMOB_INTERSTITIAL_ID=YOUR_ADMOB_INTERSTITIAL_ID
ADMOB_REWARDED_ID=YOUR_ADMOB_REWARDED_ID
ADMOB_NATIVE_ID=YOUR_ADMOB_NATIVE_ID
```

### Release Signing

Configure release signing only in local properties:

```properties
VAYLO_RELEASE_STORE_FILE=C:/secure/path/vaylo-release.jks
VAYLO_RELEASE_STORE_PASSWORD=YOUR_STORE_PASSWORD
VAYLO_RELEASE_KEY_ALIAS=YOUR_KEY_ALIAS
VAYLO_RELEASE_KEY_PASSWORD=YOUR_KEY_PASSWORD
```

The signing keystore and passwords must not be committed.

## Installation

### Android Requirements

- Android 7.0 (API 24) or newer
- Android Studio with JDK 17
- Android SDK configured for compile SDK 36

### Download a Release

Download an APK from the [latest VAYLO release](https://github.com/Talal-Qadir/VAYLO.stream/releases/latest).

On Android:

1. Download the APK.
2. Allow installation from your browser or file manager if prompted.
3. Install and open VAYLO.

### Build from Source

```bash
git clone https://github.com/Talal-Qadir/VAYLO.stream.git
cd VAYLO.stream
```

Open the project in Android Studio, add local configuration values to `local.properties`, and run the `app` module.

Command-line debug build:

```bash
./gradlew assembleDebug
```

Windows:

```powershell
.\gradlew.bat assembleDebug
```

The generated debug APK will be under `app/build/outputs/apk/`.

To prepare a release build:

```bash
./gradlew assembleRelease
```

Configure signing properties before building a signed release.

## Permissions

The application declares the permissions needed for network access, downloads, notifications, installation updates, external player integration, and local video playback. These may include:

- Internet and network state
- Post notifications
- Foreground service
- Wake lock
- Local media/video access
- Request package installation for in-app updates
- Optional advertising ID

Availability and runtime behavior depend on Android version and user settings.

## Privacy

VAYLO may make network requests to TMDB, provider hosts, subtitle services, streaming CDNs, GitHub Releases, and optional advertising services. Availability and legal use of third-party services depend on their own policies.

The app stores some bookmarks, watch history, search history, settings, playback progress, and download metadata locally on the device. Review provider and service privacy policies before use. Do not enter private or sensitive information into provider-specific fields.

Firebase, AdMob, analytics, and account integrations require separate VAYLO-owned configuration. Existing third-party credentials must not be reused without authorization.

## Website

- Website: https://app.nexoradev.sbs
- Repository: https://github.com/Talal-Qadir/VAYLO.stream
- Releases: https://github.com/Talal-Qadir/VAYLO.stream/releases

## Disclaimer

VAYLO is a media discovery and playback client. It does not host, upload, store, or distribute any media files. Stream availability depends on external providers and internet sources. Users are responsible for ensuring that their use complies with applicable copyright laws and local regulations.

VAYLO has no control over third-party providers or the content made available by them.

## Contributing

Contributions are welcome. Before submitting a change:

1. Fork the repository.
2. Create a focused feature or fix branch.
3. Preserve the existing application package unless a package migration is explicitly planned.
4. Do not commit API keys, signing files, credentials, or private configuration.
5. Add or update tests for behavior changes.
6. Open a pull request describing the implementation and validation.

## License

VAYLO is distributed under the [MIT License](LICENSE).
