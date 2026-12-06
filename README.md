<div align="center">

<img src="docs/logo.svg" width="112" alt="Water Widget logo" />

# Water Widget

**Your drink. Your style. Your reminder.**

A minimal, customizable Android home-screen widget.

[![Download Android APK](https://img.shields.io/badge/Download-v2.0%20Preview-white?style=for-the-badge&logo=android&logoColor=black)](https://github.com/Kanishk0107/Water-Widget/releases/download/v2.0.0/water-widget-v2.0.0.apk)
[![Android 8+](https://img.shields.io/badge/Android-8%2B-3DDC84?logo=android&logoColor=white)](https://developer.android.com/about/versions/oreo)
[![MIT License](https://img.shields.io/badge/License-MIT-blue)](LICENSE)

</div>

Water Widget started as a small reminder for a Nothing Phone (1). Version 2 adds personal settings while keeping the counter on your home screen. Use it for water, tea, coffee, or another drink.

> **Preview:** GitHub Actions builds the APK and runs automated counter tests. UI, reminders, photos, history, and actual device behavior still require testing. Please share bugs and screenshots through Issues.

## Make it yours

- **Your drink:** Set a name, emoji, daily goal and cup size.
- **Your look:** Choose dark, light, blue, wallpaper-derived, custom hex color, or a photo. Adjust color-theme opacity and counter text size; photos use a dark overlay.
- **Your rhythm:** Toggle reminders and choose start hour, end hour and frequency. Android can delay them.
- **Multiple widgets:** Track drinks separately, each with its own settings and counter.
- **Recent progress:** Tap the gear → View history to see previously recorded days.
- **Local by design:** Settings, photos, counts and history stay on your device. No account, analytics or internet permission.

The widget counts servings rather than measuring drinks. History displays up to 30 recorded past dates.

## Download and install

[**Download v2.0 preview APK**](https://github.com/Kanishk0107/Water-Widget/releases/download/v2.0.0/water-widget-v2.0.0.apk) · [All releases](https://github.com/Kanishk0107/Water-Widget/releases)

1. Download and open the APK on an Android 8+ phone.
2. If prompted, allow your browser or file manager to install this APK.
3. Long-press the home screen → **Widgets** → **Water Widget**. Place it and complete setup.
4. Tap **⚙** on a widget to change its settings.

**Upgrading from v1:** Preview APKs are debug-signed and may use different keys. If Android refuses the update, uninstall v1 and install v2; this deletes old data. V2 also stores data separately per widget and does not migrate v1 counts. Future builds signed with another key may have the same limitation.

On Android 13+, allow notifications for reminders. To uninstall, use **Settings → Apps → Water Widget**.

## How it works

The + and − controls change a locally stored counter. Each widget starts a new count for the local date when it next refreshes. A scheduler checks approximately hourly for reminders during your chosen hours and stops reminding when the goal is reached. Battery restrictions can delay updates. Android 12+ supports system wallpaper-derived colors; older versions use a dark fallback. The system image picker stores a downscaled photo copy privately.

## Hydration and health

Water helps regulate body temperature, cushion joints, protect sensitive tissues, remove waste and prevent dehydration. [CDC: Water and healthier drinks](https://www.cdc.gov/healthy-weight-growth/water-healthy-drinks/index.html).

**Ten servings is a customizable counter, not a medical recommendation.** Glass sizes and fluid needs vary. Follow your clinician’s advice if you have a fluid restriction. See the [NHS hydration guide](https://www.nhs.uk/live-well/eat-well/food-guidelines-and-food-labels/water-drinks-nutrition/).

## Build and contribute

Android Studio is optional. Fork the repository, open **Actions → Build Android APK → Run workflow**, and download the build artifact. Alternatively install JDK 17, Gradle 8.9 and Android SDK Platform 35, set `ANDROID_HOME`, then run:

```bash
git clone https://github.com/Kanishk0107/Water-Widget.git
cd Water-Widget
gradle :app:testDebugUnitTest :app:assembleDebug
```

Find the APK in `app/build/outputs/apk/debug/`. The project does not yet include a Gradle wrapper. Start customizing with [widget.xml](app/src/main/res/layout/widget.xml), [SetupActivity.java](app/src/main/java/com/kanishk/waterwidget/SetupActivity.java), [WaterWidget.java](app/src/main/java/com/kanishk/waterwidget/WaterWidget.java), [State.java](app/src/main/java/com/kanishk/waterwidget/State.java), and [Reminder.java](app/src/main/java/com/kanishk/waterwidget/Reminder.java).

Use and modify the code under the [MIT License](LICENSE). Contributions are welcome: see [CONTRIBUTING.md](CONTRIBUTING.md).
