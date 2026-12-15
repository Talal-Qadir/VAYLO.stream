# VAYLO Owner Account Setup

## Owner identity

- Company: Link-X Solution
- Contact: linkx.solution@gmail.com
- Application: VAYLO
- Application ID: `com.vaylo.stream`
- GitHub account: https://github.com/Talal-Qadir
- GitHub repository: no suitable VAYLO repository was found

## Removed or superseded owner assets

| Asset | Existing state | Action |
|---|---|---|
| Firebase `cinetheta` | google-services JSON found | Removed from source; create VAYLO project |
| TMDB keys | CineTheta keys found in source | Removed from key pool; supply owner key locally |
| Start.io `209537758` | Application manifest and SDK | Removed |
| GitHub updater | `cinetheta/cinetheta.github.io` | Centralized to Talal-Qadir/VAYLO-android |
| Release signing | `cinetheta-release.jks` | Removed; create VAYLO keystore |
| AdMob | No existing AdMob configuration | Google test IDs remain enabled only in test mode |
| Backend | No dedicated app backend found | BuildConfig placeholder prepared |

## Progress checklist

- [x] Application ID prepared as `com.vaylo.stream`
- [x] Original AdMob/Start.io separation prepared
- [x] Original Firebase JSON removed
- [x] Original keystore removed
- [x] TMDB key pool moved to BuildConfig
- [ ] Create TMDB account/key
- [ ] Create Firebase project and download new google-services.json
- [ ] Register AdMob app and create production ad units
- [ ] Create GitHub VAYLO-android releases repository
- [ ] Generate VAYLO release keystore
- [ ] Decide whether Firebase/Auth/FCM/Crashlytics are required
- [ ] Configure backend if a backend is required
