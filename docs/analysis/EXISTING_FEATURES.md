# Existing Features

## Discovery

- Home categories and multi-catalog browsing
- Movie/TV discovery through TMDB
- Explore and see-all screens
- Live TV and sports listings
- YouTube/provider search

## Search and Providers

- Global plugin search
- Provider-specific search/detail
- Provider switcher
- Provider health/priority/matcher logic
- Stream failover and source aggregation

## Playback

- Media3/ExoPlayer and LibVLC engines
- HLS/DASH and direct streams
- Audio/subtitle track selection
- Quality controls
- Episode navigation
- Next episode card
- Picture-in-picture
- Local video/file URI playback

## Library

- My List/bookmarks
- Continue watching
- Search history
- Playback position persistence

## Downloads

- HLS, multi-chunk, and subtitle download classes
- Foreground download service
- JSON download manifest
- Queue and action receivers
- Downloads/CineTheta output naming in README/source

## Settings and Support

- Theme selection
- Player engine preference
- Provider/domain settings
- Start.io ad support flow
- Donation details
- Telegram/Discord links
- Issue reporting
- GitHub app updater

## Missing or Stale Items

- README claims ad-free while ad SDK implementation exists.
- README claims Hilt, but no Hilt dependency/plugin/runtime usage was found.
- A download foreground service exists but is not declared in `AndroidManifest.xml`.
- Firebase dependency exists but explicit analytics runtime usage was not found.
