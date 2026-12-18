# Release verification — Kaju Goals 1.0.0

Verified: 24 November 2026 (Asia/Kolkata)

## Artifact identity

| Field | Verified value |
| --- | --- |
| Application ID | `com.chandsharma.kajugoals` |
| Version | code `3`, name `1.0.0` |
| Min / target / compile SDK | 26 / 36 / 36 |
| AAB SHA-256 | `c63f52ee53f324adcf8a975a93da93742ab1a5fb57ca87fedf882065dbc4bd97` |
| APK SHA-256 | `79eaf961b5d56ae3bfd713db11db6083ddbcfde641b82cfe3e96750c8ee8f2b1` |

The AAB and APK are signed with the owner-controlled upload certificate documented in `PLAY_RELEASE.md`. `jarsigner` and `apksigner` verification passed. The APK uses Signature Scheme v2 and passed `zipalign -c -P 16 -v 4`.

## Automated verification

- Debug unit tests: 18/18 passed, including sentence inference, pace/period logic, merge/tombstone behavior, integer currency formatting, and the Drive-backup deletion/local-retention regression.
- Android instrumentation: 12/12 passed on the existing Pixel 9 Pro Android 16/API 36 AVD.
- Debug and release lint: passed with reports generated.
- Debug build, signed/minified release APK, and signed/minified release AAB: built successfully.
- The signed release APK installed and launched on the disposable AVD; `MainActivity` held focus.

## Manifest and policy verification

Final manifest inspection found these permissions: Internet, network state, notifications, biometric/fingerprint compatibility, and WorkManager's wake-lock, boot-completed, foreground-service, and internal dynamic-receiver permission. The app requests no location, camera, microphone, contacts, phone, SMS, call log, calendar, health, broad storage, accessibility, VPN, device-admin, exact-alarm, or background-location permission.

The production privacy policy and Data Safety answers were derived from the actual code/data flow. Optional Drive sync uses only `drive.appdata`; the app has no developer backend, ads, analytics, telemetry, sale, or public sharing. Users can delete the hidden Drive backup in-app without deleting local data.

## Visual and store-asset verification

The signed release was visually inspected at 1280 × 2856 on the Pixel 9 Pro AVD. Fictional goals exercise Count, Money/INR, and Time measurement; a progress entry exercises Today, exact history, and weekly review.

Play assets under `docs/play-assets/` were checked as follows:

- icon: 512 × 512 RGB PNG, no alpha
- feature graphic: 1024 × 500 RGB PNG, no alpha
- four phone screenshots: 1280 × 2856 RGB PNG, no alpha; aspect ratio 2.231 and fictional data only

## Remaining external verification

Play Console must accept the AAB, expose the Play App Signing certificate, and report any publisher-account testing gate. The production Google OAuth Android client must then use the Play signing SHA-1. Console review/live status must be reported exactly and must not be inferred from successful upload.
