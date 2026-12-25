<div align="center">

<img src="docs/logo.svg" width="120" alt="Solstrellis logo">

# Solstrellis

**Turn any website into its own Android app, with ad blocking, userscripts and background playback built in.**

[![Download APK](https://img.shields.io/badge/Download%20APK-fdba3b?style=for-the-badge&logo=android&logoColor=black)](https://github.com/ElrinSufian/solstrellis/releases)

[![Release](https://img.shields.io/github/v/release/ElrinSufian/solstrellis?label=release&color=fdba3b)](https://github.com/ElrinSufian/solstrellis/releases)
[![Build](https://img.shields.io/github/actions/workflow/status/ElrinSufian/solstrellis/build-apk.yml?branch=main&label=build)](https://github.com/ElrinSufian/solstrellis/actions/workflows/build-apk.yml)
![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white)
[![License](https://img.shields.io/badge/license-PolyForm%20Noncommercial%201.0.0-blue)](LICENSE)

[Install](#install) · [First steps](#first-steps) · [Features](#features) · [Userscripts](#userscript-reference) · [Privacy](#privacy-and-permissions) · [Building](#building) · [Licensing](#licensing)

</div>

Plenty of sites have no Android app, or have one you'd rather not install. Solstrellis gives such a site an icon, a window of its own in Recents and the whole screen to work with. You decide what each one may do: which gets your camera, which stays signed in to a second account, which needs your fingerprint to open.

It needs no Solstrellis account and has no ads or analytics.

> [!IMPORTANT]
> Solstrellis used to be called **Trellis**. It's the same app. If something breaks, please [report it](https://github.com/ElrinSufian/solstrellis/issues).

## Install

Solstrellis runs on **Android 8.0 or newer**, on arm64, 32-bit ARM and x86_64 devices.

1. Open [Releases](https://github.com/ElrinSufian/solstrellis/releases) and download `Solstrellis-app-release.apk` from the newest one.
2. Open the file. If Android blocks it, allow installs from the app you downloaded it with.
3. Start Solstrellis. A short tour points out the main buttons.

**Updates.** Solstrellis looks for a new version when you open it, shows you what changed, and can download it and hand it to Android's installer. You can skip a version, or check yourself under **Settings > About**. Releases are all signed with the same key, so each installs over the last and keeps your data.

**Obtainium.** Add `https://github.com/ElrinSufian/solstrellis` as a source.

> [!IMPORTANT]
> **Coming from 1.0.1-beta or older?** From 1.0.2 on, Solstrellis has a new app ID, so Android installs it next to the old one instead of over it. Make a backup in the old app's Settings, install the new version, restore the backup, then uninstall the old one. You'll need to sign in to your sites again, and set up app locks, categories, dark mode, custom CSS and extra domains again. This happens only once: later updates install over 1.0.2.

## First steps

| To do this | Go here |
| --- | --- |
| Add a site | Tap **+** and enter its address. You can also share a link to Solstrellis from another app |
| Change one app | Hold its icon, then **Web App Settings** |
| Change every app at once | **Settings > Default app settings** |
| Reach tools while in an app | Tap the small ball at the edge of the screen |
| Turn on ad blocking | **Settings > Ad blocking** |
| Put an app on your home screen | Hold its icon, then **Add to home screen** |
| Add the folder widget | Hold your home screen, open **Widgets** and find **Solstrellis** |

## Features

### Web apps

- **A window each.** Every app has its own entry in Recents. Leave it and your page is still there when you come back; close it and it starts fresh.
- **Set up from the site.** Name, icon, colors and start page are read from the site's web manifest when it has one. You can type another name or upload your own icon.
- **Separate logins.** Apps normally share sign-ins with each other and the browser. Give one a login of its own to use a second account on the same site.
- **Extra domains.** List other addresses that should stay inside an app, such as a company sign-in page. Other outside links open in a small in-app browser.
- **Floating ball.** Reload, go to the shelf, open the shield or your scripts, resize the page and text, switch to the desktop site, copy the link, find text on the page, or open it in another browser.
- **App switcher.** Jump between open apps without going back to the shelf.
- **Site notifications.** Notifications a site sends while its app is running appear as normal Android ones.
- **Shared workers.** Web apps that depend on them, some Matrix clients for example, get a stand-in that Android's WebView lacks.
- **File uploads and fullscreen video** work as they do in a browser.

Each app can follow the defaults or have its own choice for:

| Group | Settings |
| --- | --- |
| Access | JavaScript, files from other sites, insecure pages, location, camera, microphone, protected video |
| Cookies and ads | Cookies, third-party cookies, ad blocking |
| Display | Fullscreen, pinch to zoom, desktop site, images off to save data |
| Its own only | Separate login, unlock required, extra domains, forced dark mode, custom CSS |

Clearing one app's data signs you out of its site and leaves the other apps signed in. Apps that share sign-ins also share a cache, so clearing the cache of one clears it for them all.

### App lock

- Protect all of Solstrellis, or only the apps you pick, with your fingerprint, face or screen lock.
- Lock again at once, or after 1, 5 or 15 minutes away.
- Locked screens can be blanked in Recents, which also blocks screenshots of them.

### Shield, the ad blocker

The shield is **off until you turn it on**. It then works in your apps and in the browser.

- **Blocking** stops ads, trackers and pop-ups before they load, including requests made by service workers.
- **Hiding** removes the gaps that ads leave behind.
- **Page fixes** deal with ads built into a page and with "turn off your ad blocker" walls.
- **Keep pages working** hands a page a harmless replacement for some blocked scripts, so it doesn't break.
- **Hide an element** lets you tap anything on a page to remove it, with undo.
- **My filters** takes your own rules in the usual ad blocker syntax.
- Counters show the ads, trackers and pop-ups stopped. One switch turns the shield off for a site.

It uses EasyList, EasyPrivacy, five uBlock Origin lists, Peter Lowe's list and AdGuard's mobile ads list. They renew themselves about every four days. The matching is done by [adblock-rust](https://github.com/brave/adblock-rust), the engine from the Brave browser.

### Userscripts

- Install from a link, a file or a `.user.js` page, or write a script in the app.
- The editor has undo and redo, find and replace, comment toggling, go to line, bracket jumping and keyboard shortcuts.
- Opening the script list checks for updates, at most once a day. An update that asks for more access waits for your approval.
- A console collects script logs and errors, and menu commands that scripts add are within reach on the page.
- Scripts can be saved to a file, switched off, or have their stored values cleared.

Supported metadata and functions are in the [reference](#userscript-reference).

### Browser

- Tabs that come back after a restart, and **incognito tabs** that stay out of history and are wiped when the last one closes.
- Browsing history you can clear one page at a time or all at once.
- Desktop site and page size for each tab, find in page, and sharing the shield and scripts with your apps.
- Hold a link or picture to open it in a new tab, copy it or download it.
- Turn the current page into an app from the menu.

### Background playback

- Sound and video keep going after you leave an app or lock the phone.
- The notification and lock screen show the title, artist, cover and a seek bar.
- Previous and next change track on sites with a playlist. Elsewhere they skip 10 seconds.
- Playback gives way to calls and other media apps, and pauses when headphones are unplugged.

### YouTube extras

Both are off at first. Turn them on in a YouTube app's own settings.

- **Skip parts of videos** jumps over sponsors, intros, subscribe reminders and the parts of music videos without music. Viewers mark these on [SponsorBlock](https://sponsor.ajay.app). You pick which kinds to skip, and can undo any skip.
- **App-like YouTube** opens videos over the page you were on. A swipe down or back turns one into a small player that plays on while you browse, and turning the phone fills the screen. It also removes the buttons and popups for YouTube's own app, stops taps from flashing or selecting text, and starts videos at a quality you set, up to 4K.

### Downloads

- One list for all apps and the browser, grouped by day, with search and filters for videos, images, audio, PDFs and other files.
- Live progress, cancel, and another try for failed downloads.
- Thumbnails, file size, source site and the space your downloads take up.
- Open, share or delete a file, or copy its link.
- Files a page creates by itself are saved too.

### Desktop sites and blocked sites

- Solstrellis can ask any site for its desktop version.
- Some Cloudflare checks keep coming back in desktop mode. When one returns three times within two minutes, Solstrellis offers the mobile version in a desktop-width layout. You can also set it to always or never do that.
- Some sites refuse to run inside other apps. Those can open in Chrome, Brave or Microsoft Edge instead, once or every time.

### Shelf and home screen

- Icons, grid or list view, picked under Customize, with search.
- Sort by last used, name or date added, or drag apps into your own order.
- Categories, such as Social or Work, to filter the shelf.
- Home screen shortcuts for single apps.
- Two folder widgets: a resizable one with three large icons that open directly, and a classic one the size of a single icon.

### Look and motion

- Any accent color and background color, five gradient palettes, and glows with adjustable color, brightness and angle.
- A glass look, a dimmed background inside apps, and a loading bar you can hide.
- 60, 90 or 120 Hz, your screen's other rates, or an adaptive mode that slows down when nothing moves. This needs a phone that lets apps choose.

### Gestures

| Gesture | Does | At first |
| --- | --- | --- |
| Pull down at the top of a page | Reloads it | On |
| Two fingers down | Reloads it | On |
| Two fingers sideways | Goes back or forward | On |
| Three fingers sideways | Switches app | Off |

### Screen time and battery

- Time in each app and in the browser, by day, week, 14 days, month or year, with an hourly view.
- An estimate of the battery used while each app was open.

### Storage and backup

- Temporary files clear themselves when they pass 300 MB. You can also clear them by hand, or each time you leave an app. You stay signed in either way.
- A backup file holds your apps, icons, scripts with their stored values, filters, browser history and settings.
- **Not in a backup:** sign-ins, app locks, categories, custom CSS, forced dark mode, extra domains, downloads and usage figures.

> [!CAUTION]
> Backup files aren't encrypted. They contain your browser history and anything your scripts have stored, so keep them somewhere private.

## Userscript reference

**Metadata:** `@name`, `@namespace`, `@version`, `@description`, `@author`, `@match`, `@include`, `@exclude`, `@exclude-match`, `@run-at`, `@grant`, `@require`, `@resource`, `@connect`, `@noframes`, `@updateURL`, `@downloadURL`

| Purpose | Functions |
| --- | --- |
| Storage | `GM_getValue`, `GM_setValue`, `GM_deleteValue`, `GM_listValues`, `GM_getValues`, `GM_setValues`, `GM_deleteValues` |
| Watching storage | `GM_addValueChangeListener`, `GM_removeValueChangeListener` |
| Network | `GM_xmlhttpRequest`, `GM_download` |
| Page | `GM_addStyle`, `GM_addElement` |
| Resources | `GM_getResourceText`, `GM_getResourceURL` |
| Phone | `GM_setClipboard`, `GM_notification` (as a short on-screen message), `GM_openInTab` |
| Menu and logs | `GM_registerMenuCommand`, `GM_unregisterMenuCommand`, `GM_log`, `GM_info` |

> [!WARNING]
> A script can read and change everything on the pages it matches, passwords included. Only install scripts you trust.

## Privacy and permissions

Solstrellis has no server of its own and collects nothing. Your shelf, history, sign-ins and usage figures stay on your phone. Android's cloud backup and phone transfer skip your sign-ins and the app's database.

Apart from the pages you open, Solstrellis connects to:

| Address | Reason | When |
| --- | --- | --- |
| GitHub | New versions, their notes and the APK | When you open Solstrellis, at most every 5 minutes |
| easylist.to, ublockorigin.github.io, pgl.yoyo.org, filters.adtidy.org | Block lists | With the shield on |
| GitHub, jsDelivr | Helper scripts for the shield | With the shield on |
| Sites you add | Icon and web manifest | When you add them |
| Addresses named by your userscripts | Script updates, libraries and resources | If you use scripts |
| Wherever a page keeps its cover art | Picture for the media notification | During playback |
| SponsorBlock | Parts to skip in YouTube videos. It's sent the first four characters of a code made from the video's ID, which many videos share, and never the ID | With Skip parts of videos on |
| Google Search, or the search engine you pick | Searches | When you type words in the address bar, or while you type them if you turn on search suggestions |

The sites you visit can still see your visit, as in any browser.

| Android permission | Used for |
| --- | --- |
| Internet, network state | Loading pages |
| Notifications | Media controls and site notifications |
| Foreground service, media playback | Playing after you leave an app |
| Install packages | Installing Solstrellis updates |
| Camera, microphone, audio settings, location | Sites you allow. Each also has a switch in Solstrellis |
| Write to storage | Downloads, on Android 9 and older only |

## Building

You need JDK 17, the Android SDK with API 35 and an NDK, plus Rust with [cargo-ndk](https://github.com/bbqsrc/cargo-ndk).

```bash
git clone https://github.com/ElrinSufian/solstrellis.git
cd solstrellis
rustup target add aarch64-linux-android armv7-linux-androideabi x86_64-linux-android

# The ad blocking engine
cd native/adblock
cargo ndk -t arm64-v8a -t armeabi-v7a -t x86_64 -P 26 -o ../../app/src/main/jniLibs build --release
cd ../..

# The app, written to app/build/outputs/apk/debug/
./gradlew assembleDebug
```

To sign a release build with your own key, point `TRELLIS_SIGNING_PROPERTIES` at a properties file holding `storeFile`, `storePassword`, `keyAlias` and `keyPassword`, then run `./gradlew assembleRelease`. Without it, the debug key is used. A build of yours can't replace an official one, since the keys differ.

The app is written in Kotlin with Android Views, Room and AndroidX WebKit. The folders under `app/src/main/java/dev/sufian/trellis` are `data` (database, settings, backups), `engine` (pages, shield, scripts, media) and `ui` (screens).

## Contributing

Bug reports and ideas go in [Issues](https://github.com/ElrinSufian/solstrellis/issues). For a bug, please include your phone, its Android version, the Solstrellis version and the site. The [changelog](CHANGELOG.md) lists what each release brought.

## Licensing

### Solstrellis

Copyright (c) 2026 Elrin Sufian.

The source is public under the [PolyForm Noncommercial License 1.0.0](LICENSE). It is source-available rather than open source, because commercial use isn't allowed.

| You may | You may not |
| --- | --- |
| Use it for personal and other noncommercial purposes | Sell it, or use it commercially |
| Read it, change it and build on it for those purposes | Remove the license or the `Required Notice` line |
| Share copies, changed or not, with the license and notice included | Pass it on under other terms |

This is a summary. The [LICENSE](LICENSE) file is what applies. Solstrellis comes as it is, without any warranty.

### Name and icon

The license covers the code. The Solstrellis name and icon stand for this project, so please publish a modified version under another name, icon and `applicationId`. For a build you keep to yourself, there's no need.

### Libraries in the app

Each keeps its own license. [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) has the full list with copyright notices and license texts.

| Library | By | License |
| --- | --- | --- |
| [adblock-rust](https://github.com/brave/adblock-rust) | Brave Software | MPL 2.0 |
| AndroidX, including Room, WebKit, Browser and Biometric | The Android Open Source Project | Apache 2.0 |
| [Material Components](https://github.com/material-components/material-components-android) | Google | Apache 2.0 |
| [Kotlin](https://github.com/JetBrains/kotlin) and [Kotlin Coroutines](https://github.com/Kotlin/kotlinx.coroutines) | JetBrains | Apache 2.0 |
| [OkHttp](https://github.com/square/okhttp) and [Okio](https://github.com/square/okio) | Square | Apache 2.0 |
| [Gson](https://github.com/google/gson) | Google | Apache 2.0 |
| Other Rust libraries, including jni, serde_json, flate2 and ICU4X | Their authors | MIT, Apache 2.0, Unicode 3.0 and similar |

adblock-rust is used unmodified. Its source is at the link above and on [crates.io](https://crates.io/crates/adblock).

### Block lists and helper scripts

These are **not part of Solstrellis**, neither in this repository nor in the APK. If you turn the shield on, your phone downloads them from their publishers, and their terms apply.

| Source | Publisher |
| --- | --- |
| [EasyList and EasyPrivacy](https://easylist.to) | The EasyList authors |
| [uBlock Origin lists](https://github.com/uBlockOrigin/uAssets) and [scripts](https://github.com/gorhill/uBlock) | The uBlock Origin project, under GPL 3.0 |
| [Ad server list](https://pgl.yoyo.org/adservers/) | Peter Lowe |
| [Mobile ads filter](https://github.com/AdguardTeam/AdguardFilters) | AdGuard |
| [adblock-resources](https://github.com/brave/adblock-resources) | Brave Software, under MPL 2.0 |

The parts to skip in YouTube videos come from [SponsorBlock](https://sponsor.ajay.app) and the viewers who mark them, under [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/). They're looked up only if you turn that on.

Solstrellis isn't affiliated with any of these projects, or with the websites you open in it. Product names belong to their owners.
