# Changelog

Every Solstrellis release and what it brought, newest first. The app was called Trellis up to 1.0.0-beta. Versions are numbered major.minor.patch. Those marked `-beta` came out while the app was still in beta.

## [1.1.0] - 2026-12-26

> **Installed Solstrellis before 25 December?** Export a backup in Settings, uninstall the app, then install this version and import the backup. Android won't update it directly, because the app is signed with a new key.

### Added
- **Skip parts of YouTube videos**: Jumps over sponsors, intros, subscribe reminders and the parts of music videos without music, as marked by viewers on SponsorBlock. It's off until you pick what to skip in the YouTube app's settings, and you can undo any skip.
- **App-like YouTube**: A switch in the YouTube app's settings. A video slides up over the page you were on, and a swipe down or back turns it into a small player that plays on while you browse. Swipe that down to close it, or turn the phone to fill the screen. The switch also removes the buttons and popups for YouTube's own app, stops taps from flashing or selecting text, and starts videos at the quality you set.
- **Shorts keep the bottom bar**: App-like YouTube shows it under Shorts as well. The video stops above it and loses less at the sides.
- **Save button on Shorts**: It sits above Share, so saving no longer takes a trip through the menu.
- **Bookmarks**: The star in the browser's menu keeps a page. You'll find them on their own page, which you can search, and among the suggestions while you type. Backups include them.
- **Shortcuts on the browser's start page**: Your most used sites sit below a search box, followed by your latest pages. Hold a shortcut to take it off. Incognito tabs open on a page of their own, without your history.
- **Choice of search engine**: Google, DuckDuckGo, Brave Search, Bing, Startpage or Ecosia. Choose one in the browser's menu.
- **Search suggestions while you type**: These send what you type to your search engine, so they stay off until you turn them on. Addresses are never sent, and neither is anything from an incognito tab.
- **Camera, microphone and location in the browser**: Sites used to be refused without a word. Now you're asked each time.
- **Links from other apps**: Choose Solstrellis as your browser and links open in a new tab. Back takes you to the app the link was in.

### Changed
- **No more Save button in an app's settings**: Flip a switch and it's saved. The name and address are saved once you leave their field.
- **YouTube uses less data in the background**: Once you leave the app or turn off the screen, videos load their smallest picture. Sound quality doesn't change, and your own picture quality returns with you.
- **Icons, Grid and List moved into Customize**: The tabs are gone from the shelf, so your categories have the row to themselves. Solstrellis now remembers the view you pick.
- **New address bar**: At rest it names the site, and a tap brings up the full address. Pages from your history and bookmarks are suggested while you type, one button clears it, and reload becomes stop during loading. Scroll down and the bar slides away, scroll up and it's back.
- **New tab list**: Every tab is a card with a picture of its page. Swipe a card to close it, undo if you didn't mean to, and switch to a separate side for incognito tabs.
- **New browser menus**: Icons throughout, and back, forward, bookmark, share and reload in a row at the top. Hold a link or picture to open it in an incognito tab, share it, or copy the picture's address.
- **History by day**: The browser's history is split up by day and can be searched.
- **Menu on pages opened from a link in an app**: Find in page, desktop site, share and copy link.
- **Backup files say Solstrellis inside**: Your older backups can still be imported.

### Fixed
- **App closing by itself when you left it**: A site with a lot of data in its page history could take the whole app down, sound included, as soon as you switched away or turned off the screen.
- The three dots next to an app work in the list you open by holding the ball, and each app shows how much was blocked in it.
- The shield left out the first things it blocked on a site, so its count was too low.
- Pasting a full address after the https:// already in the address box no longer adds the app with a broken address.
- **Background sound that stopped by itself**: YouTube started the next video in a list without sound, the phone could go to sleep before the next part had loaded, and a page that answered late was closed. The notification's play button now also works after a long pause.
- **The screen turns off by itself again**: It stayed on when a site asked for that, when a silent video played by itself, and on every page after a video. Now only a video you're watching or a file being saved keeps it on.
- **Less battery use**: Previews no longer play behind an open YouTube video, a closed small player goes to sleep, and the shelf doesn't measure the cache every time you return.
- **Clear messages when a page doesn't open**: You're told whether you're offline, the address is wrong, the site is down or it isn't safe, and can try again with one tap.
- Downloading a link you hold in an incognito tab no longer uses your normal logins.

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
