## Play Store essentials (engineering)

### 1) Versioning
This project supports CI-friendly version overrides:

- Local:
  - `./gradlew assembleRelease -PversionCode=2 -PversionName=1.0.1`
- CI (env vars):
  - `VERSION_CODE=2`
  - `VERSION_NAME=1.0.1`

Make sure `versionCode` **always increases** for Play Store updates.

### 2) Signing
Do **not** commit keystores or passwords.

Option A (recommended): `keystore.properties`
- Copy `keystore.properties.example` → `keystore.properties`
- Fill in values
- Keep it untracked (add to `.gitignore` once you use git)

Option B: environment variables
- `KEYSTORE_PATH`
- `KEYSTORE_PASSWORD`
- `KEY_ALIAS`
- `KEY_PASSWORD`

### 3) Privacy policy
- Edit `PRIVACY_POLICY.md`
- Host it publicly (GitHub Pages / your website)
- Put the URL in Play Console and in `store-listing/privacy-policy-url.txt`

### 4) Crash monitoring (choose one)
Crash monitoring is strongly recommended for production. Two common options:

#### Option A: Firebase Crashlytics
- Requires a Firebase project + `google-services.json`
- Adds Gradle plugins and dependencies
- Good default if you already use Firebase
 
Setup steps:
- Create a Firebase project
- Add an Android app with package name `com.nishaantech.englishquest`
- Download `google-services.json` and place it at `app/google-services.json`
- Build a release APK/AAB:
  - `./gradlew assembleRelease`
  - or `./gradlew bundleRelease`

Notes:
- This repo applies Firebase plugins **only if** `app/google-services.json` exists, so the project stays buildable without secrets.
- Don’t commit `google-services.json` if you want to keep Firebase config out of VCS.

#### Option B: Sentry
- Requires a Sentry project + DSN
- Lightweight setup, good visibility + releases mapping

This repo includes Crashlytics dependencies and will enable Crashlytics automatically once `google-services.json` is added.

### 5) Store listing assets
Use `store-listing/` to keep assets and copy stable between releases.

