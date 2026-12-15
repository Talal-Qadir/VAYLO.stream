# Signing Setup

## Create a VAYLO keystore

Use Android Studio:

1. Build > Generate Signed Bundle/APK.
2. Create a new keystore.
3. Store path outside the repository.
4. Choose a strong unique password.
5. Create alias `vaylo-release`.
6. Enter a valid Link-X Solution certificate identity.
7. Store a secure backup of the keystore and passwords.

## local.properties

```properties
VAYLO_RELEASE_STORE_FILE=C:/secure/VAYLO/vaylo-release.jks
VAYLO_RELEASE_STORE_PASSWORD=store_password
VAYLO_RELEASE_KEY_ALIAS=vaylo-release
VAYLO_RELEASE_KEY_PASSWORD=key_password
```

Never commit the keystore or these values.

## Rules

- Do not reuse `cinetheta-release.jks`.
- Do not generate or hardcode fake passwords.
- Back up the keystore through an approved secure vault.
- Test an upgrade APK using the same key.
