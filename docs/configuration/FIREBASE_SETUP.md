# Firebase Setup

## Account

Use `linkx.solution@gmail.com` to create or access a Firebase project owned by Link-X Solution.

## Create the project

1. Open Firebase Console.
2. Add project `VAYLO`.
3. Disable or defer Google Analytics if analytics is not yet approved.
4. Add Android app package `com.vaylo.stream`.
5. Add app nickname `VAYLO Android`.
6. Download `google-services.json`.
7. Place it only at `app/google-services.json`.

## Services

Start with no Firebase service unless it is required:

- Analytics: optional; enable only after consent/privacy policy review
- Crashlytics: recommended for release diagnostics
- Authentication: not required by current source
- Cloud Messaging: not required unless notifications are implemented
- Firestore: not required for current local watch history/bookmarks

The original Firebase plugin, SDK dependencies, and JSON file were removed. Do not add a plugin or initialize Firebase until VAYLO's project registration exists.
