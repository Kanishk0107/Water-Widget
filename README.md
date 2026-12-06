<div align="center">

<img src="docs/logo.svg" width="112" alt="Water Widget logo" />

# Water Widget

**A little reminder to make room for water.**

A minimal Android home-screen widget for tracking your daily glasses.

[![Download APK](https://img.shields.io/badge/Download-Android%20APK-ffffff?style=for-the-badge&logo=android&logoColor=black)](https://github.com/Kanishk0107/Water-Widget/releases/download/v0.1.0/water-widget-v0.1.0.apk)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Android 8+](https://img.shields.io/badge/Android-8%2B-3DDC84?logo=android&logoColor=white)](https://developer.android.com/about/versions/oreo)

</div>

## A simpler way to remember

It is easy to forget to drink water during a busy day. Water Widget keeps a small counter on your home screen, without a dashboard, account, advertising, or an internet connection. This project began as a personal widget for a Nothing Phone (1), with a minimal 2 × 2 design and a goal of 10 glasses.

> **Early release:** The project has built successfully, but it has not yet been verified on a physical Android device or emulator. Please report any issues you encounter.

### What it does

- **Track with a tap:** Use + and − to record your glasses, up to the default goal of 10.
- **Start fresh each day:** Your counter resets based on your phone’s local date; the displayed number refreshes when the widget updates.
- **Get gentle reminders:** Approximately hourly between 9 AM and 9 PM until the goal is reached, if notifications are allowed. Android can delay them.
- **Keep data on your device:** The counter is saved locally. The app does not request internet permission.
- **Make it yours:** Fork the code and change the colors, layout, goal, or reminder schedule.

The widget is provided by a small Android app package with no app-drawer icon. Android shows a one-time setup screen when you add it. Multiple copies share the same count.

## Download and install

1. Download the [**Android APK for v0.1.0**](https://github.com/Kanishk0107/Water-Widget/releases/download/v0.1.0/water-widget-v0.1.0.apk), or open [Releases](https://github.com/Kanishk0107/Water-Widget/releases).
2. On your Android phone, open the downloaded APK. If prompted, permit installation from your browser or file manager, then install.
3. Long-press an empty part of your home screen → **Widgets** → **Water Widget**, and drag it onto the screen.
4. Tap **Add widget** and allow notifications if you want reminders.

Requires Android 8.0 or later and a launcher that supports app widgets. Sizing depends on your launcher’s grid. Remove the widget by long-pressing it; uninstall through **Settings → Apps → Water Widget**.

The initial APK is a **debug build**. Future debug builds made with a different signing key cannot update it in place: uninstalling first may be necessary and will erase saved counts. Release signatures and physical-device compatibility are not yet verified. The download is not a Play Store release.

## Why hydration matters

Drinking enough fluids supports everyday body functions:

- Helps regulate body temperature.
- Helps lubricate and cushion joints.
- Protects the spinal cord and other sensitive tissues.
- Helps the body remove waste through urine, perspiration, and bowel movements.
- Helps prevent dehydration.

Source: [CDC: About Water and Healthier Drinks](https://www.cdc.gov/healthy-weight-growth/water-healthy-drinks/index.html).

**Ten glasses is only this widget’s default counter goal**, not a universal medical recommendation. Glass sizes vary, fluids can come from other drinks and food, and needs differ with activity, climate and health. Follow your clinician’s advice, especially if you have been told to restrict fluids. The [NHS hydration guide](https://www.nhs.uk/live-well/eat-well/food-guidelines-and-food-labels/water-drinks-nutrition/) explains that needs vary. This project does not claim that drinking ten glasses improves skin texture.

## Build it yourself

Android Studio is **not required**. You can use GitHub Actions or a local command-line setup.

### GitHub Actions

1. Fork this repository.
2. In your fork, open **Actions**, enable workflows if prompted, and select **Build Android APK → Run workflow**.
3. When the run succeeds, download **water-widget-apk** from the run’s Artifacts and extract the ZIP. Artifacts can expire and may require a GitHub login.

### Command line

Install **JDK 17**, **Gradle 8.9**, and Android SDK Platform 35 and build tools, and set `ANDROID_HOME` to your SDK location. Then:

```bash
git clone https://github.com/Kanishk0107/Water-Widget.git
cd Water-Widget
gradle :app:assembleDebug
```

The APK will be at `app/build/outputs/apk/debug/app-debug.apk`. The project currently does not include a Gradle wrapper.

### Customize

| Change | File |
| --- | --- |
| Background, border and corners | [background.xml](app/src/main/res/drawable/background.xml) |
| Widget layout, typography and buttons | [widget.xml](app/src/main/res/layout/widget.xml) |
| Daily counter limit | [State.java](app/src/main/java/com/kanishk/waterwidget/State.java) |
| Reminder hours and notification text | [Reminder.java](app/src/main/java/com/kanishk/waterwidget/Reminder.java) |
| Setup description | [SetupActivity.java](app/src/main/java/com/kanishk/waterwidget/SetupActivity.java) |

After changing the goal, also update the setup description, the reminder text, and the initial count text in the layout. Rebuild and install your own APK. A fork with a different application ID and signing key can be installed independently; modifying the ID requires updating the namespace and relevant component names.

## Contribute

Ideas, bug reports, accessibility improvements and pull requests are welcome. Please see [CONTRIBUTING.md](CONTRIBUTING.md). Fork the project, make it your own, or share a useful improvement back with the community.

## Privacy

The counter is stored in Android app preferences on your device. No account, analytics, or network permission is included. Removing the app deletes its local data. Notifications require permission on Android 13 and later.

## License

[MIT](LICENSE) © 2026 Kanishk Bhardwaj. You may use, modify, and redistribute this project under the license terms.
