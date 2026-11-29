# Spec

Current, factual state of the codebase. This file describes what *is*, not what's

planned — see plan.md for that.

## Architecture

MVVM with Hilt dependency injection, Jetpack Compose UI, Room for persistence,

encrypted DataStore for sensitive player preferences. Single-module Android app

(no multi-module split).

## Package layout `app/src/main/java/com/nishaantech/mathwiz/`)

| Package | Files | Responsibility |

|---|---|---|

| `ai/` | 2 | On-device question generator, hint generator (rule-based, no ML/cloud) |

| `data/` | 21 | Room DB, repositories, badge/reward/adaptive-difficulty/daily-challenge managers |

| `di/` | 2 | Hilt modules `AppModule.kt`) |

| `navigation/` | 3 | Compose navigation graph, bottom nav |

| `ui/` | 47 | Screens and ViewModels (home, quiz, badges, profile, onboarding, consent, daily challenge, theme) |

| `util/` | 14 | Firebase wrappers, crash reporting, input validation, encrypted storage helpers |

91 Kotlin source files total.

## Content model

Seven subjects, each backed by a JSON file in `app/src/main/assets/json/`:

`math.json`, `english.json`, `hindi.json`, `gk.json`, `evs.json`, `computer.json`,

`reasoning.json`. Structure: subject → chapters → sets (Beginner/Pro tiers) →

10-question sets. "AI Practice Mode" per subject generates unlimited questions

algorithmically instead of reading from these files.

## Persistence

Room database, currently **schema version 5**, with a clean migration chain

`MIGRATION_1_2` through `MIGRATION_4_5` in `DatabaseMigrations.kt`) — no

destructive fallback used anywhere. Sensitive player state additionally uses an

encrypted DataStore `EncryptedDataStoreManager`).

## Key systems

- **Adaptive Difficulty** `AdaptiveDifficultyManager`) and **weak-area

  detection**, driven by local quiz performance history.

- **Badges/Rewards** `BadgeUnlockManager`, `RewardCalculator`, `BadgeDefinitions`).

- **Daily Challenge** `DailyChallengeManager` + dedicated UI/ViewModel).

- **Parental Consent flow** `ParentalConsentScreen`) — COPPA-style gate shown

  during onboarding, shared pattern with sibling apps (RewardQuest/PiggyBank per

  in-code comments).

- **Firebase Analytics/Crashlytics** — SDKs present, wrapped in

  `FirebaseAnalyticsManagerFirebaseCrashlyticsManager`, but inert in release

  builds (see intent.md's Data Collection section). Only active in debug builds.

## Build configuration

- Gradle Kotlin DSL, `minSdk 26`, `targetSdk 36`.

- `signingConfigs` correctly reads from a gitignored `keystore.properties`.

- **Requires a `google-services.json` file to build at all** (Google Services

  plugin applied unconditionally; file is gitignored, must be supplied locally

  or via CI secret).

- `isMinifyEnabled = true` with `app/proguard-rules.pro` for release builds.

- `versionCode = 20`, `versionName = "1.0.9"` as of the current release.

## Testing

- 27 unit test files `app/src/test`) covering AI generators, repositories,

  managers, ViewModels, and Firebase wrapper classes.

- 12 instrumented UI tests `app/src/androidTest`) covering onboarding,

  navigation, badge unlock animation, accessibility, quiz flow, consent flow,

  and profile screens.

- Kover is wired for coverage reporting; **no coverage threshold is enforced**.

- **No CI pipeline exists** — these tests only run when someone runs them

  locally; nothing runs them automatically on push or PR.

## What's explicitly missing

- No GitHub Actions / CI of any kind.

- No static analysis (detekt/ktlint/Android Lint baseline).

- No `keystore.properties.example` or `google-services.json.example` template

  for new-dev/new-agent onboarding.

## Branch state (as of this writing)

- `develop` and `master` were fast-forwarded to match `feature/phase1_makeit_prod_ready`

  (the actual production lineage, previously unmerged — see plan.md for how this

  happened and backup tags).

- `feature/phase1_makeit_prod_ready` is now redundant (identical content) —

  candidate for deletion once the team is confident nothing depends on it directly.

- `feature/3d_UI_transformation` (local-only, not yet pushed) still forked from

  the **old, stale** pre-promotion `develop` and is missing ~15 releases of work

  including Logical Reasoning, the Room v2→v5 migrations, and the Firebase

  scaffolding. **Must not be merged as-is** — needs reconciliation (see plan.md).

## Documentation debt

~530 markdown files across `docs/` (~74 files) and `documents/` (~458 files) —

historical audit reports, fix summaries, and phase/week-based planning docs

accumulated over ~20 release iterations. Some are already stale relative to

current code (e.g. `docs/GOOGLE_PLAY_COMPLIANCE.md` still states `targetSdk 35`,

code is now on 36). Not yet cleaned up — see plan.md for sequencing.
