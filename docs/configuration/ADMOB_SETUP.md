# AdMob Setup

## Current state

The app contains an optional `AdManager` for banner, native, interstitial, and rewarded ads. Google official test IDs are defaults. The system initializes only when `ADMOB_ENABLED=true`.

## Development configuration

Add to `local.properties`:

```properties
ADMOB_ENABLED=true
ADMOB_APP_ID=ca-app-pub-3940256099942544~3347511713
ADMOB_BANNER_ID=ca-app-pub-3940256099942544/6300978111
ADMOB_INTERSTITIAL_ID=ca-app-pub-3940256099942544/1033173712
ADMOB_REWARDED_ID=ca-app-pub-3940256099942544/5224354917
ADMOB_NATIVE_ID=ca-app-pub-3940256099942544/2247696110
```

## Production setup

1. Create or access a Link-X Solution AdMob account.
2. Register VAYLO and verify app ownership.
3. Create production ad units.
4. Replace test IDs locally.
5. Keep `ADMOB_ENABLED=false` until app/account policy approval.
6. Configure consent/age/copy restrictions according to policy and regional law.

The app performs no-fill handling and no forced ad clicks. Banner and native Compose placement must be integrated separately before they are visible.
