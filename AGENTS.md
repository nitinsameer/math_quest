# AGENTS.md

AI coding agents: read this before making changes to this repository.

## Project context

See [`intent.md`](./intent.md) for the full project overview, goals, and constraints.

**TL;DR:** Bright Minds (internal name MathWiz) is a live, production Android learning app for kids ages 3–10, with real users and local progress data. Changes must preserve compatibility and comply with Play Store policies.

---

## ⚠️ CRITICAL: google-services.json required to build

**This project will not build without a `google-services.json` file in `app/`.**

The Google Services Gradle plugin is applied unconditionally. The file is correctly `.gitignore`d (never commit it), but must be supplied before any build command will succeed.

- **Local development:** Obtain the file from the Firebase Console (Nishaan Tech project) and place it at `app/google-services.json`.
- **CI/CD:** Supply it via secrets or environment injection before running Gradle.

**Without this file, `./gradlew assembleDebug` will fail immediately.** This is the single most common reason a fresh clone doesn't build.

---

## Tech stack

- **Language:** Kotlin
- **UI:** Jetpack Compose (Material 3)
- **Database:** Room (current schema version: **5**)
  - Migration chain: `MIGRATION_1_2` through `MIGRATION_4_5` in `app/src/main/java/com/nishaantech/mathwiz/data/local/DatabaseMigrations.kt`
- **Dependency Injection:** Hilt
- **Build system:** Gradle with Kotlin DSL (`build.gradle.kts`)
- **Min SDK:** 26, **Target SDK:** 36

---

## Build and test commands

```bash
# Debug build (most common during development)
./gradlew assembleDebug

# Release build (requires signing config in keystore.properties)
./gradlew assembleRelease

# Run unit tests
./gradlew test

# Run instrumented tests (requires emulator or device)
./gradlew connectedAndroidTest

# Build an AAB for Play Store upload
./gradlew bundleRelease
```

**Remember:** All build commands require `app/google-services.json` to exist.

---

## Compatibility constraints (HARD RULES — do not break these)

These exist because the app is live on Google Play with real users. Breaking any of these can orphan user data, violate Play Store policy, or cause rejected updates.

### 1. Never change `applicationId`

Current value: `com.nishaantech.mathwiz` (in `app/build.gradle.kts`).

Changing this publishes a **new, separate app** on the Play Store and orphans every existing installation. If you need to reference or modify the package name, leave `applicationId` untouched.

### 2. Room schema changes require real Migrations

Current schema version: **5**.

- **Never** use `fallbackToDestructiveMigration()` — it silently deletes all user progress and badges on app update.
- Every schema change must ship a real `Migration` object (see `DatabaseMigrations.kt` for the existing `MIGRATION_1_2` through `MIGRATION_4_5` pattern).
- After defining a migration, increment the schema version in `@Database(version = X)` and add the new migration to `RoomDatabase.Builder.addMigrations(...)`.
- Test migrations thoroughly — users cannot recover deleted local data.

### 3. `versionCode` must strictly increase

Current live value: **20** (in `app/build.gradle.kts`).

The next release must be **21 or higher**. Play Console will reject any APK/AAB with a `versionCode` less than or equal to the currently published version. Never reuse or decrease version codes.

### 4. Firebase analytics/crash reporting flags must stay `false` in release builds

Current state (in `app/build.gradle.kts`):

```kotlin
buildTypes {
    release {
        buildConfigField("Boolean", "ENABLE_ANALYTICS", "false")
        buildConfigField("Boolean", "ENABLE_CRASH_REPORTING", "false")
        // ...
    }
}
```

**These flags must remain `false` in the release build type** unless a deliberate decision is made to enable them — and if that ever happens, the Play Console **Data Safety** form must be updated **in the same release** to declare the newly collected data.

Shipping a release with these set to `true` while the store listing still claims "no data collected, no data shared" is a **Play Store policy violation**, not just a documentation error.

### 5. Never commit secrets

The following files are correctly `.gitignore`d and must **never** be committed:

- `app/google-services.json` (Firebase config, contains API keys)
- `keystore.properties` (signing credentials)
- `*.jks` or `*.keystore` files (signing keys)

Signing is already wired via `keystore.properties` (see `app/build.gradle.kts` for the pattern). Preserve this setup; never hardcode passwords or paths.

---

## Project structure

```
app/
├── src/main/
│   ├── java/com/nishaantech/mathwiz/  # Kotlin source (despite "java" folder name)
│   │   ├── ui/                         # Compose UI screens and components
│   │   ├── data/                       # Room database, DAOs, entities, repos
│   │   ├── domain/                     # Business logic, use cases
│   │   ├── utils/                      # Utilities, helpers
│   │   └── MathWizApplication.kt       # App entry point, Hilt setup
│   ├── assets/json/                    # Question banks (math.json, english.json, etc.)
│   └── res/                            # Android resources (strings, drawables, etc.)
├── build.gradle.kts                    # App-level Gradle config
└── google-services.json                # ⚠️ REQUIRED, gitignored, supply locally
build.gradle.kts                        # Project-level Gradle config
settings.gradle.kts                     # Gradle settings
```

---

## Documentation debt — read with caution

The repository contains **~530 historical markdown files** split across:

- `docs/` (~73 files) — recent reports, compliance checklists, build status
- `docs/archive/` (~447 files) — moved from `documents/`, categorized historical docs

These files are **audit trails and planning artifacts** accumulated over ~20 release iterations. Many are outdated, superseded, or specific to a past build.

**Do not treat every markdown file as current truth.** When in doubt:

1. Check the **code itself** (source of truth for behavior).
2. Check `intent.md` and this file (source of truth for constraints and goals).
3. Check `docs/` for recent operational docs (but verify dates/relevance).
4. Treat `docs/archive/` as historical reference only — useful for understanding past decisions, not current state.

---

## Key files to know

- **`intent.md`** — project overview, goals, non-goals, compatibility rules (read this first)
- **`app/build.gradle.kts`** — `applicationId`, `versionCode`, `versionName`, build config flags
- **`app/src/main/java/com/nishaantech/mathwiz/data/local/AppDatabase.kt`** — Room database definition, current schema version
- **`app/src/main/java/com/nishaantech/mathwiz/data/local/DatabaseMigrations.kt`** — all Room migrations (reference this pattern for new migrations)
- **`app/google-services.json`** — ⚠️ required to build, gitignored, never commit
- **`keystore.properties`** — signing config, gitignored, never commit
- **`docs/PLAY_STORE_RELEASE.md`** — Play Store release checklist and signing setup
- **`docs/GOOGLE_PLAY_COMPLIANCE.md`** — Play Store policy compliance notes (if present)

---

## Common tasks

### Add a new Room entity or modify schema

1. Update the entity class(es) in `app/src/main/java/com/nishaantech/mathwiz/data/local/`.
2. Increment `@Database(version = X)` in `AppDatabase.kt` (current: 5 → 6).
3. Create a new `Migration` in `DatabaseMigrations.kt` (follow existing pattern).
4. Add the migration to `Room.databaseBuilder(...).addMigrations(MIGRATION_5_6)`.
5. Test the migration on a device with existing data before releasing.

### Change versionCode or versionName

Edit `app/build.gradle.kts`:

```kotlin
versionCode = 21        // must be > 20
versionName = "1.1.0"   // human-readable version
```

### Add or modify questions

Question banks are JSON files in `app/src/main/assets/json/`:

- `math.json`, `english.json`, `hindi.json`, `gk.json`, `evs.json`, `computer.json`, `reasoning.json`

Each file follows a subject-specific schema. Existing files are the source of truth for structure.

### Run the app locally

1. Place `app/google-services.json` (obtain from Firebase Console).
2. `./gradlew assembleDebug`
3. Install on emulator or device: `adb install app/build/outputs/apk/debug/app-debug.apk`

---

## Need help?

- **Build failing?** Check that `app/google-services.json` exists.
- **Migration questions?** See `DatabaseMigrations.kt` for existing patterns.
- **Compatibility questions?** Re-read the **Compatibility constraints** section above and `intent.md`.
- **Play Store compliance questions?** Check `docs/GOOGLE_PLAY_COMPLIANCE.md` or `docs/PLAY_STORE_RELEASE.md`.

---

**Last updated:** 2026-11-28 (after phase1 promotion and repo cleanup)
