# Developer Branding Audit

## Brand Name

The current brand is **Cine θ** / **CineTheta**. It appears throughout package names, themes, app labels, strings, logs, notification channels, database names, preferences, updater URLs, support links, and resources.

## Package and Application

- Android namespace/application ID: `com.cinetheta.app`
- Main theme: `Theme.CineTheta`
- Application class: `CineThetaApplication`
- Database: `cinetheta_database.db`
- Main preferences: `cinetheta_settings` and `cinetheta_support_prefs`
- Download folder/file references: CineTheta

## Visual Brand

- App name string: `Cine θ`
- Launcher icons and foreground logo under `app/src/main/res`
- Theme source uses CineTheta names
- README and screenshots contain CineTheta branding
- Support dialogs include club/chat/brand links

## External Developer Accounts

- GitHub owner/repositories: CineTheta repositories
- Firebase project: `cinetheta`
- Start.io app ID: `209537758`
- Telegram and Discord community URLs
- Support wallet addresses
- Binance/USDT donation details
- keystore and release signing identity

## Rebranding Recommendation

Create a VAYLO branding inventory before code changes. Replace the package/namespace only in a dedicated migration phase, then update:

1. Application ID and namespace
2. App name, theme names, launcher resources, adaptive icons
3. Firebase project/package registration
4. Start.io app configuration
5. GitHub updater repositories
6. Settings preference names with migration
7. Database names with migration
8. notifications, download folders, support dialogs, README, and docs
9. all external community/donation URLs
10. signing key and Play/store identity
