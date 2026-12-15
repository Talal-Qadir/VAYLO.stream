# Final Audit Report

## Executive Summary

The repository is a functional, single-module Compose OTT client with a custom provider/extractor backend and a hybrid Media3/LibVLC player. It is suitable for a VAYLO transformation, but it is not simply a visual skin: package identity, Firebase, Start.io, API keys, GitHub update endpoints, signing, provider configuration, and external brand links are deeply tied to CineTheta.

## Confirmed Architecture

- Jetpack Compose + Material 3 UI
- Manual dependency objects in `app/di`
- TMDB metadata and provider search/detail
- Custom provider repository, stream engine, extractor registry, and host extractors
- SQLite history/bookmark/search database
- SharedPreferences settings
- JSON-based download manifest
- Media3 and LibVLC hybrid player
- Foreground download implementation
- Start.io interstitial ads
- GitHub OTA updater
- Firebase Analytics dependency, without explicit runtime event code found
- No user authentication system found

## Highest-Priority Risks

1. Embedded TMDB developer keys and repeated keys in two source locations
2. Committed release keystore
3. Existing Firebase project/package
4. Existing Start.io app account/ID
5. CineTheta GitHub updater and provider manifest dependencies
6. Third-party scraping/live streams and copyright/legal exposure
7. Missing/unclear download foreground service manifest declaration
8. Stale README claims about Hilt and ad-free behavior

## Recommended Migration Plan

### Phase 1: Identity and Accounts

- Reserve VAYLO package/application ID
- Create VAYLO Firebase project and google-services JSON
- Create VAYLO Start.io account or remove ads
- Create VAYLO signing key
- Create VAYLO GitHub organization/repos and OTA release endpoints
- Define VAYLO privacy policy and consent flows

### Phase 2: Data and Configuration

- Move TMDB keys out of source
- Replace provider manifest repositories or pin audited manifests
- Implement database and SharedPreferences migration strategy
- Replace support, community, wallet, and GitHub links
- Rename notification channels, download folders, logs, themes, and package names

### Phase 3: Reliability and Security

- Declare and test download service
- Replace destructive SQLite upgrade
- Add updater signature/package validation
- Audit all network logging and redirects
- Review provider/live source legal and technical compliance
- Consolidate duplicate app/navigation/repository implementations

### Phase 4: Quality

- Modernize build configuration and dependency catalog usage
- Add VAYLO branded launcher/UI/theme assets
- Expand unit and instrumentation tests
- Test ARMv7/ARM64/universal release variants
- Validate player failover, PiP, subtitle/audio tracks, and downloads

## Retention Recommendation

Retain:

- Compose UI shell
- Provider and extractor abstraction
- Stream resolver and matchers
- Media3/LibVLC player
- Download engine and JSON/SQLite local storage
- Theme/settings architecture

Replace:

- Package and brand identity
- Firebase and ad accounts
- API keys
- GitHub updater configuration
- signing key
- support and community links

Remove or gate after review:

- Unsupported or legally risky providers/live sources
- Stale consent pre-setting
- Broad R8 keep rules if the app can be modernized safely
- Built artifacts, keystore, caches, and ad-hoc scripts from source control
