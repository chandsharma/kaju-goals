---
layout: page
title: Kaju Goals Privacy Policy
permalink: /privacy/
---

# Kaju Goals Privacy Policy

Effective: 24 November 2026

This Privacy Policy applies to **Kaju Goals**, the Android goal-tracking application. Kaju Goals is local-first, open source, and designed so that the developer does not receive a copy of your goals or progress.

## Information you create

Kaju Goals lets you create goal titles, targets, units, categories, deadlines, reminders, notes, and progress records. This information is stored in the app's private storage on your device. It is used only to provide the goal-tracking features you request.

Kaju Goals does not include advertising, analytics, telemetry, third-party tracking, or crash-reporting services. It does not sell personal information.

## Optional Google Drive sync

If you choose to connect Google Drive, Kaju Goals requests the limited `drive.appdata` authorization scope. The app can access only its own hidden application-data files in the Google account you select; it cannot browse your ordinary Drive files.

The app uploads a versioned snapshot containing your goals and progress directly from your device to that hidden Google Drive storage and downloads it to restore or merge changes. The developer does not operate a Kaju cloud service, does not receive this snapshot, and cannot view it. Google processes the Drive data under Google's terms and privacy policy. Drive sync is optional and the rest of the app works without it.

Drive transfers use HTTPS encryption in transit. The snapshot is integrity-checked but is not separately end-to-end encrypted by Kaju Goals. Access is protected by your Google account and Google's security controls. Kaju Goals uses short-lived Google authorization tokens and does not save OAuth access or refresh tokens.

You can turn sync off without deleting either copy. You can also use **You → Google Drive sync → Delete Drive backup** to permanently remove Kaju Goals backup files from the connected Drive account while keeping local data.

## Portable files

When you choose JSON backup, JSON restore, or CSV export, Android's system document picker lets you select the file or destination. Kaju Goals reads or writes only the file you select. These files are not sent to the developer. You control the location, retention, and sharing of exported files.

## Device security and notifications

Optional app lock uses Android's biometric or device-credential prompt. Kaju Goals receives only the authentication result and never receives or stores fingerprint, face, or screen-lock credential data.

If you enable a reminder, Kaju Goals asks for notification permission on supported Android versions and schedules the reminder on your device. Reminder content is not sent to the developer.

## Android backup and device transfer

Depending on your Android and Google backup settings, the operating system may include Kaju Goals app data in Android cloud backup or device-to-device transfer. This is controlled by Android and the backup provider, not by a Kaju-operated server.

## Retention and deletion

Local records remain until you delete or archive them, clear the app's storage, or uninstall the app. Historical corrections are retained so totals remain explainable. A deleted progress entry may remain as sync-conflict metadata inside a Drive snapshot until that Drive backup is deleted.

You can delete the hidden Drive backup from inside the app as described above. Exported files remain wherever you saved them until you delete them. Because Kaju Goals does not provide or maintain a Kaju account, there is no Kaju account to delete.

## Children

Kaju Goals is a general productivity app and is not directed to children under 13. The app does not knowingly collect children's information for the developer.

## Security

Kaju Goals uses Android application sandboxing, HTTPS for Google Drive communication, minimal permissions, and no embedded API secrets. No method of storage or transmission is completely secure, so you should protect your device and Google account and keep portable backups in a safe location.

## Changes

If this policy changes materially, the effective date above will be updated. The current policy will remain publicly available at this URL.

## Contact

For privacy or support questions, contact [hello@nanti.ai](mailto:hello@nanti.ai).

Source code: [github.com/chandsharma/kaju-goals](https://github.com/chandsharma/kaju-goals)

