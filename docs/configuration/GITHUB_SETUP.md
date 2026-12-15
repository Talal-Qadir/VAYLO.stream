# GitHub Setup

## Account and repository

- Account: `Talal-Qadir`
- Account URL: https://github.com/Talal-Qadir
- Planned release repository: `VAYLO-android`
- Full URL: https://github.com/Talal-Qadir/VAYLO-android

No suitable VAYLO repository was found during inspection, so do not reuse an unrelated repository.

## Repository setup

1. Create `Talal-Qadir/VAYLO-android` with a public or controlled release policy.
2. Enable branch protections on the default branch.
3. Create signed or verified release tags.
4. Attach universal and ABI APK assets to releases.
5. Keep checksums and release notes in the GitHub release.
6. Store CI signing secrets in GitHub Actions, never in the repository.

## App configuration

`GITHUB_OWNER` and `GITHUB_REPO` are BuildConfig values and default to `Talal-Qadir` and `VAYLO-android`.

Override locally if needed:

```properties
GITHUB_OWNER=Talal-Qadir
GITHUB_REPO=VAYLO-android
```
