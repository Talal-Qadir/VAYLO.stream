# Project Architecture

## Overall Pattern

The project is primarily MVVM with Jetpack Compose screens and ViewModels. It also contains a custom streaming domain/provider engine that resembles clean-architecture boundaries:

- UI: `app/src/main/java/com/cinetheta/app/ui`
- App/legacy metadata repositories: `app/src/main/java/com/cinetheta/app/data`
- Shared domain models: `app/src/main/java/com/cinetheta/domain`
- Streaming engine: `app/src/main/java/com/cinetheta/engine`
- Provider implementations: `app/src/main/java/com/cinetheta/providers`
- Extractors: `app/src/main/java/com/cinetheta/extractors`
- Player: `app/src/main/java/com/cinetheta/player`

## Runtime Data Flow

`MainActivity` loads `RepositoryModule.contentRepository` and `RepositoryModule.streamRepository`, then passes them to Compose navigation. `AppNavigation` creates screen-specific ViewModels and routes plugin content into `StreamRepository`.

Typical provider flow:

1. Provider search returns `SearchResult`.
2. `ProviderRepository.load(...)` loads provider details.
3. Provider details return `ProviderSource` entries.
4. `StreamEngine.resolve(...)` sends sources to `StreamCollector` and extractors.
5. `FinalStreamBuilder` merges, filters, sorts, deduplicates, and adds fallback streams.
6. `PlayerActivity` receives direct streams or plugin data and initializes `HybridPlayer`.

## Dependency Wiring

Objects in `app/src/main/java/com/cinetheta/app/di` act as hand-written service locators rather than Hilt:

- `NetworkModule`: OkHttp, Retrofit, TMDB API
- `ProviderModule`: provider registry and repository
- `EngineModule`: stream engine dependencies
- `RepositoryModule`: metadata, stream, download, and YouTube repositories
- `ExtractorModule`: extractor dependencies

## UI Navigation

Jetpack Navigation Compose is used in `app/ui/navigation/AppNavigation.kt`. Bottom destinations include Home, Movies, TV Shows, Live TV, and My List. Plugin search/detail, downloads, settings, seasons, episodes, continue-watching, and see-all routes are also registered.

`AppNavigation.kt` is split across package paths: `app/ui/navigation/AppNavigation.kt` and a second `app/AppNavigation.kt` currently exist. Actual `MainActivity` imports the UI navigation package.

## State and Persistence

ViewModels expose Compose state objects or StateFlows. Playback history and local DB state use:

- SQLite/OpenSQLiteHelper in `AppDatabase.kt`
- DAOs in `app/data/local/dao`
- `SharedPreferences` for settings and support state
- JSON download manifests in `app/data/local/download/JsonDownloadRepository.kt`
- In-memory caches and disk caches

## Architecture Risks

- README says Hilt is used, but source does not reference Hilt and uses manual DI objects.
- There are duplicated/legacy and modern data models and repository implementations.
- `MainActivity` comments explicitly state that some UI still uses the legacy TMDB repository.
- State is split between app-layer and core/domain-layer implementations, increasing migration cost.
