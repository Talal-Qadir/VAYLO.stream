# Firebase Analysis

## Configuration Present

- Google Services plugin is enabled in `app/build.gradle.kts`.
- `app/google-services.json` is present and targets project ID `cinetheta` and package `com.cinetheta.app`.
- Firebase BOM 34.19.0 and `firebase-analytics` are dependencies.
- The project number is `65940733118`.
- The Android app ID is `1:65940733118:android:9ccf97f3d85459842432ef`.

## Actual Runtime Use

No source usage of `FirebaseAnalytics`, `Firebase.analytics`, Crashlytics, Remote Config, Authentication, Firestore, Messaging, or Storage was found. Firebase Analytics is included and auto-initialization may occur through the Google Services SDK, but no application code explicitly logs events.

## External Account Requirement

The configuration belongs to the existing CineTheta Firebase project and package. VAYLO needs a new or transferred Firebase project and matching `google-services.json`, plus an application registration for the VAYLO package ID.

## Recommendation

- Replace for a VAYLO-owned Firebase project.
- Add an explicit analytics consent policy before collecting data.
- Add analytics event definitions or remove Firebase if analytics is not required.
- Do not retain Crashlytics expectations; no Crashlytics dependency or runtime initialization was found.
