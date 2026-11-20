<p align="center"><img src="brand/aura-logo-horizontal-color-on-light.svg" alt="Aura" width="360"></p>

<p align="center"><b>A progressive overload coach.</b> Aura tells you exactly what to lift next, so you keep getting stronger.</p>

<p align="center">
  <img src="screenshots/today.png" width="200" alt="Today screen">
  <img src="screenshots/pick-a-lift.png" width="200" alt="Pick a lift">
  <img src="screenshots/you.png" width="200" alt="You screen">
  <img src="screenshots/setup-done.png" width="200" alt="Plan locked in">
</p>

## What it is

Most workout apps are logbooks: they record what you did. Aura is a coach. After every session it decides your next weight for each lift:

- **Hit every rep** → the weight goes up next time.
- **Missed reps** → hold the weight.
- **Missed twice in a row** → drop 10% and build back up.

You earn **aura** by lifting: +100 for finishing a workout, +100 for each new PR, +20 when every set is clean. Aura never drops, so a missed day never costs you anything.

## Features

- **One-page setup**: split, training days and experience build your plan, starting weights included.
- **Today**: one giant target, the coach's reason, and what's up next. Tap any lift to swap it.
- **30 built-in exercises** plus your own custom ones. Every exercise keeps its own weights and PRs.
- **Workout mode**: ±1 kg steppers, set blocks, and a rest timer that starts on its own, beeps and vibrates.
- **Glow-up**: then vs now for every lift, a weight chart, your rank, and a monthly Pulse grid.
- **You**: lifetime stats, the rank ladder (Fresh → Rising → Menace → Beast → Legend) and settings.
- **Music links**: open your hype playlist or PR song in Spotify, YouTube Music or Apple Music.
- **Dark and light mode**: one tap on the moon/sun icon.
- **Motion**: tap bursts, rising embers, a breathing flame. All of it is turned off when the phone asks for reduced motion.

## Run it

No build step and no dependencies. It's one HTML file.

1. Download or clone this repo.
2. Open `index.html` in a browser.

To test on your phone, serve the folder (`npx serve .` or `python3 -m http.server`) and open the address on your phone using the same Wi-Fi.

## Put it online with GitHub Pages

1. Push this repo to GitHub.
2. Go to **Settings → Pages**.
3. Under **Build and deployment**, choose **Deploy from a branch**, pick `main` and `/ (root)`, and save.
4. After a minute your app is live at `https://<your-username>.github.io/<repo-name>/`.

On a phone, open that link and use **Add to Home Screen** to get the Aura icon.

## Project structure

```
index.html          The whole app: markup, styles and code
site.webmanifest    Name, colours and icons for "Add to Home Screen"
icons/              Favicon, home-screen icons and the link-preview image
brand/              Logo files (crown, wordmark, horizontal) and the 1024 px app icon
screenshots/        Images used in this README
```

## Good to know

- **Data is saved in the browser only** (`localStorage`, key `aura:v1`). It doesn't sync between devices, and clearing the browser's data erases it.
- **It's a web app**, not an App Store or Play Store app yet.
- **The rest timer can't alert you with the screen locked.** Browsers pause pages in the background. A native app would use notifications.
- **Music opens in your music app.** Aura doesn't play audio itself.

## Roadmap

- [ ] Edit and delete custom exercises
- [ ] kg / lb toggle
- [ ] Save a workout in progress
- [ ] Export and import data
- [ ] Native app (React Native / Expo or Flutter) with lock-screen rest notifications

## Brand

Brand colours: Silver `#EBE1DB`, Aura Red `#F7020A`, Onyx `#0D0D0D`. Red is only ever the diamond.

The Aura name and crown logo are the brand of the project owner and are not covered by any code licence in this repository.

---

© 2026 Ian Mendoza. All rights reserved.
