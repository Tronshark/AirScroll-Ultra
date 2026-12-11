<p align="center">
  <img alt="AirScroll Ultra logo" src="docs/images/logo.png" width="140" />
</p>

# AirScroll Ultra

AirScroll Ultra is an Android app that lets you control a supported Samsung phone using S Pen air gestures. It turns S Pen motion into an on-screen cursor or scroll actions, so you can interact with your phone without touching the screen.

## Screenshots

<p align="center">
  <img src="docs/images/mouse-mode.jpg" alt="Mouse mode" width="240" />
  <img src="docs/images/scroll-mode.jpg" alt="Scroll mode selected" width="240" />
  <img src="docs/images/settings.jpg" alt="Settings screen" width="240" />
</p>

## Features

### Air Mouse mode
- Move the on-screen cursor by moving the S Pen in the air.
- Press the S Pen button to click or drag.
- Useful for general hands-free navigation and precise control.

### Scroll mode
- Use S Pen button gestures to scroll or trigger actions.
- Handy for hands-free scrolling in apps like **Instagram Reels**, **TikTok**, and **YouTube Shorts**.
- Includes customizable scroll actions (single press / double press / long press) and scroll distance.

### Customizable settings
- Cursor size, speed/sensitivity, and opacity.
- Auto-hide cursor delay.
- Optional S Pen sleep setting (to reduce battery use when idle).

### Built-in setup guide
- Tap the **`?`** icon on the home screen for setup instructions and permission guidance.

## How It Works

1. AirScroll Ultra connects to the Samsung S Pen Remote (Air Actions) SDK.
2. It reads motion and button input from the S Pen.
3. It displays a cursor overlay and performs actions using Android’s Accessibility Service.

> Note: Due to Android Accessibility limitations, some gestures are executed after the S Pen gesture is completed.

## How to Use

1. Install the APK on a supported Samsung phone.
2. Open **AirScroll Ultra**.
3. Tap the **`?`** icon and follow the setup guide.
4. Enable the **AirScroll Ultra Accessibility Service** when prompted.
5. Select **Mouse** or **Scroll** mode.
6. Use your S Pen air gestures to control the phone.

**Tip:** Some banking/payment apps may block Accessibility services. If needed, temporarily turn off the AirScroll Ultra Accessibility Service.

## Supported Devices

AirScroll Ultra works only on **Samsung devices with an S Pen that supports Air Actions** (Bluetooth + motion/gyroscope).

Commonly supported devices include:
- Samsung Galaxy **Note10** series
- Samsung Galaxy **S20 Ultra to S24 Ultra** series
- Samsung Galaxy **Tab S6 and newer** (depends on the S Pen model)

**Requirements**
- Samsung S Pen with Air Actions support
- Android 12 or newer

> Not supported on non-Samsung devices or S Pen models without Air Actions motion support. Some newer S Pen models (for example, S25 Ultra) do not include the required Air Actions hardware.

## Bug Fixes Included

- Fixed a stuck state where mode could appear ON but S Pen connection had failed.
- Fixed S Pen reconnect issues caused by stale connection state.
- Improved mode start/stop handling in the Accessibility service.
- Fixed gesture/click reliability issues.
- UI refresh (home/settings/navigation/icon) and app rebrand to AirScroll Ultra.

## Download

Download the latest APK from the [Releases](../../releases) page.

## Support

If you find AirScroll Ultra useful, you can support development here:

<a href="https://www.buymeacoffee.com/tronshark" target="_blank"><img src="https://cdn.buymeacoffee.com/buttons/v2/default-yellow.png" alt="Buy Me A Coffee" height="60" /></a>

## Build From Source

```bash
git clone https://github.com/Tronshark/AirScroll-Ultra.git
```

Open the project in Android Studio, configure your Android SDK (`local.properties`), then build:

```bash
./gradlew :app:assembleDebug
```


## Distribution / F-Droid-style repositories

The application code is GPL-3.0 and Free Software. However, the app depends on Samsung's **proprietary S Pen Remote SDK** (`libs/*.jar`) to access Air Actions motion and button events. Because these are prebuilt closed-source binaries, the app does not meet the official F-Droid inclusion policy and is intended for repositories that allow essential non-free components (for example IzzyOnDroid, where it is flagged `NonFreeComp`).

There are no ads, analytics, trackers, or Firebase/Play Services dependencies. Fastlane metadata for Android app repositories is available under `fastlane/metadata/android/en-US/`.

## Legal

"Samsung" and "S Pen" are registered trademarks of Samsung Electronics Co., Ltd.  
This app is not affiliated with, endorsed, or sponsored by Samsung Electronics Co., Ltd.
