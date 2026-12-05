# Changelog

## 0.9.11 · Reps per lift (December 2026)

- Fix: the Reps setting now applies only to main lifts (squat, bench, overhead press, rows, RDL, hip thrust). Accessories keep their own range (curls 12, lateral raises 15, calf raises 15) and deadlifts stay at 5. Before, every lift used the same number, so lateral raises were 3 × 4.
- Settings: "Reps per set" is now "Main lift reps", with a note saying what it covers.

## 0.9.10 · Savage coach, grouped Settings (November 2026)

- Points: every finished workout earns at least +1. The day's first real workout still earns +10 (+3 clean); extra sessions and empty workouts earn +1 for showing up. Saves recounted (auraV 4).
- Coach tone setting: Savage (default) roasts you on Finish early ("Are you too fucking weak to continue?"), Skip rest and Quit. Kind keeps the polite wording.
- Quick log: change sets and reps per lift.
- Settings regrouped into Look & feel, Workout, Account & sync, Help, Data, with icons, toggles and a profile header card. Next weights fold out.
- Quiet motion: main buttons catch light every few seconds, red dots breathe, the streak flame flickers, goal bars fill in.

## 0.9.9 · Game layer (November 2026)

Based on how Duolingo, Hevy, Strava and Apple Fitness keep people coming back:

- Weekly streak (like Hevy): weeks in a row with at least one workout. Shown on Today, You, and the finish screen on your first workout of the week.
- Rank bar that fills on the finish screen with the aura you just earned.
- Trophies: 16 milestone badges (workouts, streak weeks, PRs, tonnes lifted) with progress bars for locked ones.
- Weekly league: this week vs your last 4 weeks (leagues with other lifters need accounts).
- Fair points: only the first workout of a day earns finish + clean points, and each lift's PR pays once per day. Saves are recounted (auraV 3).

## 0.9.8 · Aura on a small scale (November 2026)

- Aura points: +10 per workout, +5 per PR, +3 when every rep is hit (was 100 / 100 / 20). Ranks: Fresh 0, Rising 100, Menace 300, Beast 600, Legend 1,000.
- Existing saves are recounted on the new scale automatically (auraV 2).
- Tour: removed the white tap marker and the "Tap the highlighted spot" line.

## 0.9.7 · Cleaner summary and set card (November 2026)

- Exercise summary: no set pills at the top; order is now exercise title, What you did (big set tiles), Up next, and Your PR at the very bottom.
- Set card says "You're logging set N of 3" in red. "kg · tap to type" is now a small "kg" with a pencil; "reps · target 4" is now "reps" plus a tiny "goal 4".
- You: photo back at the very top, then your PRs; the day-by-day chart is back at the bottom with a one-line explanation.

## 0.9.6 · PR trophy wall, bigger set summary (November 2026)

- You: "Your PRs" is now the first thing on the page: the latest PR as a big card, every other lift as a tile with how much stronger you got. Weight lifted is now two simple bars (this month vs last) with a plain sentence. Nothing removed yet.
- Today: the target card is at the very top; the day title and coach line sit under it. Lift names in the coach line are tappable.
- Exercise summary shows each set as a big tile (weight × reps, all reps or how many short) plus total reps and kg. Workout complete lists every lift set by set.
- Log set is back to the chip that flies into its pill, now in sequence: chip lands, pill says "Set N recorded", then rest slides in.
- No scrollbars anywhere in the app, including during the startup screen.

## 0.9.5 · Today redesign, log moment, floating window (November 2026)

- Today: a coach line on top (doing great / PRs on the line / welcome back), the Start button moved inside the target card, and goal cards for the week (workouts done) and month (lifts moved up). The big bottom button is gone.
- Logging a set plays a short stamp: weight × reps slams in (crown + "New PR" when it is one), then flies into its set pill. The rest ring draws itself in; the next set rises in after rest.
- Pop-out button now works on Android: Aura shrinks into a real floating window with a live rest timer. Pressing Home mid-workout does the same automatically.
- Tour is tap-to-advance: you tap every highlighted spot yourself; a pulsing marker shows where.
- Startup lasts about 2 seconds with the wordmark under the crown. "Get ready" is faster (1.8 s).

## 0.9.4 · Real-app startup and a tour that shows you (November 2026)

- Android startup: the system splash now shows only the crown on black (no icon box). The app holds it until it has loaded, then picks up the same crown, pops the gem and fades into Today.
- Home screen icon is now an adaptive icon, so Android shapes it itself (no frame around the logo).
- Tour presses its own buttons: a finger glides to the button, presses it, and the practice workout runs by itself. You can still tap first.
- Today's reveal waits for the startup animation instead of playing underneath it.

## 0.9.3 · Opening reveal and Quick log (November 2026)

- Opening the app plays a staged reveal on Today: your PR punches in first (or the weight, if no PR yet), the weight counts up, then reps, then everything else cascades in. Replays after 20+ minutes in the background, not on tab switches.
- Quick log: "Trained already? Quick log" under Start workout. Set each lift's weight and mark Hit all, Missed or Skipped; it saves through the same engine as a full workout.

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
