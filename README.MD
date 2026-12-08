<p align="center">
  <img alt="AirScroll Ultra logo" src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.webp" width="128" height="128" />
</p>

# AirScroll Ultra

AirScroll Ultra is an Android app that lets you control your Samsung phone with S Pen air gestures. It uses the S Pen gyroscope to move a cursor on screen and lets you perform actions without touching the display.

## Features

- **Air Mouse mode** — Move the cursor by moving the S Pen in the air and press the S Pen button to click/drag.
- **Scroll mode** — Use S Pen button gestures to scroll or trigger actions.
- **Customizable settings** — Cursor size, sensitivity, opacity, hide delay, and S Pen sleep option.
- **Simple setup guide** — Built into the app (tap the `?` icon on the home screen).

## How It Works

1. The app connects to the Samsung S Pen Remote (Air Actions) SDK.
2. It reads S Pen motion/button events from the S Pen gyroscope/button.
3. It shows a cursor overlay and performs gestures using Android's Accessibility Service.

> Note: Because of Android Accessibility limitations, some gesture actions are completed after the S Pen gesture ends (not always in real time while drawing the gesture).

## How to Use

1. Install the APK on a supported Samsung phone.
2. Open **AirScroll Ultra**.
3. Tap the **`?`** icon and follow the setup guide.
4. Enable the **AirScroll Ultra Accessibility Service** when prompted.
5. Choose **Mouse** or **Scroll** mode from the home screen.
6. Use your S Pen air gestures to control the phone.

### Tips

- If you need to use apps that block Accessibility (for example some payment apps), temporarily turn off the AirScroll Ultra Accessibility Service.
- If the mode does not start after an S Pen connection issue, toggle the mode again. (This build includes a fix for a stuck mode state.)

## Supported Devices

AirScroll Ultra works only on **Samsung devices with an S Pen that supports Air Actions (Bluetooth + motion/gyroscope)**.

Typical supported devices include:
- Samsung Galaxy **Note10** series
- Samsung Galaxy **S20 Ultra to S24 Ultra** series
- Samsung Galaxy **Tab S6 and newer** (depends on S Pen model/support)

**Requirements**
- Samsung S Pen with Air Actions support
- Android 12 or newer

> Not supported on non-Samsung devices or S Pen models without Air Actions motion support. Samsung removed Bluetooth/air-motion features from some newer S Pen models (for example S25 Ultra), so compatibility depends on the phone + S Pen hardware.

## Bug Fixes (This Build)

- Fixed a case where Mouse/Scroll mode could get stuck as “ON” when S Pen connection failed.
- Fixed S Pen reconnect issues caused by stale connection state.
- Fixed mode start/stop race conditions in the accessibility service.
- Fixed click/gesture handling issues (invalid tap path / stale press state).
- UI updates: refreshed Home/Settings design, bottom navigation, and app icon/name.

## Download

Download the latest APK from the [Releases](../../releases) page.

## Build From Source

1. Clone the repository:
   ```bash
   git clone https://github.com/Tronshark/AirScroll-Ultra.git
   ```
2. Open the project in Android Studio.
3. Add your Android SDK path in `local.properties` (or let Android Studio generate it).
4. Build/install the debug APK:
   ```bash
   ./gradlew :app:assembleDebug
   ```

> This project uses Firebase dependencies. If you do not have a `google-services.json` file, configure Firebase for your own package/app or remove Firebase dependencies before building.

## Tech Stack

- Kotlin + Jetpack Compose
- Android Accessibility Service
- Samsung S Pen Remote SDK
- Hilt

## Legal

"Samsung" and "S Pen" are registered trademarks of Samsung Electronics Co., Ltd.  
This app is not affiliated with, endorsed, or sponsored by Samsung Electronics Co., Ltd.
