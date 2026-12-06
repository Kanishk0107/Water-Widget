# Water Widget

An Android 8+ home-screen widget. No launcher icon. Displays a water drop, 0–10 count, a glass emoji and minus/plus controls. All widgets share one daily count, stored locally. Count resets for the phone's local date. A one-time setup appears when adding the widget to ask for notification permission. Approximately hourly reminders operate between 9 AM and 9 PM until the goal is met; Android battery management can delay them. To remove the widget, long-press and remove it. To uninstall, go to Settings > Apps > Water Widget.

## Build an APK with GitHub Actions (no Android Studio)

1. Create a private GitHub repository and upload the CONTENTS of this project, including the hidden `.github` folder, to its root. You should see `settings.gradle`, the `app` folder, and `.github` at the root.
2. Open the repository's Actions tab and allow Actions if prompted. Select `Build Android APK`, then `Run workflow`. A push will also start a build.
3. Open the completed green run. Download `water-widget-apk` from Artifacts and unzip it to obtain `app-debug.apk`. The APK is a debug build for personal use; each unrelated build can use a different signing key, so uninstalling the old version may be needed before installing a new one (which clears its data).
4. Transfer the APK to your Android phone, open it from Files and allow installation from that specific source if Android asks. Install the APK. Only install a file built from source you trust.
5. Long-press a blank part of the home screen > Widgets > Water Widget; drag it onto the screen. Tap Add widget and allow notifications. Denying permission keeps counting functional but disables reminders. It can also be enabled later in Settings > Apps > Water Widget > Notifications.

No APK was included until this project has been built successfully. No Android Studio is required, but GitHub Actions must be available on your account. On-device appearance varies with launcher grid size and font settings.
