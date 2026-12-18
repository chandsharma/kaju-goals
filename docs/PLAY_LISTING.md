# Google Play listing and declarations

Last updated: 24 November 2026 (Asia/Kolkata)

This file records the answers used for Kaju Goals' initial public production release. Re-evaluate them whenever implementation, permissions, SDKs, or data flows change.

## Store listing

| Field | Value |
| --- | --- |
| App name | Kaju Goals |
| Default language | English (United States) |
| App or game | App |
| Free or paid | Free |
| Category | Productivity |
| Contact email | `hello@nanti.ai` |
| Website | `https://chandsharma.github.io/kaju-goals/` |
| Privacy policy | `https://chandsharma.github.io/kaju-goals/privacy/` |

Short description (68 characters):

> Set goals naturally, log progress fast, and keep your data yours.

Full description:

> Kaju Goals makes personal progress feel simple instead of administrative.
>
> Type a goal naturally—such as “Read 12 books,” “Save ₹1 lakh,” or “Exercise 30 hours.” Kaju suggests the measurement, target, currency, and unit for you, while keeping every choice visible and editable.
>
> LOG PROGRESS IN SECONDS
> • Add or subtract progress with useful shortcuts
> • Set the correct total without losing history
> • Backdate and edit earlier check-ins
> • Undo new entries immediately
>
> STAY ORIENTED, NOT PRESSURED
> • Optional deadlines and remaining-per-week guidance
> • Calm on-pace or behind-pace status
> • Daily, weekly, and monthly recurring goals
> • Automatic milestones and an exact weekly review
>
> BUILT FOR REAL GOAL LISTS
> • Search, pin, categorize, duplicate, pause, complete, and archive
> • Focus on one important move from the Today screen
> • See exact current and target values everywhere
> • Add a glanceable home-screen widget
>
> PRIVATE BY DEFAULT
> Your goals stay on your device unless you choose otherwise. Kaju Goals has no ads, analytics, trackers, or Kaju cloud account. Optional Google Drive sync stores a hidden backup in the Google account you select. You can also save a portable JSON backup or export CSV.
>
> Kaju Goals is open source under the Apache 2.0 license.

Release name: `1.0.0`

Release notes:

> First public release. Create goals naturally, track and correct exact progress, use deadlines and recurring periods, review your week, organize growing lists, and optionally back up to your own Google Drive.

## Availability and audience

- Distribute to all countries and regions offered by Google Play unless the Console reports a legal or payment restriction.
- Phone and tablet form factors only; no Wear OS, TV, Automotive, or XR declaration.
- Target audience: age 18 and over.
- The app is not primarily directed to children and does not participate in the Families program.

## App content

- Ads: No.
- App access: All core functionality is available without an account, membership, or special instructions. Optional Drive sync uses the user's own Google account.
- News app: No.
- Government app: No.
- Health app: No. The app does not diagnose, treat, or track regulated health data.
- Financial features: No. Currency is a generic user-selected goal measurement; the app does not provide payments, investments, lending, banking, financial advice, or money transmission.
- User-generated content/social: No public posting, messaging, profiles, or user-to-user sharing.
- Content rating questionnaire: productivity/utility app; no violence, sexual content, offensive language, controlled substances, gambling, simulated gambling, or public communication.

## Data safety

Conservative declaration based on the production implementation:

- Does the app collect or share required user data types? **Yes — optional collection only**, because optional Drive sync transmits user-created goal content off device through the app.
- Collected type: **App activity → Other user-generated content** (goal titles, targets, categories, notes, dates, and progress records).
- Purpose: **App functionality** (user-requested backup, restore, and cross-device continuity).
- Required or optional: **Optional**; the app works completely without Drive sync.
- Shared with third parties: **No** for Play's sharing declaration; data is sent to the user's selected Google Drive as a service provider/user-directed destination and is not sent to the developer or sold.
- Encryption in transit: **Yes**, Google Drive requests use HTTPS.
- Deletion: **Yes**. Users can delete records locally, delete the hidden Drive backup in the app, clear app storage, and delete portable files from their chosen storage.
- Account creation: **No**; Kaju Goals has no developer-operated account.

The Data safety answer is intentionally conservative. Google Play's current guidance may exempt some user-directed external-drive uploads, but Kaju Goals declares optional user-generated content because the app itself reads and transmits the snapshot through the Drive API.

## Manifest and permission explanation

| Permission | Reason |
| --- | --- |
| Internet / network state | Optional Google authorization and Drive `appDataFolder` sync |
| Notifications | Requested only when the user enables a deadline reminder |
| Biometric / fingerprint compatibility declarations | Optional local app lock through Android's system prompt |
| Wake lock / boot completed / foreground service | Transitive WorkManager support for durable sync and inexact reminder work |

The app does not request location, camera, microphone, contacts, phone, SMS, call log, calendar, health, broad storage, package visibility, accessibility, VPN, device-admin, exact-alarm, or background-location access.

## Assets

- App icon: `docs/play-assets/icon-512.png` (512 × 512 PNG, no alpha)
- Feature graphic: `docs/play-assets/feature-graphic.png` (1024 × 500 PNG, no alpha)
- Phone screenshots: `docs/play-assets/phone/` (minimum two, fictional data only)

