# Making the Aura Android app

Aura's Android app is a Trusted Web Activity (TWA): a small Android wrapper that opens the live Aura website full screen, with no browser bar. Because it loads the website, **every Vercel deploy updates the app automatically**. You only rebuild the Android package when the app name, icon, package name or Android settings change.

You need: the site live on Vercel (HTTPS), a Google Play Console account, and about an hour.

## 1. Deploy the site

1. Push this repo to GitHub.
2. On vercel.com: **Add New → Project →** pick the repo **→ Deploy**. No build settings needed.
3. Open `https://YOUR-SITE.vercel.app/app/` on your phone and check it works. It should also open with Wi-Fi off after the first visit.

## 2. Generate the Android package with PWABuilder

1. Go to **pwabuilder.com**, paste `https://YOUR-SITE.vercel.app/app/` and click **Start**.
2. Fix anything it marks red. The manifest, icons, screenshots and service worker in this repo should already pass.
3. Click **Package for stores → Android → Google Play**.
4. Options:
   - **Package ID:** `app.aura.prtracker` (permanent, it can never change after you publish)
   - **App name:** Aura · **Launcher name:** Aura
   - **Version:** 0.9.0, **Version code:** 1 (add 1 every time you upload a new build)
   - **Signing key:** let PWABuilder create a new one
5. Download the zip. Inside you'll find:
   - an **.aab** file: this is what you upload to Google Play
   - an **.apk** file: install this directly on your own phone to test
   - **signing.keystore** and **signing-key-info.txt**: **back these up somewhere safe** (Google Drive + USB). Without them you can never update the app.
   - **assetlinks.json**

## 3. Prove you own the website (removes the browser bar)

1. In the repo, create the folder `.well-known` and put PWABuilder's `assetlinks.json` in it, so it's live at `https://YOUR-SITE.vercel.app/.well-known/assetlinks.json`.
2. After your first upload to Play (step 4), open **Play Console → your app → Test and release → Setup → App signing**, copy the **App signing key certificate SHA-256**, and add it as a second fingerprint in that file. `docs/assetlinks.template.json` shows the format with both keys.
3. Push. Vercel redeploys in about a minute.

If the app shows an address bar at the top, this file is missing or its fingerprint is wrong.

## 4. Upload to Google Play (closed test)

1. **Play Console → Create app**: name Aura, app, free.
2. **Store listing**: short description, full description, icon (`brand/app-icon-1024.png` resized to 512), screenshots, feature graphic.
3. **App content**: privacy policy URL `https://YOUR-SITE.vercel.app/privacy/`, data safety (Aura stores data on the device and sends nothing to you), content rating questionnaire, target audience 13+.
4. **Test and release → Testing → Closed testing → Create track**: upload the **.aab**, add your testers' Gmail addresses as an email list, save, send for review.
5. Copy the **opt-in link** from the Testers tab and paste it into `ANDROID_URL` in `index.html` (the landing page). Every "Download for Android" button then points there.

New personal Play accounts need **at least 12 testers opted in for 14 days in a row** before you can apply for production. Recruit 15 to 20 in case some drop out.

## Testing on your own phone right now

Copy the **.apk** to your Android phone and open it. You'll need to allow installing from unknown sources for your file manager. This is only for you; testers should use the Play link so they get updates.

## Updating

- **Changing the app (screens, features, fixes):** push to GitHub. Done. Users get it the next time they open Aura.
- **Changing the icon, name or Android settings:** regenerate in PWABuilder with the **same signing key** and a higher version code, then upload the new .aab.
