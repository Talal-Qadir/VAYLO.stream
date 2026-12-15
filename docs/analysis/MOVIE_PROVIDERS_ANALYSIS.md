# Movie Providers Analysis

## Registered Providers

`ProviderModule.kt` registers:

- Castle TV
- UHD Movies
- Pirate Xplay
- MovieBox
- NetMirror
- AnimeDekho
- ToonStream
- HDHub4u
- 4KHDHub
- YouTube

## Implementation Files

Each provider is implemented under `app/src/main/java/com/cinetheta/providers/<provider>`. Provider classes implement the shared `Provider` interface and use provider-specific search, details, mapping, configuration, extraction, and crypto classes.

## Additional Extractors

The extractor registry and package contain implementations for Abyss, AWSStream, Blakite, Cloudy, Dood, Driveleech, Driveseed, FileMoon, GoogleVideo, HBLinks, HubCDN, HubCloud, HubDrive, MixDrop, NetMirror, PixelDrain, Redirect, StreamRuby, StreamTape, StreamUp, TurboVid, Vidmoly, VidStack, Xerver, and others.

## Dynamic Configuration

- Extractor metadata is loaded remotely with compile-time fallbacks.
- Provider domains such as HDHub4u and 4KHDHub use fallback manifests/configuration.
- MovieBox stores domain configuration in preferences.
- Cloudflare/WebView resolution exists for some providers.

## External and Legal Risks

Providers scrape third-party sites, may host or link copyrighted content, and depend on frequently changing domains. Live channel URLs and direct HTTP streams require particular review. Provider behavior may violate store policies or local law and should not be enabled under VAYLO without legal and licensing review.

## Recommendation

Retain the provider abstraction and engine for extension, but perform a provider-by-provider compliance review before VAYLO launch. Replace CineTheta-owned remote manifest repositories and provider-specific branding. Remove providers that cannot be supported safely or reliably.
