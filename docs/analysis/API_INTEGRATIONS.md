# API Integrations

## TMDB

TMDB is the primary metadata provider. Retrofit in `app/data/metadata/TmdbApi.kt` calls `https://api.themoviedb.org/3/`. `TmdbApiKeyPool.kt` contains four developer keys plus an optional BuildConfig key. Keys are also repeated in `SubtitleRepository.kt`.

## OpenSubtitles/Stremio

`SubtitleRepository.kt` requests subtitles from `https://opensubtitles-v3.strem.io`. It also uses TMDB external IDs/search to resolve an IMDb ID.

## GitHub Releases and Provider Configuration

`AppUpdater.kt` checks GitHub Releases for CineTheta update packages. Provider/domain manifests are also fetched through GitHub RAW URLs, including:

- `https://raw.githubusercontent.com/flex-drivee/streamflex-providers/main/providers/hdhub4u.json`
- extractor registry configuration under the same `streamflex-providers` repository

## YouTube/NewPipe

`YouTubeProvider.kt`, `NewPipeDownloader.kt`, and `YouTubeRepositoryImpl.kt` provide YouTube search/details and stream extraction through NewPipe Extractor.

## Live Sports

`app/data/sports/LiveSportsRepository.kt` and `PlayEzTvService.kt` integrate the DamiTV base and hardcoded live HLS/IPTV URLs. This is a separate live-stream path from general providers.

## GitHub and External Websites

Actual references include Telegram support, Discord, GitHub release/install URLs, provider domains, and poster/CDN URLs. These must be inventoried and replaced or removed during branding.

## Risk and Retention

- Retain if VAYLO can obtain or own equivalent API credentials and legal data.
- Replace developer TMDB keys and updater endpoints before release.
- Audit live M3U8/HTTP streams for authorization, copyright, reliability, and privacy.
- Remove hardcoded API keys from source and use secure build-time configuration.
