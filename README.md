<div align="center">

# Trellis

**Give the websites you use every day an Android app of their own. Ad blocking and userscripts come with it.**

[![Download APK](https://img.shields.io/badge/Download%20APK-fdba3b?style=for-the-badge&logo=android&logoColor=black)](https://github.com/YOUR_NEW_GITHUB_USERNAME/trellis/releases)

[![Latest pre-release](https://img.shields.io/github/v/release/YOUR_NEW_GITHUB_USERNAME/trellis?include_prereleases&label=pre-release&color=fdba3b)](https://github.com/YOUR_NEW_GITHUB_USERNAME/trellis/releases)
[![Build](https://img.shields.io/github/actions/workflow/status/YOUR_NEW_GITHUB_USERNAME/trellis/build-apk.yml?branch=main&label=build)](https://github.com/YOUR_NEW_GITHUB_USERNAME/trellis/actions/workflows/build-apk.yml)
![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-2.0-7F52FF?logo=kotlin&logoColor=white)
[![License: PolyForm Noncommercial](https://img.shields.io/badge/license-PolyForm%20Noncommercial-blue)](LICENSE)

[Features](#features) · [Install](#install) · [Userscripts](#userscript-support) · [Privacy](#privacy) · [Build](#build-it-yourself) · [License](#license)

</div>

---

## What it does

Type in a site's address and Trellis puts it on your shelf as an app. From then on it runs full screen, shows up separately in Recents, and reopens on the page you last had up.

A site doesn't have to support installing as a PWA for this to work. You can also keep two accounts apart by giving an app its own login. Everything runs on the phone: there is nothing to sign up for, and nothing is tracked.

People who know Hermit or Native Alpha will recognize the idea. Trellis adds an ad blocker, a userscript engine, a tabbed browser, a downloads manager and media controls to it.

> [!NOTE]
> This is **beta** software and some things will break. When they do, [open an issue](https://github.com/YOUR_NEW_GITHUB_USERNAME/trellis/issues).

## Features

### Apps from websites

- Every site you add has a shelf icon and a Recents entry, and fills the screen with no address bar in the way.
- Switch away and the page is kept for you. Back out completely and the app starts over the next time.
- Sign-ins carry across all your apps. **Separate login** walls one off when you need a second account.
- Each app has its own switches for JavaScript, cookies, ad blocking, fullscreen, desktop mode, data saver, location, camera, microphone and protected media, plus its own page zoom and text size.
- Hold an app to wipe its cache or all of its data. Nothing else on the shelf is affected.
- A small floating ball at the screen edge gives you reload, home, the ad blocker, scripts, text size, desktop mode and an app switcher.

### Downloads manager

- One list for everything saved from your apps and the browser, newest at the top and grouped by day.
- Narrow it to videos, images, audio or PDFs, or search by file name.
- Each entry shows the file's size and the site it came from, with thumbnails for pictures and videos.
- Follow a download as it runs, cancel it, or try again if it failed. A retry uses the same sign-in as the app that started it.
- Open, share or delete files, or copy the original link.
- Files that a page builds itself, such as a video joined from a stream, are saved too.

### Pull to reload

- Drag down from the top of a page to load it again.
- It only reacts when the page was already at its top, so chats and feeds that scroll inside a page aren't reloaded by accident.
- Don't want it? There is a switch in Settings.

### Ad blocker

- Nothing is blocked until you switch it on, and the app explains what will change before you do.
- Filters come from EasyList, EasyPrivacy, uBlock Origin, Peter Lowe and AdGuard Mobile. Trellis fetches them from the publishers and renews them every few days.
- It stops requests from pages and service workers, then tidies up the empty boxes with site-specific hiding rules.
- Tap **Hide an element** to remove something yourself. One tap undoes it, and **My filters** holds the rules you've made.
- You can switch it off for a single app or a single site.

Filtering is done by [adblock-rust](https://github.com/brave/adblock-rust), the engine Brave wrote, compiled into the app. uBlock Origin itself is a browser extension and can't be loaded in an Android WebView.

### Userscripts

- Runs scripts at document start, ahead of the page's own JavaScript.
- Comes with a manager and a code editor.
- Understands Tampermonkey and Greasemonkey scripts. The [table below](#userscript-support) lists what is covered.

### Browser

- Tabs that are still there after a restart.
- History you can clear.
- A button to turn the page you're on into an app.

### Media in the background

- Leave an app and its audio or video plays on.
- Your lock screen and notifications get the title, artist or channel, cover art and a seek bar.
- Playlists get next and previous buttons. For anything else, those buttons jump 10 seconds.

### Desktop mode

- Requests a site's desktop layout in the same way as Chrome's "Desktop site" option.
- Cloudflare's human check rejects it, since a WebView always sends the app's name with its requests. Trellis notices the check and offers to load the mobile site at desktop width.

### Shelf and home screen

- A 2x2 folder widget with three large icons for direct launch, and smaller ones that open the full set.
- Show the shelf as icons, a grid or a list, sorted by last use, name or date added, or arranged by hand. The widget keeps the same order.
- Pick an accent color and a background.
- Request 60, 90 or 120 Hz, or let Adaptive decide, where the phone allows apps to choose. Unsupported rates can't be selected.
- New users get a short tour, which can be replayed from Settings.

### Screen time and battery

- Time spent in each app, viewed by the hour or over a day, a week, 14 days, a month or a year.
- A rough figure for the battery each app used while open, with a shortcut to Android's own battery page for precise numbers.

### And also

- Backup files that carry your apps and settings to another phone. Logins are left out to keep them safe.
- Optional multi-finger gestures to reload, go back or forward, and change apps.
- Cache that is trimmed once it reaches 500 MB, without signing you out.
- A notice when there is a new release. You can also check by hand on the About screen.

## Install

You need a phone on **Android 8.0 (API 26)** or later.

1. Get `Trellis-app-release-beta.apk` from the latest entry under [Releases](https://github.com/YOUR_NEW_GITHUB_USERNAME/trellis/releases).
2. Open it. Android may ask you to allow installs from your browser or file manager.
3. In Trellis, press **+** and type a site's address.

[Obtainium](https://github.com/ImranR98/Obtainium) works as well: give it `https://github.com/YOUR_NEW_GITHUB_USERNAME/trellis` and enable pre-releases, because every release is a beta at the moment.

**For the widget,** long-press the home screen, open **Widgets**, find **Trellis** and drag out **App folder**. Launchers differ a little in how they name these steps.

## Userscript support

Open a `.user.js` link to install a script, or write your own in the editor. A script is active wherever its metadata matches, in apps and in the browser.

| Area | What works |
| --- | --- |
| Metadata | `@match`, `@include`, `@exclude`, `@run-at`, `@require`, `@resource`, `@connect` |
| Stored values | `GM_getValue`, `GM_setValue`, `GM_deleteValue`, `GM_listValues`, `GM_addValueChangeListener`, `GM_removeValueChangeListener` |
| Page and system | `GM_addStyle`, `GM_addElement`, `GM_setClipboard`, `GM_notification`, `GM_openInTab`, `GM_download` |
| Requests | `GM_xmlhttpRequest`, `GM.xmlHttpRequest` |
| Bundled resources | `GM_getResourceText`, `GM_getResourceURL` |
| Menu, info and log | `GM_registerMenuCommand`, `GM_unregisterMenuCommand`, `GM_info`, `GM_log` |

> [!WARNING]
> A userscript has full access to the pages it matches, including what you type there. Stick to scripts from people you trust.

## Privacy

There is no account system, no analytics and no crash reporter. The shelf, history, sign-ins and usage figures are stored on the phone and nowhere else.

Besides the pages you visit, these are the connections Trellis makes:

| Where | What for |
| --- | --- |
| The filter lists' publishers | Fetching and renewing block lists |
| GitHub | Looking for a new version, and Brave's adblock-resources scripts |
| jsDelivr | uBlock Origin's helper scripts for the ad blocker |
| Sites on your shelf | Their icons |
| Wherever a page hosts its cover art | The picture in the media notification |

Text typed in the address bar that isn't an address is searched on Google. As with any browser, a site can see that you visited it.

## Build it yourself

Install these first:

- JDK 17
- The Android SDK with API 35, and an NDK
- Rust and [cargo-ndk](https://github.com/bbqsrc/cargo-ndk), which compile the ad block engine

```bash
git clone https://github.com/YOUR_NEW_GITHUB_USERNAME/trellis.git
cd trellis

# Compile the ad block engine into app/src/main/jniLibs
rustup target add aarch64-linux-android armv7-linux-androideabi x86_64-linux-android
(cd native/adblock && cargo ndk -t arm64-v8a -t armeabi-v7a -t x86_64 -P 26 -o ../../app/src/main/jniLibs build --release)

./gradlew assembleDebug
```

Look for the result at `app/build/outputs/apk/debug/app-debug.apk`.

For `./gradlew assembleRelease`, set `TRELLIS_SIGNING_PROPERTIES` to the path of a `keystore.properties` file to sign with your key. If it isn't set, the debug key is used. Android won't install your build over an official one, because the official key is private.

| Part | Built with |
| --- | --- |
| App | Kotlin 2.0 on Java 17 |
| Ad block engine | Rust, using Brave's adblock-rust |
| Android versions | Targets 15 (API 35), runs on 8.0 (API 26) and up |
| Pages | Android WebView and AndroidX WebKit |
| Database | Room over SQLite |
| HTTP | OkHttp |
| Interface | Android Views with Material 3 |

## Contributing

Found a bug or want something added? [Issues](https://github.com/YOUR_NEW_GITHUB_USERNAME/trellis/issues) is the place. Bug reports are easiest to act on when they name the phone, its Android version and the site. Past changes are in the [changelog](CHANGELOG.md).

## Thanks

The ad blocker rests on other people's work: Brave's [adblock-rust](https://github.com/brave/adblock-rust) and [adblock-resources](https://github.com/brave/adblock-resources), and the lists kept up by [EasyList](https://easylist.to), [uBlock Origin](https://github.com/uBlockOrigin/uAssets), [Peter Lowe](https://pgl.yoyo.org/adservers/) and [AdGuard](https://github.com/AdguardTeam/AdguardFilters).

## License

Copyright (c) 2026 Elrin Sufian. The code written for Trellis is under the [PolyForm Noncommercial License 1.0.0](LICENSE).

Personal and other noncommercial use is fine, and so is modifying it or passing it on, provided the license and copyright notice go along. Selling it or using it commercially is not allowed. The [LICENSE](LICENSE) file has the actual terms; this paragraph only sums them up.

### Name and icon

The Trellis name and icon identify this project. Personal builds can keep them. If you publish a modified version, use your own name, icon and `applicationId`, so nobody mistakes it for the official one.

### Third-party code

These parts keep their own licenses:

| Component | License |
| --- | --- |
| [adblock-rust](https://github.com/brave/adblock-rust) by Brave | Mozilla Public License 2.0 |
| [jni](https://github.com/jni-rs/jni-rs) and [serde_json](https://github.com/serde-rs/json) | MIT or Apache License 2.0 |
| AndroidX, Material Components and Room | Apache License 2.0 |
| [OkHttp](https://github.com/square/okhttp) | Apache License 2.0 |
| Kotlin and kotlinx.coroutines | Apache License 2.0 |

The app also lists them, under **Settings → About Trellis & Licenses**. Filter lists and helper scripts are not shipped with Trellis. The app downloads them from their publishers, whose licenses apply.
