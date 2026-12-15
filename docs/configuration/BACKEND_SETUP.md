# Backend Setup

## Current state

No dedicated VAYLO backend is present. The app uses direct TMDB, provider, subtitle, GitHub, and live-stream HTTP integrations.

## Optional configuration

Set the placeholder only after a backend is approved:

```properties
VAYLO_BACKEND_URL=https://api.example.com
```

Do not use the example hostname as a production endpoint.

## Future responsibilities

- TMDB key proxy
- Account/authentication
- Analytics server events
- Remote configuration
- Secure provider status
- Error reporting
- User watch sync

Do not deploy or invent a backend URL as part of this migration.
