# TMDB Setup

## Configuration

TMDB is not optional for the current metadata UI. Obtain a key from the TMDB developer portal while signed into Link-X Solution's approved account.

Add the key to `local.properties`:

```properties
TMDB_API_KEY=your_owner_key
```

Multiple keys may be comma-separated. The app currently reads `BuildConfig.TMDB_API_KEY` and no CineTheta keys remain in the key pool.

## Do not

- Commit `local.properties`
- Commit TMDB keys
- Put production keys in documentation
- Share keys in GitHub Issues or chat

## Backend proxy

For public releases, use a backend proxy for server-side API keys where possible. `VAYLO_BACKEND_URL` is available as a BuildConfig field:

```properties
VAYLO_BACKEND_URL=https://api.example.com
```

Leave it empty until a backend exists. The current app still uses direct TMDB requests through BuildConfig.
