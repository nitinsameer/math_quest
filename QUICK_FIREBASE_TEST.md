# Quick Firebase Event Testing - Cheat Sheet

## TL;DR - Test in 5 Minutes

### Step 1: Build & Install (2 min)
```bash
cd d:\NishaanTech\MathQuest

# Build debug APK
./gradlew :app:assembleDebug

# Install on device
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### Step 2: Start Monitoring (1 min)
```bash
# Open new terminal
adb logcat | grep -i "firebase\|analytics\|quiz_completed\|session_started"
```

### Step 3: Launch App & Test (2 min)
```bash
# In first terminal
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# In logcat terminal, watch for events appearing:
# - first_open
# - onboarding_started
# - parental_consent_given
# - onboarding_completed
# - session_started
```

---

## Testing Each Event Type (Copy & Paste)

### Event: first_open
```bash
adb uninstall com.nishaantech.mathwiz.debug
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity
adb logcat | grep "first_open"
```

### Event: parental_consent_given
```bash
# App shows consent screen
# UI: Check 2 boxes + click "I Agree"
adb logcat | grep "parental_consent_given"
```

### Event: quiz_completed
```bash
# From home → tap subject → take quiz → answer q's → submit
adb logcat | grep "quiz_completed"
```

### Event: subject_opened
```bash
# From home → tap any subject
adb logcat | grep "subject_opened"
```

### Event: quiz_failed
```bash
# From home → take quiz → answer wrong → score < 60% → submit
adb logcat | grep "quiz_failed"
```

### Event: session_started
```bash
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity
adb logcat | grep "session_started"
```

### Event: session_ended
```bash
adb shell am force-stop com.nishaantech.mathwiz.debug
adb logcat | grep "session_ended"
```

### Event: app_startup
```bash
adb logcat | grep "initialization complete"
```

### Event: hint_used
```bash
# During quiz → tap hint button (💡)
adb logcat | grep "hint_used"
```

### Event: badges_screen_opened
```bash
# From home → tap "My Badges"
adb logcat | grep "badges_screen_opened"
```

### Event: daily_challenge_viewed
```bash
# From home → tap "Daily Challenge"
adb logcat | grep "daily_challenge_viewed"
```

---

## Firebase Console Check (Verify Events Sent)

1. Open: https://console.firebase.google.com/
2. Select project → Analytics → Real-time
3. Should see events appearing live
4. Or: Analytics → Events → filter by event name

---

## All Commands One-Liner

```bash
# Full test workflow
adb uninstall com.nishaantech.mathwiz.debug; \
adb install -r app/build/outputs/apk/debug/app-debug.apk; \
adb logcat -c; \
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity & \
adb logcat | grep -i "firebase\|quiz\|session\|analytics"
```

---

## Common Issues & Fixes

| Issue | Fix |
|-------|-----|
| App won't install | `adb uninstall com.nishaantech.mathwiz.debug` first |
| No events in logcat | Check: `adb logcat \| grep "ERROR\|Exception"` |
| Events not in Firebase | Wait 24 hours, or check if analytics enabled |
| Device not found | `adb devices` - enable USB debugging |
| App crashes | `adb logcat \| grep "Exception"` to see error |

---

## What to Look For in Logcat

**Good signs** ✅:
```
INFO: MathWizApp - 📊 first_open event fired
INFO: ParentalConsentScreen - parental_consent_given event fired
INFO: QuizViewModel - quiz_completed event fired
INFO: SessionManager - ✅ Session started
```

**Bad signs** ❌:
```
ERROR: FirebaseAnalyticsManager - Failed to log event
Exception: Analytics not enabled
NullPointerException in...
```

---

## 28 Events - Quick Reference

**Acquisition/Activation** (4):
- first_open, onboarding_started, parental_consent_given, onboarding_completed

**Session** (2):
- session_started, session_ended

**Engagement** (10):
- subject_opened, badges_screen_opened, daily_challenge_viewed, quiz_started, quiz_completed, hint_used, level_up, badge_earned, daily_challenge_completed, (duplicates)

**Retention** (3):
- user_returned_day_1, user_returned_day_7, user_returned_day_30

**Error** (3):
- quiz_failed, feature_error, network_error

**Performance** (4):
- app_startup, app_startup_slow, screen_loaded, screen_load_slow

---

**Total Testing Time**: ~30 minutes to test all events  
**Easiest Events to Test**: first_open, quiz_completed, subject_opened  
**Hardest Events to Test**: retention events (need to wait days)

---

Generated: 2026-07-13
