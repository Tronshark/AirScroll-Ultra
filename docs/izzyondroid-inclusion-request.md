[AppRequest] AirScroll Ultra

**App name:** AirScroll Ultra
**Package name:** pl.tronshark.airmouse
**Source code:** https://github.com/Tronshark/AirScroll-Ultra
**License:** GPL-3.0
**Release APK:** https://github.com/Tronshark/AirScroll-Ultra/releases/tag/v1.0.1
**Category:** System / Utilities
**Version:** 1.0.1 (versionCode 2)

**Short description:** Control your Samsung phone with S Pen air gestures - air mouse and scroll.

**Description:**
AirScroll Ultra turns a Samsung S Pen into a touchless remote. Air Mouse mode moves an on-screen cursor from S Pen motion; Scroll mode scrolls feeds and short-form video apps with configurable S Pen button gestures. Cursor size, speed, opacity and auto-hide are customizable, and a built-in guide explains setup. Requires Android 12+ and a Samsung device whose S Pen supports Air Actions. No ads, analytics, tracking, account, or data collection.

**Non-free components disclosure:**
The app includes Samsung's S Pen Remote SDK as two prebuilt JAR files:
- `libs/sdk-v1.0.0.jar` (SsdkVendorCheck / SsdkUnsupportedException)
- `libs/spenremote-v1.0.1.jar` (SpenRemote, AirMotionEvent, ButtonEvent, SpenUnitManager, etc.)

These are essential to the app's core functionality: they provide the Air Actions motion and button events that the entire app is built around. Without them, the app cannot receive any S Pen input and simply cannot work. The application code itself is GPL-3.0 and free software. I understand these dependencies will likely be flagged with the `NonFreeComp` anti-feature.

**Other checks:**
- No Firebase, Crashlytics, Google Play Services, ads or analytics.
- Google Play In-App Review and placeholder analytics settings have been removed.
- APK is signed with the developer's release key (v3 scheme), is not debuggable, and is available on the tagged v1.0.1 GitHub release.
- Fastlane metadata (short/full description, icon, screenshots, changelog) is in `fastlane/metadata/android/en-US/`.

Please let me know if anything else is needed.

---

Submitted as https://codeberg.org/IzzyOnDroid/repodata/issues/1092
