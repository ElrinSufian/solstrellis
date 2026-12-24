# Changelog

Every Solstrellis release and what it brought, newest first. The app was called Trellis up to 1.0.0-beta. Versions are numbered major.minor.patch. Those marked `-beta` came out while the app was still in beta.

## [1.0.2] - 2026-12-24

> **Coming from 1.0.1-beta or older?** This version has a new app ID, so Android installs it next to the old Solstrellis instead of over it. Back up your apps in the old one's Settings, install this version, restore the backup in it, then uninstall the old one. You'll need to sign in to your sites again, and set up app locks, categories, dark mode, custom CSS and extra domains again. This happens only once.

### Changed
- **Out of beta**: Solstrellis no longer calls itself a beta. Settings and About show the version number instead.
- **New app ID**: Sites that refused Solstrellis by its old ID can open again.

### Fixed
- **Ads in YouTube videos**: Ads came back after Android closed Solstrellis in the background and you opened it again, and stayed until you reloaded the page. The same could happen right after turning ad blocking on, or when an app opened before the block lists were ready.
- If the ad blocker's scripts fail to download, Solstrellis tries again after 15 minutes instead of 6 hours.
- **Update notices show up sooner**: Solstrellis looks for a new version each time you open it or come back to it. Before, it looked only once every 12 hours, and a look without internet used up that turn. Closing the notice keeps that version quiet for 12 hours.
- The notes in an update notice no longer start with a stray ">".

## [1.0.1-beta] - 2026-12-24

### Changed
- **New name**: Trellis is now Solstrellis. It's the same app, so it updates over Trellis and keeps your apps, sign-ins and settings. Backups made in Trellis still restore.
- **New logo**: A sharp ST with an amber blade, on the app icon, the About screen and notifications.
- **Closing an app really closes it**: Swipe an app away in Recents and it opens on its first page next time, like any other Android app. If you only leave it, your page is still there when you come back.

## [1.0.0-beta] - 2026-12-24

The first release. Trellis turns websites into Android apps, each with its own window, settings and, if you like, its own login. It needs Android 8.0 or newer.

### Web apps
- **Add any site**: Type an address or share a link to Trellis. The name, icon and colors come from the site, and you can change the name and icon.
- **Own window**: Each app has its own place in Recents and reopens where you left it.
- **Settings for each app**: Control JavaScript, cookies, location, camera, microphone, protected video, images, zoom, fullscreen and the desktop site, for one app or for all.
- **Separate login**: Use a second account on the same site.
- **Extra domains**: Keep sign-in pages and other companion sites inside the app.
- **Dark mode and custom CSS**: Darken a site that has no dark theme, or restyle it yourself.
- **Floating ball**: Page tools and an app switcher at the edge of the screen.
- **Site notifications**: Notifications from a running web app arrive as Android ones.
- **Shared worker support**: Runs web apps that need shared workers, such as some Matrix clients.

### Privacy and safety
- **App lock**: Protect Trellis or single apps with a fingerprint, face or screen lock, with a choice of when they lock again.
- **Shield**: Blocks ads, trackers and pop-ups with well-known public lists. It stays off until you turn it on, and can be turned off for one site.
- **Hide an element**: Tap a part of a page to remove it, or write your own filters.
- **No tracking**: No account, analytics or ads in Trellis itself.

### Browser and scripts
- **Browser**: Tabs that survive a restart, incognito tabs, history, find in page, and a way to turn a page into an app.
- **Userscripts**: Install or write scripts with Tampermonkey and Greasemonkey style functions, using a built-in editor and console.
- **Script updates**: Checked when you open the script list, at most once a day. An update that wants more access asks you first.

### Media and files
- **Background playback**: Sound and video continue after you leave, with cover, seek bar and track buttons in the notification.
- **Downloads**: One searchable list with filters, progress and another try for failed files. Files made by a page are saved too.

### Sites that push back
- **Repeating Cloudflare checks**: If a check keeps returning in desktop mode, Trellis offers the mobile version in a wide layout.
- **Sites that refuse to run in apps**: Open them in Chrome, Brave or Microsoft Edge, once or always.

### Shelf, look and phone
- **Shelf**: Icons, grid or list, with search, categories, sorting and your own order.
- **Home screen**: Shortcuts for single apps and two folder widgets.
- **Themes**: Accent and background colors, gradient palettes, glows and a glass look.
- **Refresh rate**: Pick a rate or let it adapt, on phones that let apps choose.
- **Gestures**: Pull down to reload, and swipe with two or three fingers to reload, move through pages or switch apps.
- **Screen time and battery**: See the time spent in each app and an estimate of the battery it used.

### Upkeep
- **Backups**: Save your apps, scripts, filters, history and settings to a file and restore them. Sign-ins aren't included.
- **Automatic cleanup**: Temporary files are cleared once they pass 300 MB, and you stay signed in.
- **Updates in the app**: Trellis tells you about a new version, shows what changed and downloads it for you.

### Known limits
- Some sites with a strict Cloudflare check may still refuse to load inside Trellis. Open those in another browser.
- Separate logins and forced dark mode need a recent Android System WebView.
- Some phones, Xiaomi models among them, choose the refresh rate themselves.
