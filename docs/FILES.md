# What every file does

A map of this repo in plain words. **Edit** = files you'll change. **Leave** = set-and-forget files you rarely touch.

The repo is three things in one folder:

1. **The website**: landing page, coach page, privacy policy (`index.html`, `coach/`, `privacy/`)
2. **The app**: one file, `app/index.html`. The website, the iPhone web app and the Android app all run this same file.
3. **The Android wrapper and its robot builder**: `android/` and `.github/workflows/`

```
aura/
├── index.html              Landing page                 (website: /)
├── app/index.html          THE APP                      (website: /app/)
├── coach/index.html        Coach early-access page      (website: /coach/)
├── privacy/index.html      Privacy policy               (website: /privacy/)
├── site.webmanifest        App name + icons for "Add to Home Screen"
├── sw.js                   Offline support
├── vercel.json             Hosting settings for Vercel
├── icons/                  Favicon, home-screen icons, link preview image
├── brand/                  Logo files
├── screenshots/            Pictures used in the README and manifest
├── docs/                   Guides (this file, Android, architecture)
├── android/                The Android app project
├── .github/workflows/      GitHub's automatic APK builder
├── README.md               Front page of the repo on GitHub
├── CHANGELOG.md            What changed in each version
├── .gitignore              Files Git must never upload
└── .nojekyll               Tells GitHub Pages to serve every folder
```

---

## The website

### `index.html` (Edit)
The **landing page**, the first thing people see at your web address. Sections: nav bar, hero with three phone mock-ups, "how Aura decides" chart, the PR explainer, features, Get Aura (Android + iPhone), the "Want Aura for coaches?" Yes/No vote, final call to action, footer.

Settings at the top of its `<script>`:
- `APP_URL`, `COACH_URL`, `PRIVACY_URL`: where the buttons go (relative links, leave as they are).
- `ANDROID_URL`: **paste your APK or Google Play test link here.** Empty means the Download buttons scroll to the Android card.

The `<!-- ANALYTICS -->` comment near the top is where your GoatCounter line goes, to count visits, Download clicks and coach votes.

### `coach/index.html` (Edit)
The **"Aura for Coaches" early-access page** (the fake-door test). An example coach view, three benefits, and a sign-up form (name, gym, clients, how they track, price they'd pay, contact). `FORM_ENDPOINT` near the bottom is where your Formspree link goes; until it's set, the form shows a "not connected" message and sends nothing.

### `privacy/index.html` (Edit when things change)
The **privacy policy**. Google Play requires its link. Update it if Aura ever starts collecting new data (accounts, cloud sync).

---

## The app

### `app/index.html` (Edit, this is Aura)
The **whole app in one file**, about 150 KB: the screens, the styles and all the logic. Inside, in order:
- **Styles**: colours, fonts, every component and animation.
- **Exercise library**: the 30 built-in lifts with their reps, weight jumps and rest times (`LIB`), and the splits (`PRESETS`).
- **Saving**: `load()` and `save()` keep everything in the phone's storage (`localStorage`, key `aura:v1`). The `CLOUD` / `Sync` section is the placeholder for future cloud sync.
- **Coaching engine**: decides next session's weight (add / hold / drop 10%), detects PRs by best set (estimated one-rep max), and adds up aura points.
- **Screens**: setup questions, Today, the workout (log set, rest clock, exercise summary), workout complete, Glow-up, You, Settings, pick a lift, add an exercise.
- **Extras**: the spotlight tour, sheets (type a weight, skip rest, finish early), the pop-out window, theme switch, tap animations.
- **Android hooks**: `window.auraBack` (back button) and `AuraNative` calls (keep screen awake, copy). They do nothing in a normal browser.

At the very bottom is the small script that turns on offline support (`sw.js`) when the app runs on a real website.

### `site.webmanifest` (Leave)
Tells phones the app's name, colours, icons and screenshots when someone taps **Add to Home Screen**, and opens `/app/` full screen.

### `sw.js` (Leave)
The **service worker**: lets the website app open with no internet. Pages always try the network first, so people get your latest version when online. Change `VERSION` only if you need to wipe everyone's old cached files.

### `vercel.json` (Leave)
Tells Vercel never to cache `sw.js`, so updates aren't stuck.

---

## Pictures

### `icons/` (Leave)
| File | Used for |
|---|---|
| `favicon.svg`, `favicon.ico` | Browser tab icon |
| `apple-touch-icon.png` | iPhone home-screen icon |
| `icon-192.png`, `icon-512.png` | Android home-screen icons (web app) |
| `icon-maskable-512.png` | Same icon with safe padding for round/squircle masks |
| `og-image-1200x630.png` | The preview image when the link is shared on Facebook or Messenger |

### `brand/` (Leave)
Your logo kit: crown alone (`aura-crown-*`), wordmark alone (`aura-wordmark-*`), crown + wordmark (`aura-logo-horizontal-*`), in black, white and colour versions for light and dark backgrounds. `app-icon-1024.png` is the master app icon (Play Store listing, and the source of the Android launcher icons).

### `screenshots/` (Edit when the app changes a lot)
`today.png`, `workout.png`, `rest.png`, `you.png`: shown in the README and listed in the manifest. Replace them with new screenshots when screens change.

---

## The Android app

### `android/` (Leave, mostly)
A tiny native Android project: a full-screen black window that runs `app/index.html` inside it.

| File | What it does |
|---|---|
| `settings.gradle` | Names the project and says where Android libraries are downloaded from |
| `build.gradle` | Picks the Android build-tool version |
| `gradle.properties` | Build memory and AndroidX settings |
| `app/build.gradle` | **The app's ID card**: package name `app.aura.prtracker` (never change it after publishing), minimum Android 7, target Android 15, version numbers (filled in by the workflow), and signing with your key |
| `app/src/main/AndroidManifest.xml` | Permissions (internet, vibration), app name, icon, portrait only |
| `app/src/main/java/app/aura/prtracker/MainActivity.java` | **The Android code**: opens the WebView, turns on saving, opens web links in the browser, adds the photo picker, back button, keep-awake and clipboard |
| `app/src/main/res/values/themes.xml` | Black status/navigation bars; on Android 7–11 the startup screen (black + crown) |
| `app/src/main/res/values-v31/themes.xml` | Android 12+ startup screen: only the crown on black, no icon box |
| `app/src/main/res/values-v35/themes.xml` | Same as v31, plus a line that stops Android 15 from drawing the app under the status bar |
| `app/src/main/res/drawable/splash_crown.xml` | The crown as a vector, used by the startup screen |
| `app/src/main/res/drawable/launch_bg.xml` | Black + crown, the startup screen for Android 7–11 |
| `app/src/main/res/drawable/ic_launcher_fg.xml` | The crown for the home screen icon |
| `app/src/main/res/mipmap-anydpi-v26/ic_launcher*.xml` | Adaptive home screen icon (Android shapes it itself) |
| `app/src/main/res/values/strings.xml` | The app name shown under the icon: "Aura" |
| `app/src/main/res/mipmap-*/ic_launcher*.png` | Old-style launcher icon PNGs, only used on Android 7 |
| `app/src/main/assets/README.txt` | Placeholder. The workflow copies `app/index.html` into this folder at build time, so you never copy it by hand. |

### `.github/workflows/android.yml` (Leave)
GitHub's **robot builder**. On every push to `main` that touches `app/` or `android/` (or when you press **Run workflow**), it:
1. sets up Java, the Android SDK (platform 35, build tools 35.0.0) and Gradle,
2. copies `app/index.html` into the Android project, and swaps in your real privacy link if the `SITE_URL` variable is set,
3. unpacks your signing key from the secrets (or warns and uses a throwaway key),
4. builds `Aura-release.apk` (install on phones) and `Aura-release.aab` (upload to Google Play),
5. attaches both to the run, and publishes them as the newest **Release** named `Aura 0.9.<run number>`.

---

## Docs and housekeeping

| File | What it is |
|---|---|
| `README.md` | The repo's front page on GitHub: what Aura is, features, how to run and deploy |
| `CHANGELOG.md` | What changed in each version. Add a few lines whenever you ship something |
| `docs/ANDROID.md` | Signing key, GitHub secrets, getting the APK, Google Play steps |
| `docs/ARCHITECTURE.md` | How data is saved now and the plan for cloud sync (Supabase table, conflict rules) |
| `docs/FILES.md` | This file |
| `.gitignore` | Keeps build output and **your signing key** (`*.jks`) out of GitHub |
| `.nojekyll` | Empty on purpose. Only matters if you host on GitHub Pages instead of Vercel |

---

## Which file do I change for...

| I want to... | Change |
|---|---|
| Change anything in the app | `app/index.html` |
| Change the landing page text or Download link | `index.html` |
| Collect coach sign-ups | `coach/index.html` → `FORM_ENDPOINT` |
| Count visitors and votes | the `<!-- ANALYTICS -->` line in `index.html` and `coach/index.html` |
| Change the app name or icon on Android | `android/app/src/main/res/` (then the version updates automatically) |
| Ship a new Android build | Just push. The workflow does the rest |
