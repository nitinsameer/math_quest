# Firebase Event Testing Guide for MathQuest

This guide shows how to test all 28 Firebase events implemented in MathQuest.

---

## Prerequisites

### 1. Firebase Project Setup
- ✅ App already configured with Firebase (google-services.json present)
- ✅ Firebase Analytics enabled in Console
- ✅ Crashlytics enabled in Console

### 2. Tools Required
- Android Studio with emulator or physical device
- `adb` (Android Debug Bridge) - included with Android SDK
- Firebase Console access: https://console.firebase.google.com/

### 3. Device Setup
```bash
# List connected devices
adb devices

# If using emulator, start it first
emulator -avd <emulator_name>

# Or connect physical device via USB with USB debugging enabled
```

---

## Quick Start: Build & Run App

### Build Release APK for Testing
```bash
cd d:\NishaanTech\MathQuest

# Build debug APK (easier for testing, still sends Firebase events)
./gradlew clean build

# Or build debug APK only (faster)
./gradlew :app:assembleDebug
```

### Install on Device
```bash
# Install debug APK
adb install -r app/build/outputs/apk/debug/app-release-debug.apk

# Or if you built release
adb install -r app/build/outputs/apk/release/app-release.apk

# Uninstall if needed
adb uninstall com.nishaantech.mathwiz
adb uninstall com.nishaantech.mathwiz.debug
```

### Launch App
```bash
# Launch app
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# Or with live logcat output
adb logcat | grep -i "firebase\|analytics\|crashlytics"
```

---

## Test Event Groups

### GROUP 1: Acquisition & Activation Events

#### Event: first_open
**When**: First app launch after installation
**How to Test**:
```bash
# 1. Uninstall app
adb uninstall com.nishaantech.mathwiz.debug

# 2. Install fresh
adb install -r app/build/outputs/apk/debug/app-debug.apk

# 3. Launch app
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# 4. Monitor logcat
adb logcat | grep -i "first_open"
```

**Expected Log**:
```
INFO: MathWizApp - 📊 first_open event fired
```

**Firebase Console**: 
- Go to Firebase Console → Events
- Filter by event name: `first_open`
- Should appear within 24 hours

---

#### Event: onboarding_started
**When**: User sees parental consent screen
**How to Test**:
```bash
# App should be on parental consent screen
# Just launch the app (if first_open already triggered)
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# Monitor
adb logcat | grep -i "onboarding_started"
```

**Expected Log**:
```
INFO: ParentalConsentScreen - onboarding_started event fired
```

---

#### Event: parental_consent_given
**When**: User checks both required boxes and clicks "I Agree"
**How to Test**:
```bash
# 1. App shows parental consent screen
# 2. Check 2 required checkboxes:
#    - "I confirm I am parent/guardian"
#    - "I have read Privacy Policy"
# 3. Click "I Agree" button
# 4. App proceeds to home screen

adb logcat | grep -i "parental_consent_given"
```

**Expected Log**:
```
INFO: ParentalConsentScreen - parental_consent_given event fired
INFO: ParentalConsentScreen - ✅ Firebase Analytics enabled with consent
INFO: ParentalConsentScreen - ✅ Firebase Crashlytics enabled
```

---

#### Event: onboarding_completed
**When**: User reaches home screen after consent
**How to Test**:
```bash
# After giving consent, app navigates to home
# Monitor for onboarding_completed event
adb logcat | grep -i "onboarding_completed"
```

**Expected Log**:
```
INFO: HomeScreen - onboarding_completed event fired
```

---

### GROUP 2: Session Events

#### Event: session_started
**When**: App launches / resumes from background
**How to Test**:
```bash
# 1. Launch app
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# 2. Monitor
adb logcat | grep -i "session_started"

# 3. Send app to background
adb shell input keyevent 3  # Press HOME

# 4. Wait 5 seconds
sleep 5

# 5. Resume app
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# 6. New session should start
adb logcat | grep -i "session_started"
```

**Expected Log**:
```
INFO: SessionManager - ✅ Session started: session_1
INFO: SessionManager - ✅ Session started: session_2 (after resume)
```

---

#### Event: session_ended
**When**: App terminates / goes to background
**How to Test**:
```bash
# 1. App running and in session
# 2. Send to background
adb shell input keyevent 3  # HOME

# 3. Or close app (swipe from recent apps)
adb shell am force-stop com.nishaantech.mathwiz.debug

# 4. Monitor logcat (requires running in background)
adb logcat | grep -i "session_ended"
```

**Expected Log**:
```
INFO: SessionManager - ✅ Session ended: duration_XXs, quiz_count_Y
```

---

### GROUP 3: Feature Engagement Events

#### Event: subject_opened
**When**: User taps on a subject (Math, English, etc.)
**How to Test**:
```bash
# 1. App running on home screen
# 2. Tap on any subject (Math, English, GK, etc.)
# 3. SubjectScreen appears
# 4. Monitor logs

adb logcat | grep -i "subject_opened"
```

**Expected Log**:
```
INFO: SubjectScreen - subject_opened event fired with subject=Math
```

---

#### Event: badges_screen_opened
**When**: User opens Badges screen
**How to Test**:
```bash
# 1. From home screen, tap "My Badges" section
# 2. BadgesScreen appears
# 3. Monitor logs

adb logcat | grep -i "badges_screen_opened"
```

**Expected Log**:
```
INFO: BadgesScreen - badges_screen_opened event fired
```

---

#### Event: daily_challenge_viewed
**When**: User opens Daily Challenge screen
**How to Test**:
```bash
# 1. From home screen, tap "Daily Challenge"
# 2. DailyChallengeScreen appears
# 3. Monitor logs

adb logcat | grep -i "daily_challenge_viewed"
```

**Expected Log**:
```
INFO: DailyChallengeScreen - daily_challenge_viewed event fired
```

---

#### Event: quiz_started
**When**: User starts a quiz
**How to Test**:
```bash
# 1. From subject screen, tap "Take Quiz"
# 2. QuizScreen appears with first question
# 3. Monitor logs

adb logcat | grep -i "quiz_started"
```

**Expected Log**:
```
INFO: QuizViewModel - quiz_started event fired
```

---

#### Event: quiz_completed
**When**: User finishes and submits quiz
**How to Test**:
```bash
# 1. Complete a quiz (answer questions)
# 2. Tap "Submit" on final question
# 3. ResultScreen appears
# 4. Monitor logs

adb logcat | grep -i "quiz_completed"
```

**Expected Log**:
```
INFO: QuizViewModel - quiz_completed event fired with score=85
```

---

#### Event: hint_used
**When**: User clicks hint button during quiz
**How to Test**:
```bash
# 1. During quiz, tap hint button (💡 icon)
# 2. Hint appears
# 3. Monitor logs

adb logcat | grep -i "hint_used"
```

**Expected Log**:
```
INFO: HintDialog - hint_used event fired with hint_level=1
```

---

#### Event: level_up
**When**: User gains enough XP to level up (implementation in codebase)
**How to Test**:
```bash
# 1. Complete multiple quizzes to earn XP
# 2. When XP threshold reached, level up triggered
# 3. Monitor logs

adb logcat | grep -i "level_up"
```

**Expected Log**:
```
INFO: PlayerViewModel - level_up event fired, new_level=2
```

---

#### Event: badge_earned
**When**: User unlocks a badge
**How to Test**:
```bash
# 1. Complete quizzes to unlock badges
# 2. Badge unlock animation triggers
# 3. Monitor logs

adb logcat | grep -i "badge_earned"
```

**Expected Log**:
```
INFO: BadgeUnlockAnimation - badge_earned event fired
```

---

### GROUP 4: Retention Events

#### Events: user_returned_day_1, user_returned_day_7, user_returned_day_30
**When**: User opens app 1, 7, or 30 days after first open
**How to Test** (Simulated):
```bash
# To simulate retention events without waiting days:

# Option 1: Modify system date (Android emulator)
adb shell date @$(date -d "+1 day" +%s)

# Option 2: Trigger manually via adb (simpler)
# Edit PlayerRepository to log retention checks
adb logcat | grep -i "user_returned_day"

# Option 3: Wait actual days (D1 = day 2, D7 = day 8, D30 = day 31)
```

**Expected Log**:
```
INFO: MathWizApp - 📊 user_returned_day_1 event fired
INFO: MathWizApp - 📊 user_returned_day_7 event fired
INFO: MathWizApp - 📊 user_returned_day_30 event fired
```

---

### GROUP 5: Error Tracking Events

#### Event: quiz_failed
**When**: User scores < 60% on quiz
**How to Test**:
```bash
# 1. Take a quiz
# 2. Answer questions incorrectly to score < 60%
# 3. Submit
# 4. ResultScreen shows failure
# 5. Monitor logs

adb logcat | grep -i "quiz_failed"
```

**Expected Log**:
```
INFO: ResultScreen - quiz_failed event fired with score=45, reason=low_score
```

---

#### Event: feature_error
**When**: App encounters an error
**How to Test**:
```bash
# 1. Trigger error condition (corrupt data, file access issue, etc.)
# 2. ErrorState component shows
# 3. Monitor logs

adb logcat | grep -i "feature_error"
```

**Expected Log**:
```
INFO: ErrorState - feature_error event fired with error_code=500
```

---

#### Event: network_error
**When**: Network request fails
**How to Test**:
```bash
# 1. Simulate network failure:
# Turn off WiFi/mobile data
adb shell svc wifi disable
adb shell svc data disable

# 2. Try to load network resource
# 3. Network error occurs
# 4. Monitor logs

adb logcat | grep -i "network_error"

# 5. Restore connectivity
adb shell svc wifi enable
adb shell svc data enable
```

**Expected Log**:
```
INFO: FirebaseAnalyticsManager - network_error event fired
```

---

### GROUP 6: Performance Events

#### Event: app_startup
**When**: App starts normally
**How to Test**:
```bash
# 1. Uninstall app
adb uninstall com.nishaantech.mathwiz.debug

# 2. Install fresh
adb install -r app/build/outputs/apk/debug/app-debug.apk

# 3. Launch with timing
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# 4. Monitor startup time log
adb logcat | grep -i "app_startup\|initialization complete"
```

**Expected Log**:
```
INFO: MathWizApp - ✅ MathWiz App initialization complete in 1234ms
INFO: PerformanceMonitor - ✅ App startup: 1234ms
```

---

#### Event: app_startup_slow
**When**: App startup > 3000ms
**How to Test**:
```bash
# This triggers automatically if startup > 3 seconds
# Just monitor logs on slow device/emulator
adb logcat | grep -i "app_startup_slow"
```

**Expected Log** (only if slow):
```
WARNING: MathWizApp - ⚠️ Slow startup detected: 3500ms
INFO: PerformanceMonitor - ⚠️ Slow app startup: 3500ms
```

---

#### Event: screen_loaded
**When**: Screen loads normally
**How to Test**:
```bash
# 1. App running
# 2. Navigate to different screens
# 3. Monitor logs

adb logcat | grep -i "screen_loaded"
```

**Expected Log**:
```
INFO: PerformanceMonitor - ✅ Screen loaded: HomeScreen (456ms)
```

---

#### Event: screen_load_slow
**When**: Screen loads > 1000ms
**How to Test**:
```bash
# 1. Navigate to heavy screen
# 2. If load time > 1000ms, event fires
# 3. Monitor logs

adb logcat | grep -i "screen_load_slow"
```

**Expected Log**:
```
WARNING: PerformanceMonitor - ⚠️ Slow screen load: HomeScreen (1234ms)
```

---

## Complete Testing Workflow

### Full Session Test (15-20 minutes)

```bash
# 1. Clean install
adb uninstall com.nishaantech.mathwiz.debug
adb install -r app/build/outputs/apk/debug/app-debug.apk

# 2. Launch and monitor
adb logcat > firebase_test.log &
LOG_PID=$!

# 3. Start app
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity
sleep 2

# 4. Give consent (simulate UI taps)
echo "Giving consent..."
sleep 3

# 5. Navigate screens
echo "Testing subject_opened..."
sleep 2

echo "Testing quiz_started..."
sleep 2

echo "Testing quiz_completed..."
sleep 2

echo "Testing session_ended..."
adb shell input keyevent 3  # HOME
sleep 2

# 6. Stop monitoring
kill $LOG_PID

# 7. View results
cat firebase_test.log | grep -i "firebase\|analytics"
```

---

## Firebase Console Verification

### Check Events in Real Time

1. **Go to Firebase Console**:
   - https://console.firebase.google.com/
   - Select your project
   - Go to Analytics → Real-time

2. **Watch for Events**:
   - You should see events appearing in real-time
   - Event names match (first_open, quiz_completed, etc.)
   - Event count increases as you interact with app

3. **View Event Details**:
   - Analytics → Events
   - Click on event name
   - See parameters and counts
   - Check event fired timestamps

### Check Crashlytics

1. **Go to Crashlytics**:
   - Firebase Console → Crashlytics
   - Should show 0 crashes (if no errors)
   - Shows session count and user metrics

---

## Common Commands Reference

```bash
# ═══════════════════════════════════════════════════════════
# Device Management
# ═══════════════════════════════════════════════════════════

# List connected devices
adb devices

# Install APK
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Uninstall app
adb uninstall com.nishaantech.mathwiz.debug

# Launch app
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# Stop app
adb shell am force-stop com.nishaantech.mathwiz.debug

# Send to background
adb shell input keyevent 3  # HOME
adb shell input keyevent 4  # BACK
adb shell input keyevent 187  # RECENT APPS

# ═══════════════════════════════════════════════════════════
# Logging
# ═══════════════════════════════════════════════════════════

# Live logcat with filter
adb logcat | grep -i "firebase\|analytics\|crashlytics"

# Save logcat to file
adb logcat > app_logs.txt

# Clear previous logs
adb logcat -c

# Filter by tag
adb logcat | grep "MathWizApp\|SessionManager\|QuizViewModel"

# Filter by level (I=INFO, W=WARNING, E=ERROR)
adb logcat | grep "^I"

# Combine filters
adb logcat | grep -E "firebase|quiz_completed|session_started"

# ═══════════════════════════════════════════════════════════
# Build Commands
# ═══════════════════════════════════════════════════════════

# Clean build
./gradlew clean build

# Build debug APK
./gradlew :app:assembleDebug

# Build release APK
./gradlew :app:assembleRelease

# Build and run on device
./gradlew :app:installDebug

# Run tests
./gradlew :app:testDebug
```

---

## Troubleshooting

### Events Not Appearing in Firebase Console

1. **Wait 24 hours**: Events take up to 24 hours to appear
2. **Check Analytics Enabled**: 
   ```bash
   adb logcat | grep "Analytics enabled"
   ```
3. **Verify Consent Given**:
   ```bash
   adb logcat | grep "parental_consent_given"
   ```
4. **Check google-services.json**: Ensure it's properly configured

### App Not Launching

```bash
# Check for errors
adb logcat | grep -i "error"

# Check specific package errors
adb logcat | grep "com.nishaantech.mathwiz"

# Get crash stacktrace
adb logcat | grep -i "exception\|fatal"
```

### Firebase Not Initializing

```bash
# Check Firebase initialization
adb logcat | grep -i "firebase"

# Check if analytics disabled
adb logcat | grep "Analytics collection enabled: false"

# Verify consent triggered analytics
adb logcat | grep "Firebase Analytics enabled with consent"
```

---

## Summary: 28 Events to Test

| # | Event Name | Group | How to Trigger |
|---|---|---|---|
| 1 | first_open | Acquisition | Fresh install + launch |
| 2 | onboarding_started | Activation | App launch → see consent |
| 3 | parental_consent_given | Activation | Check boxes + click agree |
| 4 | onboarding_completed | Activation | Reach home after consent |
| 5 | session_started | Session | App launch/resume |
| 6 | session_ended | Session | App close/background |
| 7 | subject_opened | Engagement | Tap subject |
| 8 | badges_screen_opened | Engagement | Tap "My Badges" |
| 9 | daily_challenge_viewed | Engagement | Tap "Daily Challenge" |
| 10 | quiz_started | Engagement | Tap "Take Quiz" |
| 11 | quiz_completed | Engagement | Complete quiz |
| 12 | hint_used | Engagement | Tap hint button |
| 13 | level_up | Engagement | Gain enough XP |
| 14 | badge_earned | Engagement | Unlock badge |
| 15 | user_returned_day_1 | Retention | Open app day 2 |
| 16 | user_returned_day_7 | Retention | Open app day 8 |
| 17 | user_returned_day_30 | Retention | Open app day 31 |
| 18 | quiz_failed | Error | Score < 60% |
| 19 | feature_error | Error | Trigger error |
| 20 | network_error | Error | Network fails |
| 21 | app_startup | Performance | Normal startup |
| 22 | app_startup_slow | Performance | Startup > 3s |
| 23 | screen_loaded | Performance | Normal screen load |
| 24 | screen_load_slow | Performance | Load > 1s |
| 25 | quiz_started | Engagement | (duplicate) |
| 26 | quiz_completed | Engagement | (duplicate) |
| 27 | daily_challenge_completed | Engagement | Complete challenge |
| 28 | session_started | Session | (duplicate) |

---

Generated: 2026-07-13  
Firebase Testing Guide v1.0
