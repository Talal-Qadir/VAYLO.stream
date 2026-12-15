# Build and Deployment Analysis

## Gradle and SDK

- Single module: `:app`
- `namespace` and `applicationId`: `com.cinetheta.app`
- Compile SDK 36
- Min SDK 24
- Target SDK 34
- APK splits for ARMv7 and ARM64 plus a universal APK
- Kotlin/Java compatibility 17
- R8 resource shrinking and code shrinking enabled for release

## Signing

Release signing uses `../cinetheta-release.jks` and passwords/aliases read from `local.properties`. The keystore is present in the repository. The repository should treat it as sensitive and avoid retaining the old signature for VAYLO.

## Build Configuration

`TMDB_API_KEY` is loaded from `local.properties` and injected as a BuildConfig field. Hardcoded TMDB keys also exist in source.

## Update Distribution

`AppUpdater.kt` checks CineTheta GitHub repositories and downloads APK assets using `FileProvider`. The app requests `REQUEST_INSTALL_PACKAGES`, and the manifest declares external package queries and video intent handling.

## R8 and Packaging

ProGuard disables optimization/obfuscation and keeps broad package classes. Resource shrinking is enabled. Libc++ uses first-pick packaging rules.

## Deployment Risks

- Release signing is tied to the existing CineTheta keystore.
- Target SDK 34 may require Play policy review for a future store release.
- Automatic APK download/install is self-update behavior rather than Play-managed updates.
- The README and package name disagree with some stored branding and signing metadata.
- Debug/release build variants beyond one release type were not found.

## Recommendation

Create VAYLO's package name, signing key, Firebase app, and release GitHub endpoints. Add CI signing variables and never commit the keystore/passwords. Decide whether VAYLO uses Play distribution or signed APK sideloading.
