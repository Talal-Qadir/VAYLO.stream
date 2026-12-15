# Database Analysis

## SQLite Database

`app/data/local/AppDatabase.kt` is a hand-written `SQLiteOpenHelper` database named `cinetheta_database.db`, schema version 1. It exposes DAOs for history, bookmarks, and search history.

Tables:

- `history_table`: media ID, title, type, poster, position/duration, timestamp, episode ID
- `search_history_table`: query and timestamp
- `bookmarks_table`: media ID, title, type, poster, timestamp

DAOs are plain Java/Kotlin database wrappers in `app/data/local/dao`.

## JSON Download Storage

`JsonDownloadRepository.kt` stores download records in `downloads_manifest.json` under app files and uses a `.tmp` file for updates.

`DownloadStorageManager.kt` manages media paths and storage operations.

## Playback History

`PlaybackProgressManager.kt` persists/resolves history for continue-watching UI.

## SharedPreferences

Preferences store theme, provider, player engine, ad/support state, MovieBox domain, download settings, and other UI configuration.

## Risks

- Database name and table keys contain CineTheta-era naming but are not public APIs.
- `onUpgrade` drops and recreates all tables, so future migrations would lose user data.
- No schema migration framework or export/backup model exists.
- JSON and SQLite persistence duplicate different download/history concepts.
- Local data backup rules should be reviewed before migration.

## Recommendation

Retain SQLite for minimal migration cost, but replace destructive `onUpgrade` with versioned migrations. Rename database and preference files deliberately with migration logic. Consider Room if a larger refactor is approved.
