# Firebase Event Testing - Step by Step Guide

## Prerequisites Check

```bash
# 1. Verify ADB is installed
adb --version
# Output: Android Debug Bridge version X.X.X

# 2. Check device is connected
adb devices
# Output:
# List of attached devices
# emulator-5554           device  (or your device name)
# <device-id>             device

# 3. Verify Gradle is accessible
cd d:\NishaanTech\MathQuest
./gradlew --version
# Output: Gradle X.X.X
```

---

## STEP 1: Clean Build (5 minutes)

### Option A: Using Terminal (Recommended)

```bash
# Navigate to project
cd d:\NishaanTech\MathQuest

# Clean previous builds
./gradlew clean

# Build debug APK
./gradlew :app:assembleDebug

# Expected output ends with:
# BUILD SUCCESSFUL in Xs
# :app:assembleDebug

# Output location:
# app/build/outputs/apk/debug/app-debug.apk
```

### Option B: Using Android Studio
1. Open Android Studio
2. Click Build → Clean Project
3. Click Build → Make Project
4. Wait for "Build Successful" message

---

## STEP 2: Install on Device (2 minutes)

### Via ADB Command

```bash
# Option 1: Fresh install (uninstall first)
adb uninstall com.nishaantech.mathwiz.debug
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Option 2: Or just reinstall
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Expected output:
# Success
# or
# adb: failed to install app/build/outputs/apk/debug/app-debug.apk:
# cmd: Can't find service manager ('java.lang.RuntimeException')

# If error: Run "adb uninstall" first
```

### Verify Installation
```bash
# Check app is installed
adb shell pm list packages | grep mathwiz

# Expected output:
# package:com.nishaantech.mathwiz.debug
```

---

## STEP 3: Start Logcat Monitoring (Before Launching App)

### Terminal 1: Start Logcat Filter

```bash
# Clear previous logs
adb logcat -c

# Start monitoring with filter
adb logcat | grep -i "firebase\|analytics\|mathwiz\|quiz\|session"

# Keep this terminal open - you'll see events here
```

### What You'll See:
```
I/MathWizApp: 🚀 Starting MathWiz App initialization...
I/MathWizApp: ✅ SessionManager initialized and session started
I/SessionManager: ✅ Session started: session_1
I/PerformanceMonitor: ✅ App startup: 1234ms
I/MathWizApp: 📊 first_open event fired
```

---

## STEP 4: Launch App (Terminal 2)

### Terminal 2: Launch Command

```bash
# Launch app
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# Expected output:
# Starting: Intent { act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER]
#     cmp=com.nishaantech.mathwiz.debug/.MainActivity }
```

### What Happens:
- App starts on device
- Splashscreen appears (briefly)
- **Parental Consent Screen** appears (blocking)
- Terminal 1 shows logs including `first_open` event

---

## STEP 5: Test Event #1 - onboarding_started & parental_consent_given

### On Device Screen:
1. Wait for Parental Consent Screen
2. Read the content (shows mascot, consent info)

### What to See in Logcat (Terminal 1):
```
I/ParentalConsentScreen: onboarding_started event fired
```

### Next: Give Consent

1. **Check first box**: "I confirm I am parent/guardian"
2. **Check second box**: "I have read Privacy Policy"
3. **Check third box (optional)**: "Allow anonymous analytics"
4. **Tap "I Agree" button** (button becomes enabled)

### What to See in Logcat:
```
I/ParentalConsentScreen: parental_consent_given event fired with consent_type=full
I/ParentalConsentScreen: ✅ Firebase Analytics enabled with consent
I/ParentalConsentScreen: ✅ Firebase Crashlytics enabled
```

### Event Status:
- ✅ first_open - FIRED
- ✅ onboarding_started - FIRED
- ✅ parental_consent_given - FIRED

---

## STEP 6: Test Event #2 - onboarding_completed & session_started

### On Device:
- App navigates to **Home Screen**
- Shows quizzes, badges, daily challenge

### In Logcat:
```
I/HomeScreen: onboarding_completed event fired with time_to_completion_minutes=1
I/SessionManager: ✅ Session started: session_1
```

### Event Status:
- ✅ onboarding_completed - FIRED
- ✅ session_started - FIRED

---

## STEP 7: Test Event #3 - subject_opened

### On Device:
1. From Home Screen, **tap on a Subject** (Math, English, GK, etc.)
2. SubjectScreen appears with chapters

### In Logcat:
```
I/SubjectScreen: subject_opened event fired with subject=Math
```

### Event Status:
- ✅ subject_opened - FIRED

---

## STEP 8: Test Event #4 - quiz_started & quiz_completed

### On Device:
1. From SubjectScreen, **tap "Take Quiz"**
2. First question appears

### In Logcat:
```
I/QuizViewModel: quiz_started event fired
```

### Event Status:
- ✅ quiz_started - FIRED

### Complete Quiz:
1. **Answer questions** (randomly, or correctly if you want)
2. **Tap "Submit" on last question**
3. ResultScreen appears with score

### In Logcat:
```
I/QuizViewModel: quiz_completed event fired with score=75
```

### Event Status:
- ✅ quiz_completed - FIRED

---

## STEP 9: Test Event #5 - quiz_failed

### On Device:
1. Take **another quiz**
2. **Answer questions WRONG** to get < 60% score
3. **Submit**
4. ResultScreen shows "Failed"

### In Logcat:
```
I/ResultScreen: quiz_failed event fired with score=45, reason=low_score
```

### Event Status:
- ✅ quiz_failed - FIRED

---

## STEP 10: Test Event #6 - hint_used

### On Device:
1. **Take another quiz**
2. **Tap hint button** (💡 icon) during quiz
3. Hint appears

### In Logcat:
```
I/HintDialog: hint_used event fired with hint_level=1
```

### Event Status:
- ✅ hint_used - FIRED

---

## STEP 11: Test Event #7 - badges_screen_opened

### On Device:
1. **Go back to Home Screen**
2. **Tap "My Badges" section**
3. BadgesScreen appears

### In Logcat:
```
I/BadgesScreen: badges_screen_opened event fired
```

### Event Status:
- ✅ badges_screen_opened - FIRED

---

## STEP 12: Test Event #8 - daily_challenge_viewed

### On Device:
1. **Go back to Home Screen**
2. **Tap "Daily Challenge" section**
3. DailyChallengeScreen appears

### In Logcat:
```
I/DailyChallengeScreen: daily_challenge_viewed event fired
```

### Event Status:
- ✅ daily_challenge_viewed - FIRED

---

## STEP 13: Test Event #9 - session_ended

### In Terminal 2:

```bash
# Send app to background (don't close, just background)
adb shell input keyevent 3  # Press HOME key

# Wait 5 seconds
sleep 5

# Or force stop app
adb shell am force-stop com.nishaantech.mathwiz.debug
```

### In Logcat:
```
I/SessionManager: ✅ Session ended: 120s duration, 3 quizzes
```

### Event Status:
- ✅ session_ended - FIRED

---

## STEP 14: Test app_startup (Requires Fresh Start)

### In Terminal 2:

```bash
# Clear app data and uninstall
adb uninstall com.nishaantech.mathwiz.debug

# Reinstall
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Clear logcat
adb logcat -c

# Launch fresh
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity
```

### In Logcat:
```
I/MathWizApp: ✅ MathWiz App initialization complete in 1234ms
I/PerformanceMonitor: ✅ App startup: 1234ms
```

### Event Status:
- ✅ app_startup - FIRED

---

## Summary: Events Tested So Far

✅ first_open  
✅ onboarding_started  
✅ parental_consent_given  
✅ onboarding_completed  
✅ session_started  
✅ subject_opened  
✅ quiz_started  
✅ quiz_completed  
✅ quiz_failed  
✅ hint_used  
✅ badges_screen_opened  
✅ daily_challenge_viewed  
✅ session_ended  
✅ app_startup  

**Total: 14 events tested**  
**Testing Time: ~15-20 minutes**

---

## Retention Events (Require Time)

These events take days to trigger. To test them, you need to either:

### Option 1: Wait Actual Days
```bash
# Day 1: Install and open app
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# Day 2: Open app again (should trigger user_returned_day_1)
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# Day 8: Should trigger user_returned_day_7
# Day 31: Should trigger user_returned_day_30
```

### Option 2: Simulate in Emulator (Advanced)
```bash
# This is complex - not recommended for quick testing
# Skip for now, come back after ~30 days of usage
```

---

## Verify in Firebase Console

### 1. Open Firebase Console
- Go to: https://console.firebase.google.com/
- Select your project

### 2. Check Real-time Events
- Navigate to: **Analytics → Real-time**
- You should see events appearing live
- Event names: first_open, quiz_completed, etc.

### 3. Check Event Details
- Navigate to: **Analytics → Events**
- Click on event name (e.g., "quiz_completed")
- See parameters, event count, timestamps

### 4. Check Crashlytics
- Navigate to: **Crashlytics**
- Should show 0 crashes (no errors)
- Shows session count

---

## Troubleshooting

### Problem: App won't launch
```bash
# Check for errors
adb logcat | grep -i "error\|exception"

# Check if package exists
adb shell pm list packages | grep mathwiz

# If not, reinstall
adb uninstall com.nishaantech.mathwiz.debug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### Problem: No events in logcat
```bash
# Check if Firebase initialized
adb logcat | grep -i "firebase"

# Check if analytics enabled
adb logcat | grep "Analytics enabled"

# Check for exceptions
adb logcat | grep -i "exception"
```

### Problem: Events not showing in Firebase Console
- Wait up to 24 hours (Firebase batches events)
- Check if analytics consent was given
- Verify google-services.json is correct

---

## Quick Reference: All Commands

```bash
# Build
cd d:\NishaanTech\MathQuest
./gradlew clean
./gradlew :app:assembleDebug

# Install
adb uninstall com.nishaantech.mathwiz.debug
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Monitor
adb logcat -c
adb logcat | grep -i "firebase\|mathwiz\|quiz"

# Launch
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# Stop
adb shell am force-stop com.nishaantech.mathwiz.debug

# Send to background
adb shell input keyevent 3
```

---

**Estimated Total Time**: ~30 minutes for all instant-trigger events  
**Firebase Console Sync**: Up to 24 hours for full event display

---

Generated: 2026-07-13
