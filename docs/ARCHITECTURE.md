# Aura architecture

Aura is **local-first**: the phone is the source of truth while you train, so the app works in a gym with no signal. The cloud is a backup and a way to move between devices. Today only the local half is live. The cloud half is a placeholder with clear plug-in points.

```
 ┌──────────────── Phone ────────────────┐            ┌──────────── Cloud (planned) ────────────┐
 │                                        │            │                                          │
 │  UI (index.html)                        │            │  Auth: email magic link / Google         │
 │     │  every change                     │            │                                          │
 │     ▼                                   │   push     │  Postgres table  aura_state              │
 │  save()  ──► localStorage  "aura:v1"    │ ─────────► │   one row per user, JSON document         │
 │     │                                   │            │                                          │
 │     ▼                                   │   pull     │  Storage bucket  avatars/<user_id>.jpg   │
 │  Sync.queue()  (debounced 1.5 s)        │ ◄───────── │                                          │
 │                                        │            │  Row-level security: a user can only     │
 └────────────────────────────────────────┘            │  read and write their own row            │
                                                        └──────────────────────────────────────────┘
```

## Where the code lives

All in `index.html`, search for these names:

| Name | What it does |
|---|---|
| `KEY` | localStorage key (`aura:v1`) |
| `load()` | Reads saved state and upgrades old versions (adds missing fields) |
| `save()` | Bumps `rev` and `updatedAt`, writes to localStorage, then calls `Sync.queue()` |
| `CLOUD` | Cloud settings. `enabled: false` until a backend is connected |
| `Sync.signIn / push / pull` | **Placeholders.** Marked `TODO(cloud)` |
| `Sync.queue()` | Debounces pushes so a burst of taps becomes one upload |

## The saved state

One JSON document per user:

```js
{
  v: 1,                 // schema version
  rev: 42,              // +1 on every save
  updatedAt: 1795284356107,
  device: "dk3j9a1q",   // random id for this install
  setupV: 2,            // which onboarding version this user finished
  name, photo,          // photo is a 320×320 JPEG data URL for now
  theme: "dark" | "light" | "auto",
  reps: 4,              // reps per set for built-in lifts
  plan: { preset, days: [1,3,5], exp, scale },
  program: [ { n: "Push day", lifts: ["bench", ...] }, ... ],
  custom: { c123: { n, g, reps, step, rest, w0 } },   // user-made exercises
  lifts:  { bench: { w, best, first, fails, last } }, // next weight + PR per exercise
  history: [ { ts, day, dn, earned, prs: [ids], clean, lifts: [ { id, sets: [ {w, r} ] } ] } ],
  aura, nextDay, links: { hype, pr }
}
```

## Going live (Supabase example)

Any backend with auth and a JSON column works. Supabase is the shortest path.

1. Create a project. Copy the project URL and the **anon** key into `CLOUD.url` and `CLOUD.anonKey`, and set `CLOUD.enabled = true`.
2. Create the table:

```sql
create table aura_state (
  user_id    uuid primary key references auth.users on delete cascade,
  rev        bigint not null,
  device     text,
  updated_at timestamptz not null default now(),
  data       jsonb not null
);
alter table aura_state enable row level security;
create policy "own row" on aura_state
  for all using (auth.uid() = user_id) with check (auth.uid() = user_id);
```

3. Load the client from the CDN the app is allowed to use (`https://cdn.jsdelivr.net/npm/@supabase/supabase-js@2`).
4. Fill in the three placeholders:
   - `signIn`: `supabase.auth.signInWithOtp({ email })`, then keep the session.
   - `push(state)`: `upsert({ user_id, rev: state.rev, device: state.device, data: state })`. Resolve `true` on success.
   - `pull()`: `select` the user's row and return `data`.
5. On app start and when the app comes back to the foreground, call `Sync.pull()` and apply the conflict rule below.
6. Move the photo out of the JSON: upload it to a Storage bucket and keep only the URL in `photo`.

## Conflicts

Start simple and honest:

- **Higher `rev` wins.** If the cloud copy has a higher `rev` than the phone, the phone adopts it. Otherwise the phone pushes.
- **Never lose a workout.** Before replacing local state, merge `history` by `ts` (union of both lists), then recompute `aura` and each lift's `best` from the merged history. Workouts are append-only, so this merge is always safe.
- **Settings follow the newest `updatedAt`.**

## Things the web version can't do

- Alert you when rest ends with the screen locked (browsers pause background pages). A native build would use local notifications.
- Sync while offline. Changes wait in `localStorage` and go up the next time the app is open with a connection.

## Next steps

1. Connect auth and the table (above).
2. Add a "Signed in as …" row and a manual "Sync now" button in Settings → Account & sync.
3. Add export and import (JSON) as a backup that doesn't depend on any service.
4. Native app (Expo or Flutter) reusing the same state shape, so web and native users share one account.
