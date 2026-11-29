# Intent

## What this is

Bright Minds (published on Google Play as "Bright Minds: Learn Class 1-3") is a

native Android learning app for children roughly ages 3–10, built by Nishaan Tech.

Internally the codebase and package name still reference "MathWiz" / "math_quest" —

these are historical/internal names; the public product name is **Bright Minds**.

- Package: `com.nishaantech.mathwiz`

- Developer: Nishaan Tech

- Platform: Android only (Kotlin, Jetpack Compose), minSdk 26, targetSdk 36

- Current released version: versionCode 20, versionName "1.0.9"

- Status: live on Google Play, content rating 3+

## Who it's for

Parents of children in early primary school (roughly classes 1–3) looking for a

safe, offline, ad-free way for their kids to practice core school subjects through

short quizzes and games.

## What it does

Structured, chapter-based practice across **seven** subjects:

- Mathematics

- English Grammar

- Hindi Grammar

- General Knowledge

- Environmental Studies (EVS)

- Computer Basics

- Logical Reasoning (Patterns & Sequences, Analogies, Classification,

  Coding-Decoding, Direction Sense, and more)

Core mechanics:

- **On-device, rule-based "AI"** — a deterministic question generator and a

  progressive 3-hint system, plus an "AI Practice Mode" per subject offering

  unlimited generated questions across 3 difficulty levels. This is explicitly

  *not* cloud ML or LLM-based — zero network calls, zero per-request cost. This

  is a permanent design choice, not a placeholder for future cloud AI.

- **Adaptive difficulty** and **weak-area detection** based on local performance

  history (Room database), used to steer what the child practices next.

- **Badges and rewards** for completing chapters, to sustain engagement.

- **Fully offline for all core gameplay.** The INTERNET permission exists only

  for Compose's Google Fonts provider — no gameplay feature requires connectivity.

## Data collection — current real state

Firebase Analytics and Crashlytics SDKs are included in the build, but are

**hardcoded disabled in the release build** `BuildConfig.ENABLE_ANALYTICS = false`,

`BuildConfig.ENABLE_CRASH_REPORTING = false`), only enabled in debug builds for

internal testing. This matches the live Play Console "Data Safety" declaration of

"no data collected, no data shared" — and that match is load-bearing:

> **If these flags are ever flipped to `true` in a release build, the Play

> Console Data Safety form must be updated in the exact same release.**

> Shipping active analytics/crash reporting while the store listing still claims

> "no data collected" is a Play Store policy violation, not just a doc mismatch.

## What it explicitly does not do (non-goals)

- No ads, ever.

- No cloud or LLM-based AI features. Any future "smarter" AI is a deliberate,

  separately-scoped decision, not an incremental change to the current on-device

  module.

- No external links or off-app navigation from within the kids' experience.

- No active analytics/telemetry in the shipped app today (see above).

## Compatibility constraints — do not break these on any future build

These exist because the app has real users with local, unrecoverable progress

data, and a live Play Store listing with specific compliance claims:

1. *`applicationId` `com.nishaantech.mathwiz`) must never change** — changing

   it publishes a new, separate app and orphans every existing install.

2. **Room database schema changes must always ship a real `Migration`.** Currently

   at version 5 with a clean `MIGRATION_1_2` → `MIGRATION_4_5` chain in

   `DatabaseMigrations.kt`. Never use `fallbackToDestructiveMigration()` — it

   silently deletes every user's saved progress and badges on update.

3. *`versionCode` must strictly increase on every release.** Current live value

   is 20 — the next release must be 21 or higher, tracked deliberately.

4. **A `google-services.json` file is required to build at all** — the Google

   Services Gradle plugin is applied unconditionally. The file is correctly

   `.gitignore`d (never commit it), but must be supplied locally or via CI

   secrets before `./gradlew assembleDebug` or any build will even run. This is

   the single most likely reason a fresh clone or a new CI pipeline would fail

   before producing anything.

5. **Firebase's `ENABLE_ANALYTICS` / `ENABLE_CRASH_REPORTING` flags must stay

   `false` in the release build type** unless a deliberate decision is made to

   turn them on — and if that ever happens, the Play Console Data Safety form

   must be updated in the same release (see above).

6. **Signing is already correctly wired** `signingConfigs` reads from a

   gitignored `keystore.properties`) — preserve this pattern, never commit

   keystore files or passwords.

## Known documentation debt

The repo carries roughly 530 historical markdown files split across `docs/`

(~73 files) and `documents/` (~458 files) — audit reports, fix summaries, and

planning docs accumulated over ~20 release iterations. This is a real cleanup

project in its own right, separate from this document, and should be tackled

as dedicated follow-up work rather than blocking on it here.

## Relationship to the rest of the Nishaan Tech portfolio

This app is one of several Nishaan Tech kids' apps (PhonIQ, Grammora/OwlZee,

RewardQuest, ToyJoy Box). The COPPA-style consent-gating pattern used here is

explicitly shared with "RewardQuest/PiggyBank" per in-code comments — meaning

compliance patterns (and likely compliance *mistakes*, if any) are shared across

the portfolio, not isolated to this app.
