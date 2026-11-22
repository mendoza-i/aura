# Building the Aura Android app

GitHub builds the Android app for you. Every push to `main` that changes the app runs the **Build Android APK** workflow, which:

1. copies `app/index.html` into the Android project (`android/`),
2. builds a signed **APK** (to install on phones) and **AAB** (for Google Play),
3. publishes both as the latest **GitHub Release**.

The Android app is a full-screen WebView with the app bundled inside, the same approach as Treasury. It works fully offline, saves workouts on the phone, and adds a few native touches: the back button goes back a screen, the screen stays awake during workouts, the photo picker works, and Copy workout uses the phone's clipboard.

## One-time setup (about 15 minutes)

### 1. Make a signing key (on your computer, once)

Every version must be signed with the same key, or phones refuse the update. You already have `keytool` from Android Studio. In PowerShell:

```powershell
& "C:\Program Files\Android\Android Studio\jbr\bin\keytool.exe" -genkeypair -v -keystore aura-release.jks -alias aura -keyalg RSA -keysize 2048 -validity 10000
```

Pick a password and remember it. Answer the name questions (or press Enter). **Back up `aura-release.jks` and the password in two places.** If you lose them, you can never update the app on Play.

Never commit the `.jks` file. `.gitignore` already blocks it.

### 2. Add the key to GitHub as secrets

Turn the key into text and copy it:

```powershell
[Convert]::ToBase64String([IO.File]::ReadAllBytes("aura-release.jks")) | Set-Clipboard
```

On GitHub: **repo → Settings → Secrets and variables → Actions → New repository secret**, and add:

| Name | Value |
|---|---|
| `KEYSTORE_BASE64` | paste from the clipboard |
| `KEYSTORE_PASSWORD` | the password you chose |
| `KEY_ALIAS` | `aura` |
| `KEY_PASSWORD` | the same password |

Without these, the workflow still builds, but with a throwaway key, so testers would have to uninstall before every update.

### 3. Tell the app your website address (optional)

**Same page → Variables tab → New repository variable:** `SITE_URL` = your Vercel address, for example `https://aura-xyz.vercel.app` (no slash at the end). This makes the Privacy policy link inside the Android app open your live page.

## Getting the APK

- Push to `main`, or open **Actions → Build Android APK → Run workflow**.
- After about 3 to 5 minutes: **Releases** (right side of the repo page) → **Aura 0.9.N** → `Aura-release.apk`.
- The link that always points to the newest build:
  `https://github.com/YOUR-USERNAME/YOUR-REPO/releases/latest/download/Aura-release.apk`
  Paste it into `ANDROID_URL` in the landing page's `index.html` so "Download for Android" downloads the app directly. This only works for other people if the repo is **public**. Release files in a private repo need a GitHub login.

Installing an APK from outside Play: Android asks to allow installs from your browser or file manager the first time. That's normal for test apps.

## Updates

Each build gets a higher version (`0.9.<run number>`). Testers download the new APK and install it over the old one, and their workouts stay. If they joined through Google Play instead, Play updates them on its own.

## Google Play (closed test)

1. **Play Console → Create app**: Aura, app, free.
2. Fill in the store listing, privacy policy URL (`https://YOUR-SITE/privacy/`), data safety (data stays on the device; nothing is collected), and content rating.
3. **Testing → Closed testing → Create track** → upload `Aura-release.aab` from the latest release → add testers' emails → send for review.
4. On your first upload, accept **Play App Signing**. Your `aura-release.jks` becomes the upload key.

New personal Play accounts need **at least 12 testers opted in for 14 days in a row** before going public. Recruit 15 to 20.

## Building on your own computer (optional)

Open the `android` folder in Android Studio, copy `app/index.html` to `android/app/src/main/assets/index.html`, then **Build → Build APK(s)**.
