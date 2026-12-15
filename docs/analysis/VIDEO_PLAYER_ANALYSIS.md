# Video Player Analysis

## Player Architecture

`PlayerActivity.kt` initializes `PlayerViewModel` and `PlayerController`, receives direct streams or plugin provider data, and uses `HybridPlayer` to choose Media3 or LibVLC.

`HybridPlayer.kt` routes:

- Explicit user VLC setting: VLC
- Explicit Media3/Exo setting: Media3
- Live, Castle TV, and selected IPTV content: VLC
- MovieBox and DASH: Media3
- VOD fallback: Media3

## Media3

`player/media3/Media3Player.kt` implements ExoPlayer playback and supports HLS/DASH, subtitles, audio tracks, controls, quality selection, and HTTP headers.

## LibVLC

`player/vlc/VlcPlayer.kt` wraps LibVLC for live/IPTV and elementary/multi-track use cases. The implementation includes network caching, track discovery, and fallback behavior.

## Resume and Episodes

- `PlaybackProgressManager.kt` stores/resolves playback history
- `EpisodeNavigator.kt` and `NextEpisodeManager.kt` handle episode navigation
- `EpisodeDrawer.kt` and `NextEpisodeCard.kt` provide Compose UI
- `PlayerScreen.kt` provides player controls and overlays

## External Libraries

- Media3 ExoPlayer 1.10.1
- Media3 HLS/DASH/OkHttp integrations
- NextLib FFmpeg Media3 extension
- LibVLC 3.6.2

## Download Interaction

The player imports download support and detects local file playback, but active download UI and engine are separate from playback.

## Recommendations

- Retain Media3 for normal VOD/DASH/HLS and LibVLC for live/IPTV compatibility.
- Replace CineTheta names in wake locks, channels, and player logs.
- Add null/type validation around serialized stream headers and external intents.
- Test DRM, subtitles, audio tracks, landscape/PiP, casting, and file URIs.
