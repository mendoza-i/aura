# Changelog

## 0.9.2 · Calmer and slower (November 2026)

- Removed the red glow blobs behind screens and the halo around the rest ring.
- Effects default to Light: no floating embers, tap sparks, screen slash or moving stripes. Full is still in Settings > Effects. Idle work on Today is now ~3 ms per 3 s in a 4x-slowed test (was ~620 ms).
- New welcome intro that reveals itself over ~5 s; Get started fades out before setup.
- Setup asks "Are you a man or a woman?" (or Skip). It lowers upper-body starting weights for women and suggests the Lower body & glutes focus, which can be changed.
- Start workout shows a "Get ready" screen with the day's lifts before the first set (tap to skip).
- Slower screen entrances and a slower Build my plan (~7 s).

## 0.9.1 · Tester feedback round 1 (November 2026)

- New welcome screen on first open: what Aura is and does, before any questions.
- Build my plan now shows each real decision as it is made (split, lifts, starting weights, week), about 5 seconds.
- Tour uses a practice workout that is never saved, then returns to Today. Skipping it mid-way also cleans up.
- Much smoother on older phones: removed animations that repainted every frame (glow, gem, tab pulse, blurred flames, ring shadow). Idle main-thread work dropped from ~650 ms to ~15 ms per 3 s in a 4x-slowed test.
- New optional setup question, "What do you want to grow most?" (Balanced, Upper body, Lower body & glutes).
- Four new glute lifts: hip thrust, Bulgarian split squat, cable kickback, hip abduction.
- "Just starting" now begins lighter (bench 25 kg instead of 40 kg). Barbell lifts never start below the empty bar.
- Exercise picker redesigned: search, muscle-group chips, cards with a muscle figure, equipment and your PR.

## 0.9.x · Android build (November 2026)

- Android app in `android/`: full-screen WebView with Aura bundled inside, works offline.
- GitHub Actions workflow builds a signed APK and AAB on every push to main and publishes them as the latest release.
- Native touches: back button goes back a screen and asks before ending a workout, screen stays awake during workouts, photo picker, Copy workout uses the phone clipboard.

## 0.9.0 · Test launch (November 2026)

The first version for real testers. Aura went from a set of static screens to a working progressive overload app with its own brand, a landing page and an Android-ready build.

### Brand
- New identity: the Aura crown with a red diamond, Silver / Aura Red / Onyx palette, Anton + Geist type.
- Dark mode by default, light mode with a one-tap sun/moon switch and a circular reveal.

### Onboarding
- One-page setup: name, split, days per week and experience build your plan and starting weights.
- Spotlight tour on the real buttons, skippable and replayable from Settings.

### Workout
- Today screen with one target, your PR for that lift and a swappable lineup (30 built-in lifts plus your own).
- Focus card with weight and reps prefilled; tap the weight to type it exactly (with confirmation).
- "Log set 1, 2, 3" button with a fly-to-pill animation and "Set recorded" confirmation.
- Smooth clock-style rest timer that starts on its own; skipping asks first.
- Exercise title entrance on every new exercise; progress strip and checklist of today's exercises.
- After each exercise: finalizing animation, summary of sets, PR result and next time's weight, then Next exercise or Finish workout.
- PRs use best set by estimated one-rep max (Epley), so more reps at the same weight count.

### Progress
- Glow-up: then vs now per lift, rank and rank ladder, Pulse grid.
- You: photo, short stats, monthly "lifted" chart against last month, personal records board.
- "Done today" card on Today.

### Platform
- Settings page: profile, appearance, reps per set (default 4), next weights, account and sync placeholder, data, help.
- Local-first saving with a cloud-sync layer ready to connect (docs/ARCHITECTURE.md).
- Service worker for offline use and installability; manifest ready for PWABuilder (docs/ANDROID.md).
- Copy workout as text to share with a coach.

### Website
- Landing page (Android download first, web app for iPhone), coach early-access page with yes/no vote, privacy policy.
