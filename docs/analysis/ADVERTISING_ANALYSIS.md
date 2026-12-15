# Advertising Analysis

## SDK

The app integrates Start.io InApp SDK 5.0.2 in `app/build.gradle.kts`.

Initialization occurs in `CineThetaApplication.kt` using application ID `209537758`. Splash ads are disabled, and the manifest contains the same ID and disables return ads. The Start.io consent activity is removed from the manifest and a pre-consent flag is set in code.

## Runtime Implementation

`SupportManager.openAd(...)` loads a StartApp interstitial in `AdMode.VIDEO`, shows it on `onReceiveAd`, and displays a failure Toast otherwise.

Ad entry points include:

- Home support dialog after app launch/count/cooldown conditions
- Support/settings donation dialog
- Settings support action
- Thank-you reopen-ad action

`AdReturnLifecycleTracker` measures time since the ad was opened and displays a thank-you dialog after 10 seconds or an earlier-return Toast.

## Ads vs README

The README states the app is ad-free, but source code currently implements Start.io ads. This documentation is stale and should be reconciled.

## Risks

- Start.io account ownership and app ID must belong to VAYLO.
- Pre-consent usage and consent-dialog removal require legal/regional review.
- Ad availability depends on inventory and account configuration.
- The support timer and lifecycle behavior should be tested across ad dismissal and app resume.
- No static banner or native ad implementation was found.

## Recommendation

Replace or remove before VAYLO release according to product policy. If retained, configure VAYLO's Start.io account and consent/analytics behavior, update ad strings/resources, and add automated ad-fill diagnostics.
