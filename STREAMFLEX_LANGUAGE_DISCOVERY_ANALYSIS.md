# StreamFlex Multi-Language Discovery — Project Analysis

## Scope and status

This document records the Phase 1–4 analysis of the StreamFlex Android project. The review was source-only; no live provider requests were made and provider permissions were not verified.

No project files were modified, created, deleted, or renamed during the analysis. At the time of review, the worktree already contained changes in `.idea/deploymentTargetSelector.xml`, `app/build.gradle.kts`, and an untracked `.idea/markdown.xml`; those files were left untouched.

## 1. Current architecture and provider inventory

The app has two distinct paths:

- **Movie catalog and details:** TMDB search/details are mapped into the UI's `Movie` model. Search and detail screens therefore show catalog metadata, not a joined list of provider audio versions. Relevant files: `app/src/main/java/com/cinetheta/app/data/metadata/TmdbApi.kt`, `TmdbModels.kt`, `TmdbMapper.kt`, and `app/src/main/java/com/cinetheta/app/domain/models/Movie.kt`.
- **Provider search and playback:** providers return search results and source links; extractors resolve those links into streams. This path is implemented separately under `app/src/main/java/com/cinetheta/providers/`, `app/src/main/java/com/cinetheta/domain/models/`, and `app/src/main/java/com/cinetheta/extractors/`.

Ten providers are registered in `app/src/main/java/com/cinetheta/app/di/ProviderModule.kt`:

| Provider | Existing implementation and language evidence |
|---|---|
| MovieBox | `providers/moviebox/MovieBoxSearch.kt`, `MovieBoxDetails.kt`, and `extractors/moviebox/MovieBoxExtractor.kt`. The detail path reads a language and dub list; the extractor also reads a language from playback data. This is the strongest language signal in the current code, but does not establish that the API is officially authorized. |
| Castle TV | `providers/castletv/CastleTvProvider.kt` and `CastleTvModels.kt`. Models include a `languages` field, but search does not map it. Detail code reads episode track names; `providers/castletv/CastleTvExtractor.kt` does not turn those names into usable audio-track metadata. |
| HDHub4u | `providers/hdhub4u/HDHubProvider.kt`, `HDHubSearch.kt`, and `HDHubDetails.kt`. Uses HTML search with a Typesense fallback and parses source links; no structured audio-language field is mapped. |
| 4KHDHub | `providers/fourkhdhub/FourKHDHubProvider.kt`, `FourKHDHubSearch.kt`, and `FourKHDHubDetails.kt`. Scrapes HTML; no structured language list is mapped. |
| NetMirror | `providers/netmirror/NetMirrorProvider.kt`, `NetMirrorSearch.kt`, and `NetMirrorDetails.kt`. Search/detail results expose no audio-language list in the mapped data. The code includes a bypass-oriented route through `extractors/netmirror/NetMirrorBypassManager.kt`; this enhancement should not extend or rely on that route. |
| PirateXplay | `providers/piratexplay/PirateXplayProvider.kt`, `PirateXplaySearch.kt`, and `PirateXplayDetails.kt`. HTML-based; no structured audio-language metadata is mapped. |
| ToonStream | `providers/toonstream/ToonStreamProvider.kt`, `ToonStreamSearch.kt`, and `ToonStreamDetails.kt`. Parses HTML and season AJAX responses; no structured audio-language list is mapped. |
| UHDMovies | `providers/uhdmovies/UHDMoviesProvider.kt`. Search and detail parsing are in one class; language is not modeled as a verified property. |
| AnimeDekho | `providers/animedekho/AnimeDekhoProvider.kt` and its search/detail classes. No structured audio-language list is mapped. |
| YouTube | `providers/youtube/YouTubeProvider.kt`, `YouTubeSearch.kt`, and `YouTubeDetails.kt`. NewPipe audio streams are currently labeled “Audio 1”, “Audio 2”, etc., so any available language labels are lost. |

The extractor layer is primarily for resolving hosts, not discovering movie catalogs. Registered implementations include:

- `app/src/main/java/com/cinetheta/extractors/abyss/AbyssPlayerExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/animedekho/AnimeDekhoExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/awsstream/AWSStreamExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/blakite/BlakiteExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/cloudy/CloudyExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/dood/DoodExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/driveleech/DriveleechExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/driveseed/DriveseedExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/filemoon/FileMoonExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/gdmirrorbot/GDMirrorBotExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/googlevideo/GoogleVideoExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/hblinks/HBLinksExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/hdstream4u/HdStream4uExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/hubcdn/HubCDNExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/hubcloud/HubCloudExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/hubdrive/HubDriveExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/mixdrop/MixDropExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/moviebox/MovieBoxExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/netmirror/NetMirrorExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/pixeldrain/PixelDrainExtractor.kt`
- `app/src/main/java/com/cinetheta/providers/piratexplay/PirateXplayExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/redirect/RedirectExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/streamruby/StreamRubyExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/streamtape/StreamTapeExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/streamup/StreamUpExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/thenaukriadda/TheNaukriAddaExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/toonstream/ToonStreamExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/turbovid/TurboVidExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/vidmoly/VidmolyExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/vidstack/VidStackExtractor.kt`
- `app/src/main/java/com/cinetheta/extractors/xerver/XerverExtractor.kt`
- Shared support: `app/src/main/java/com/cinetheta/extractors/ExtractorRegistry.kt` and `extractors/common/BaseExtractor.kt`.

There is also a smaller legacy HDHub path under `app/src/main/java/com/cinetheta/app/data/providers/hdhub4u/` and legacy extractors under `app/src/main/java/com/cinetheta/app/data/extractors/`.

## 2. Language, matching, detail UI, and request behavior

- **Movie metadata lacks an audio-language collection.** The UI's `Movie` model has no language field. A separate playback model has a singular `language`, and provider `SearchResult` also has a singular language, but neither represents verified original and dubbed options. Relevant files: `app/src/main/java/com/cinetheta/app/domain/models/Movie.kt`, `app/src/main/java/com/cinetheta/domain/models/SearchResult.kt`, and `app/src/main/java/com/cinetheta/domain/models/ProviderSource.kt`.
- **TMDB's current DTOs omit language fields.** TMDB is the project's clearest official catalog integration, but the mapped detail model does not capture original or spoken-language data. Even if added, TMDB's original/spoken-language metadata would not prove dubbed audio is available.
- **Provider language details are not surfaced on movie pages.** `app/src/main/java/com/cinetheta/app/ui/movies/MovieDetailScreen.kt` displays catalog metadata and play/download actions. It has no provider-language section or selector. Audio track selection does exist in the player through `app/src/main/java/com/cinetheta/player/ui/PlayerScreen.kt`; `app/src/main/java/com/cinetheta/player/media3/Media3Player.kt` can expose language tags supplied by a stream.
- **Search is not an all-provider catalog merge.** `app/src/main/java/com/cinetheta/domain/repositories/ProviderRepository.kt` searches only the selected provider. `app/src/main/java/com/cinetheta/domain/repositories/StreamRepository.kt` tries title variants, matches, then loads selected results; movie matching chooses at most one result per provider. The provider matcher uses title/year and optional original title, but provider search results often omit year or IDs.
- **Version handling is inconsistent.** MovieBox collects related dub subject IDs and labels their sources, but this is a set of playable sources—not language availability attached to the canonical movie record. Other provider results are not joined across language-specific entries. Stream deduplication is URL-based in `app/src/main/java/com/cinetheta/engine/stream/DuplicateRemover.kt`; it does not merge movie identities or languages.
- **Pagination is mostly ineffective.** Although the provider interface accepts a page, MovieBox's request body hardcodes page 1, Castle TV ignores the page value, and YouTube fetches the initial page. Other providers search one HTML result page or hardcode page 1. The repository's usual search calls do not iterate pages.
- **Caching and retries are mixed.** TMDB has an HTTP cache configured in `app/src/main/java/com/cinetheta/app/di/NetworkModule.kt`. `app/src/main/java/com/cinetheta/core/cache/CacheManager.kt` defines provider-search and detail caches, but code references show no callers beyond those definitions. The shared `app/src/main/java/com/cinetheta/core/network/interceptor/RetryInterceptor.kt` retries I/O failures, not HTTP error responses; provider failure handling also varies.
- **Authorization cannot be inferred from implementation.** The code shows TMDB API use, HTML scraping, NewPipe extraction, and app-style endpoints, but not licensing or permission evidence for most provider integrations. `app/src/main/java/com/cinetheta/core/network/ProviderDefinition.kt` contains provider-level `supportsDub`/`supportsSub` flags, but these are not per-title, verified track data. The project also includes a Cloudflare handling component, `app/src/main/java/com/cinetheta/core/network/interceptor/CloudflareKiller.kt`; the proposed enhancement should not extend bypass behavior. Provider endpoints cannot be classified as authorized from these source files alone.

## 3. Why language options are missing

The main cause is not just incomplete provider coverage. Language availability is lost at multiple points:

1. TMDB results become a movie detail model with no audio-language list.
2. Most providers map titles, years, and source URLs, not structured audio tracks.
3. The handful of language-bearing provider responses are only partially mapped.
4. Provider search and detail results are not associated with the canonical TMDB movie.
5. The detail screen never receives or displays provider language data.
6. The player can report tracks only after a playable stream is resolved; that does not populate the movie details page.

Consequently, a language mentioned in a title is not reliable proof of an audio track, and a TMDB original-language value is not proof of dubbed versions.

## 4. Proposed architecture and improvements

I recommend a **verified-availability layer** between the movie catalog and playback:

- Keep TMDB as the canonical catalog identity. Capture its original-language metadata and any official alternate-title/external-ID data that its documented API provides, while clearly treating that as catalog metadata—not dubbed-audio evidence.
- Add a typed language-availability record containing a normalized language code, display label, original/dubbed/unknown classification, provider identity, and evidence/source reference. Do not populate it from guesses or title keywords.
- Let only providers with a documented, authorized source implement a language-catalog capability. The repository can query enabled, permitted providers and cache results; providers without verified evidence return no availability rather than a guessed language.
- Match provider items to a canonical movie using external IDs first, then title/alternate title plus release year and conservative sequel checks. Keep language variants as provider versions attached to one canonical movie; do not collapse unrelated records based on stripped title suffixes.
- Load language availability in the detail view model, show verified options with “Original”/“Dubbed” labels, and make the selector constrain the provider source used for play. Preserve the existing player track selector for actual in-stream tracks.
- Fetch on demand, use bounded concurrency and a cache keyed by canonical movie and provider, and report provider failures without turning them into apparent language absence.

### Provider-by-provider next steps

- **TMDB:** Use its documented API for original language, alternate titles, and external IDs where available. Do not treat spoken languages as confirmed audio tracks.
- **MovieBox:** It is the strongest code-level candidate for mapping structured language data, subject to confirming that the API use is authorized. Fix page handling and keep provider-declared language separate from actual track-level evidence.
- **Castle TV:** Search currently discards its model's `languages`; detail collects track names but the extractor does not expose them as track metadata. Only improve this path if its API/data use is permitted and the returned fields are confirmed.
- **YouTube/NewPipe:** Preserve an actual language field if NewPipe supplies one; otherwise keep the track label generic. This is not a general movie-dub catalog source.
- **HDHub4u, 4KHDHub, NetMirror, PirateXplay, ToonStream, UHDMovies, AnimeDekho:** No structured, verified movie audio-language list is mapped in the reviewed code. Do not infer availability from titles. Do not expand NetMirror's bypass-oriented path. Revisit these providers only where authorized, documented metadata is established.
- **New sources:** None can be responsibly named as an authorized dubbed-audio catalog from this repository inspection. Any addition should wait for a source with a verified API/feed and permitted use.

## 5. Expected files for an approved implementation

### Expected new files

- `app/src/main/java/com/cinetheta/domain/models/AudioLanguageAvailability.kt`
- `app/src/main/java/com/cinetheta/domain/provider/LanguageCatalogProvider.kt`
- `app/src/main/java/com/cinetheta/domain/repositories/LanguageAvailabilityRepository.kt`
- `app/src/main/java/com/cinetheta/engine/language/LanguageNormalizer.kt`
- Focused unit tests under `app/src/test/java/com/cinetheta/engine/language/` and `app/src/test/java/com/cinetheta/domain/repositories/`

### Expected modifications

- **Models and catalog mapping:** `app/src/main/java/com/cinetheta/app/data/metadata/TmdbModels.kt`, `TmdbMapper.kt`, `app/src/main/java/com/cinetheta/app/domain/models/Movie.kt`, and—if the documented TMDB API supports the required calls—`TmdbApi.kt`.
- **Provider capability and orchestration:** `app/src/main/java/com/cinetheta/app/di/ProviderModule.kt`, `RepositoryModule.kt`, and `app/src/main/java/com/cinetheta/domain/repositories/ProviderRepository.kt`.
- **Detail UI/playback flow:** `app/src/main/java/com/cinetheta/app/ui/movies/MovieDetailViewModel.kt`, `MovieDetailScreen.kt`, `app/src/main/java/com/cinetheta/app/ui/navigation/AppNavigation.kt`, and `app/src/main/java/com/cinetheta/domain/repositories/StreamRepository.kt`.
- **Matching and provider-specific mapping:** `app/src/main/java/com/cinetheta/engine/matcher/MovieMatcher.kt`, `app/src/main/java/com/cinetheta/providers/moviebox/MovieBoxSearch.kt`, `MovieBoxDetails.kt`, `MovieBoxMapper.kt`, and `app/src/main/java/com/cinetheta/extractors/moviebox/MovieBoxExtractor.kt`.
- **Castle TV, only if authorized:** `app/src/main/java/com/cinetheta/providers/castletv/CastleTvProvider.kt`, `CastleTvModels.kt`, and `app/src/main/java/com/cinetheta/providers/castletv/CastleTvExtractor.kt`.

The provider-specific portion is deliberately conditional: no code should be added to a source until its access and language data are verified. The exact final list may shrink if that verification rules out a provider.

## 6. Risks and implementation sequence

Main risks are confusing spoken language with available audio, mislabeling a stream based on its title, over-merging sequels/remakes, provider rate limits, stale provider metadata, and changing playback selection without preserving existing behavior. Existing provider tests such as `app/src/test/java/com/cinetheta/providers/moviebox/MovieBoxAudioTest.kt` and `app/src/test/java/com/cinetheta/CastleTvApiTest.kt` exercise live endpoints, so new parsing and matching tests should use deterministic fixtures instead.

If approved, implementation should proceed in this order:

1. Define language/evidence models and normalization.
2. Map canonical catalog identifiers and original-language metadata.
3. Implement only verified, authorized provider capabilities.
4. Add conservative cross-provider matching and caching.
5. Wire verified options into details and playback selection.
6. Add focused tests.
7. Run the targeted tests and build the debug APK.

**Implementation has not begun. This analysis and proposed plan require approval before code changes.**
