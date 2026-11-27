<p align="center"><img src="brand/aura-logo-horizontal-color-on-light.svg" alt="Aura" width="360"></p>

<p align="center"><b>A progressive overload coach.</b> Aura tells you exactly what to lift next, so you keep getting stronger.</p>

<p align="center">
  <img src="screenshots/today.png" width="200" alt="Today">
  <img src="screenshots/workout.png" width="200" alt="Workout">
  <img src="screenshots/rest.png" width="200" alt="Rest timer">
  <img src="screenshots/you.png" width="200" alt="You">
</p>

## What it is

Most workout apps are logbooks: they record what you did. Aura is a coach. After every session it decides your next weight for each lift:

- **Hit every rep** → the weight goes up next time.
- **Missed reps** → hold the weight.
- **Missed twice in a row** → drop 10% and build back up.

You earn **aura** by lifting: +10 for finishing a workout, +5 for each new PR, +3 when every set is clean. Ranks: Fresh, Rising (100), Menace (300), Beast (600), Legend (1,000). Aura never drops, so a missed day never costs you anything.

## Features

- **Onboarding**: four questions build your plan, then a spotlight tour that walks you through the real buttons (skippable, replayable in Settings).
- **Today**: one giant target, your PR for that lift, and what's up next. Tap any lift to swap it.
- **30 built-in exercises** plus your own. Every exercise keeps its own weights and PRs.
- **Fast logging**: weight and reps are prefilled, so most sets are one tap on Log set. The PR strip tells you how many reps beat your PR before you lift.
- **Workout checklist**: a progress strip in every workout (tap it for the full list), a checklist on each exercise summary, and a "Done today" card on Today, so you never lose track of what you've finished.
- **Type a weight**: tap the weight in a workout to type it exactly, with an are-you-sure step.
- **Exercise summary**: after the last set of each exercise, a short finalizing animation, then your sets, your PR and next time's weight, with Next exercise or Finish workout.
- **Best-set PRs**: PRs use estimated one-rep max (Epley), so more reps at the same weight counts too. A live banner fires the moment you beat one.
- **Copy workout**: one tap on the finish screen copies the session as text to send to a coach or friend.
- **Pop-out window**: on desktop Chrome and Edge, the workout floats above every other app (Document Picture-in-Picture). On phones it falls back to video Picture-in-Picture where allowed.
- **You**: your photo, a short stat line, a monthly "weight lifted" chart against last month, and a personal records board.
- **Glow-up**: then vs now per lift, rank and rank ladder, monthly Pulse grid.
- **Cloud-ready**: local-first saving with a sync layer ready to connect. See [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md).

## Run it

No build step and no dependencies. Open `index.html` in a browser.

To test on your phone, serve the folder (`npx serve .` or `python3 -m http.server`) and open the address on your phone using the same Wi-Fi.

## Put it online with GitHub Pages

1. Push this repo to GitHub.
2. Go to **Settings → Pages**, choose **Deploy from a branch**, pick `main` and `/ (root)`, and save.
3. Your app goes live at `https://<your-username>.github.io/<repo-name>/`. On a phone, use **Add to Home Screen**.

## Android app

GitHub builds the Android app automatically: every push to `main` produces a signed APK and a Play Store bundle under **Releases**. One-time setup (signing key + secrets): [docs/ANDROID.md](docs/ANDROID.md).

## Project structure

```
index.html            Landing page (aura's front door)
app/index.html        The whole app: markup, styles and code
coach/index.html      "Aura for coaches" early-access page (fake-door test)
privacy/index.html    Privacy policy (link this in Play Console)
sw.js                 Service worker: offline use + installable app
vercel.json           Headers for the service worker
android/              Android app (WebView with the app bundled inside)
.github/workflows/    android.yml builds the APK and AAB on every push
CHANGELOG.md          What changed in each version
site.webmanifest      Name, colours and icons for "Add to Home Screen"
docs/ARCHITECTURE.md  Data model and the cloud sync plan
docs/FILES.md         What every file does, in plain words
docs/ANDROID.md       Android setup: signing key, secrets, releases, Google Play
icons/                Favicon, home-screen icons, link-preview image
brand/                Logo files and the 1024 px app icon
screenshots/          Images used in this README
```

## Good to know

- **Data is saved on the device** (`localStorage`). Cloud sync is designed but not connected yet.
- **It's a web app**, not an App Store or Play Store app yet.
- **The rest timer can't alert you with the screen locked.** A native app would use notifications.
- **Pop-out needs a top-level page.** It works from your GitHub Pages link, not inside an embedded preview.

## Roadmap

- [ ] Connect cloud sync (accounts, backup, multiple devices)
- [ ] Edit and delete custom exercises
- [ ] kg / lb toggle
- [ ] Save a workout in progress
- [ ] Export and import data
- [ ] Native app with lock-screen rest notifications

## Brand

Silver `#EBE1DB`, Aura Red `#F7020A`, Onyx `#0D0D0D`. Red is only ever the diamond.

The Aura name and crown logo belong to the project owner and are not covered by any licence in this repository.

---

© 2026 Ian Mendoza. All rights reserved.
