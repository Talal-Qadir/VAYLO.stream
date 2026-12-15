# Security Audit

## Summary

The app has no confirmed user-authentication layer. The primary security risks are embedded secrets/API keys, third-party provider traffic, update APK installation, broad R8 exceptions, legacy storage rules, and unverified external stream URLs.

## Findings

### High: TMDB API Keys in Source

`TmdbApiKeyPool.kt` and `SubtitleRepository.kt` contain developer API keys directly in source. Move keys to non-source build configuration and rotate existing keys.

### High: Release Keystore Committed

`cinetheta-release.jks` exists at repository root, and build configuration reads credentials from `local.properties`. Verify password/key separation and never ship credentials or keystore as source artifacts.

### High: Firebase Configuration Is Owner-Specific

`app/google-services.json` belongs to project `cinetheta` and is registered for `com.cinetheta.app`. Replace or transfer it for VAYLO.

### Medium: APK Sideload and Updater

The updater downloads APKs from GitHub and requests package installation. Enforce HTTPS, signed release assets, package/signature verification, and a safe download location.

### Medium: Start.io Consent

The consent activity is removed and pre-consent is set programmatically. Review this against regional ad consent law and SDK requirements.

### Medium: Broad Network and Logging

The app has custom OkHttp interceptors and logging facilities. Verify that response bodies, cookies, Authorization headers, and provider URLs are not logged.

### Medium: Provider Web Scraping

Provider implementations use WebViews, JavaScript unpacking, cookies, user-agent spoofing, Cloudflare bypasses, and direct HTTP streams. These introduce tampering and privacy risks and require provider allowlists and safe redirect handling.

### Medium: Download Foreground Service

The download service is not declared in the manifest. If enabled, it requires foreground service declaration/permissions and notification handling appropriate for Android 14+.

### Low/Medium: SQLite Destructive Migration

Database version upgrade drops all app tables, risking user history and bookmark loss.

### Low/Medium: Backup

Backup and data extraction XML files permit app backup. Sensitive local data, cookies, tokens, and history should be reviewed for backup inclusion.

## Retain/Replace/Remove

- Replace: TMDB keys, Firebase config, Start.io config, updater endpoints
- Retain with hardening: OkHttp/Retrofit, FileProvider, providers, SQLite
- Remove: stale consent suppression, broad R8 disables if safe to modernize
