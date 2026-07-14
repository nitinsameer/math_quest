# Firebase Testing - START HERE 🚀

## What You'll Do

Test all 28 Firebase events in MathQuest by:
1. Building debug APK
2. Installing on device/emulator
3. Running through app flows
4. Watching logs appear in real-time
5. Verifying in Firebase Console

**Total Time**: ~30 minutes

---

## 3 Essential Files

### 1. **QUICK_FIREBASE_TEST.md** ⚡
Use this for **quick reference** - copy/paste commands  
Best for: "Just tell me the commands"

### 2. **FIREBASE_TESTING_STEP_BY_STEP.md** 👣
Use this for **detailed walkthrough** - exact steps with expected outputs  
Best for: "Walk me through it step by step"

### 3. **FIREBASE_EVENT_TESTING_GUIDE.md** 📖
Use this for **complete reference** - every event explained  
Best for: "I want to understand everything"

---

## Quick Start (Copy & Paste)

### Terminal 1: Build & Install

```bash
cd d:\NishaanTech\MathQuest

# Build
./gradlew clean
./gradlew :app:assembleDebug

# Install
adb uninstall com.nishaantech.mathwiz.debug
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Verify installed
adb shell pm list packages | grep mathwiz
```

### Terminal 2: Monitor Events (keep open)

```bash
# Clear old logs
adb logcat -c

# Watch for Firebase events
adb logcat | grep -i "firebase\|quiz\|session\|analytics\|mathwiz"
```

### Terminal 3: Launch App

```bash
# Start app
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# Watch Terminal 2 for events!
```

---

## Testing Checklist

### ✅ Acquisition & Activation (Immediate - 2 min)
- [ ] **first_open** - Fresh install → launch
- [ ] **onboarding_started** - See consent screen
- [ ] **parental_consent_given** - Check 2 boxes → click agree
- [ ] **onboarding_completed** - Reach home screen

### ✅ Features (Easy - 5 min)
- [ ] **subject_opened** - Tap a subject
- [ ] **quiz_started** - Tap "Take Quiz"
- [ ] **quiz_completed** - Answer & submit
- [ ] **quiz_failed** - Score < 60%
- [ ] **hint_used** - Tap hint during quiz
- [ ] **badges_screen_opened** - Tap "My Badges"
- [ ] **daily_challenge_viewed** - Tap "Daily Challenge"

### ✅ Session & Performance (Automatic - 2 min)
- [ ] **session_started** - Auto when app starts
- [ ] **session_ended** - Auto when app closes
- [ ] **app_startup** - Auto on launch
- [ ] **screen_loaded** - Auto when screens load

### ⏰ Retention (Requires Time)
- [ ] **user_returned_day_1** - Open app day 2
- [ ] **user_returned_day_7** - Open app day 8  
- [ ] **user_returned_day_30** - Open app day 31

---

## Expected Logcat Output

When you run the tests, look for these patterns:

```
✅ GOOD - You'll see:
I/MathWizApp: 📊 first_open event fired
I/ParentalConsentScreen: parental_consent_given event fired
I/QuizViewModel: quiz_completed event fired
I/SessionManager: ✅ Session started

❌ BAD - You'll see:
ERROR: FirebaseAnalyticsManager - Failed to log event
Exception: Analytics not initialized
```

---

## Firebase Console Verification

After running tests:

1. Go to: **https://console.firebase.google.com/**
2. Select your project
3. Click: **Analytics → Real-time**
4. Should see events appearing live
5. Or: **Analytics → Events** to see all events

---

## Troubleshooting

| Problem | Solution |
|---------|----------|
| App won't launch | Run: `adb logcat \| grep ERROR` |
| No events in logcat | Check: `adb logcat \| grep firebase` |
| "Device not found" | Run: `adb devices` |
| Can't find APK | Make sure you built it: `./gradlew :app:assembleDebug` |
| Need to uninstall first | `adb uninstall com.nishaantech.mathwiz.debug` |

---

## Exact Commands to Copy

### Setup (First Time)
```bash
cd d:\NishaanTech\MathQuest
./gradlew clean build
```

### Install & Test (Every Time)
```bash
# Terminal 1 - Monitor
adb logcat -c
adb logcat | grep -i "firebase\|quiz\|session"

# Terminal 2 - Install
adb uninstall com.nishaantech.mathwiz.debug
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Terminal 3 - Launch
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity
```

---

## What Each Event Means

| Event | What It Means | When It Fires |
|-------|--------------|---------------|
| first_open | New user | First app launch ever |
| parental_consent_given | Parent approved | After checking boxes |
| quiz_completed | User finished quiz | After submitting answers |
| subject_opened | User exploring | Tap any subject |
| session_started | User in app | App launch |
| session_ended | User left | App close |
| app_startup | App loaded | Startup complete |

---

## Next Steps

### Immediate (Right Now - 30 min)
1. Build APK: `./gradlew :app:assembleDebug`
2. Install: `adb install -r app/build/outputs/apk/debug/app-debug.apk`
3. Test 14 instant events following checklists above
4. Verify in Firebase Console

### Soon (This Week)
1. Verify all events showing in Firebase Console
2. Set up Firebase dashboards
3. Create funnels for onboarding & quizzes
4. Monitor retention cohorts

### Later (After Launch)
1. Wait for retention events (D1, D7, D30)
2. Analyze user behavior
3. Optimize based on metrics

---

## Key Files

- `QUICK_FIREBASE_TEST.md` - Quick reference (5 min read)
- `FIREBASE_TESTING_STEP_BY_STEP.md` - Detailed guide (10 min read)
- `FIREBASE_EVENT_TESTING_GUIDE.md` - Complete reference (30 min read)

---

## 28 Events - Quick List

**Instant Test** (14 - do now):
1. first_open
2. onboarding_started
3. parental_consent_given
4. onboarding_completed
5. session_started
6. subject_opened
7. quiz_started
8. quiz_completed
9. quiz_failed
10. hint_used
11. badges_screen_opened
12. daily_challenge_viewed
13. session_ended
14. app_startup

**Wait for Time** (3 - test later):
15. user_returned_day_1 (day 2)
16. user_returned_day_7 (day 8)
17. user_returned_day_30 (day 31)

**Automatic** (11 - happen naturally):
18-28. Additional engagement events

---

## Success = Green Checkmarks ✅

When logcat shows messages like:
- "📊 first_open event fired" ✅
- "parental_consent_given event fired" ✅
- "quiz_completed event fired" ✅

And Firebase Console shows them after 24h ✅

---

**Ready? Start with Terminal commands above! 🚀**

---

Generated: 2026-07-13
