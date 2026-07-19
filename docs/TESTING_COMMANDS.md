# 🔧 TESTING COMMANDS - COPY & PASTE

**Use these commands to test the release build**

---

## STEP 1: BUILD RELEASE APK

```bash
cd d:\NishaanTech\MathQuest
.\gradlew assembleRelease --no-daemon
```

**Expected Output:**
```
BUILD SUCCESSFUL in 2m 1s
```

**APK Location:**
```
d:\NishaanTech\MathQuest\app\build\outputs\apk\release\app-release.apk
```

---

## STEP 2: INSTALL ON DEVICE

```bash
adb install -r d:\NishaanTech\MathQuest\app\build\outputs\apk\release\app-release.apk
```

**Expected Output:**
```
Success
```

---

## STEP 3: CLEAR LOGCAT

```bash
adb logcat -c
```

---

## STEP 4: START LOGCAT MONITORING

```bash
adb logcat | findstr "MathWiz|Firebase|Crash|Error|Exception"
```

**Keep this running in a separate terminal while testing**

---

## STEP 5: LAUNCH APP

```bash
adb shell am start -n com.nishaantech.mathwiz/.MainActivity
```

**Expected:** App launches, Parental Consent screen appears

---

## STEP 6: MONITOR FIREBASE EVENTS

### Option A: Firebase Console (Recommended)
1. Go to: https://console.firebase.google.com
2. Select MathQuest project
3. Go to Analytics → Real-time
4. Complete a quiz in the app
5. Verify event appears within 30 seconds

### Option B: Logcat
```bash
adb logcat | findstr "Firebase|Analytics|Crashlytics"
```

---

## STEP 7: TEST PARENTAL CONSENT

### In App:
1. Tap "I Agree" button
2. Check analytics checkbox (optional)
3. Tap "I Agree" again
4. Verify navigation to Onboarding

### In Logcat:
```
Look for: "Firebase Analytics enabled with consent"
Look for: "Firebase Crashlytics enabled"
```

---

## STEP 8: TEST QUIZ FLOW

### In App:
1. Enter player name
2. Select emoji
3. Go to Math subject
4. Select Numbers chapter
5. Select Set 1
6. Answer all questions
7. Submit quiz

### In Logcat:
```
Look for: "Quiz result recorded"
Look for: "Badge unlocked" (if applicable)
Look for: No "Exception" or "Error"
```

---

## STEP 9: TEST BADGE EARNING

### In App:
1. Complete 2 sets in same chapter with 60%+ accuracy
2. Verify badge popup appears
3. Go to Badges screen
4. Verify badge is there

### In Logcat:
```
Look for: "BADGE UNLOCKED"
Look for: No duplicate badge messages
```

---

## STEP 10: TEST CHAPTER NAMES

### In App:
1. Go to Parent Dashboard
2. Check "Needs Practice" section
3. Verify chapter names display (not IDs)

### Expected Names:
```
✅ "Nouns" (not "eng_nouns")
✅ "Articles" (not "eng_articles")
✅ "Pronouns" (not "eng_pronouns")
✅ All other chapter names
```

---

## STEP 11: CHECK FOR CRASHES

### In Logcat:
```bash
adb logcat | findstr "FATAL|CRASH|Exception|Error"
```

**Expected:** No output (no crashes)

---

## STEP 12: CHECK FIREBASE CRASHLYTICS

### In Firebase Console:
1. Go to Crashlytics
2. Verify no crashes reported
3. Verify crash-free sessions > 95%

---

## STEP 13: FORCE STOP AND RESTART

```bash
adb shell am force-stop com.nishaantech.mathwiz
adb shell am start -n com.nishaantech.mathwiz/.MainActivity
```

**Expected:** App restarts, progress is saved

---

## STEP 14: TEST OFFLINE

### In App:
1. Turn off WiFi and mobile data
2. Try to complete a quiz
3. Verify app handles offline gracefully
4. Turn on WiFi
5. Verify app recovers

---

## STEP 15: UNINSTALL

```bash
adb uninstall com.nishaantech.mathwiz
```

---

## TROUBLESHOOTING

### If App Crashes on Launch

**Check Logcat:**
```bash
adb logcat | findstr "Exception"
```

**Common Issues:**
- Minification broke Firebase → Disable minification
- Minification broke Room → Disable minification
- Minification broke Hilt → Disable minification

**Disable Minification:**
Edit `app/build.gradle.kts`:
```gradle
buildTypes {
    release {
        isMinifyEnabled = false  // Change to false
        isShrinkResources = false  // Change to false
    }
}
```

Then rebuild and test.

---

### If Firebase Doesn't Enable

**Check Logcat:**
```bash
adb logcat | findstr "Firebase"
```

**Common Issues:**
- google-services.json missing
- Firebase Console not configured
- Minification broke Firebase

**Verify google-services.json:**
```bash
dir d:\NishaanTech\MathQuest\app\google-services.json
```

Should exist and be valid.

---

### If Parental Consent Crashes

**Check Logcat:**
```bash
adb logcat | findstr "ParentalConsent"
```

**Common Issues:**
- DataStore not working
- Navigation broken
- UI rendering issue

**Check DataStore:**
```bash
adb shell "cat /data/data/com.nishaantech.mathwiz/files/datastore/player_prefs.pb"
```

---

### If Badge Duplication Occurs

**Check Logcat:**
```bash
adb logcat | findstr "BADGE UNLOCKED"
```

**Should see only ONE badge unlock message per quiz completion**

If you see multiple, mutex lock is not working.

---

### If Chapter Names Don't Display

**Check Logcat:**
```bash
adb logcat | findstr "WeakTopicRow"
```

**Should see chapter names being loaded**

If you see errors, QuizRepository is not loading chapters.

---

## QUICK TEST SCRIPT

Save as `test.bat`:

```batch
@echo off
echo Building release APK...
call .\gradlew assembleRelease --no-daemon

echo Installing APK...
adb install -r app\build\outputs\apk\release\app-release.apk

echo Clearing logcat...
adb logcat -c

echo Launching app...
adb shell am start -n com.nishaantech.mathwiz/.MainActivity

echo Monitoring logcat for 30 seconds...
timeout /t 30

echo Done! Check app on device.
```

Run with:
```bash
test.bat
```

---

## FIREBASE CONSOLE CHECKS

### Check Analytics Events:
1. Go to: https://console.firebase.google.com
2. Select MathQuest project
3. Analytics → Real-time
4. Complete a quiz in app
5. Event should appear within 30 seconds

### Check Crashlytics:
1. Go to: https://console.firebase.google.com
2. Select MathQuest project
3. Crashlytics
4. Verify no crashes
5. Verify crash-free sessions > 95%

### Check Performance:
1. Go to: https://console.firebase.google.com
2. Select MathQuest project
3. Performance
4. Check app startup time
5. Should be < 3 seconds

---

## ALOGCAT FILTERS

### Show All MathWiz Logs:
```bash
adb logcat | findstr "MathWiz"
```

### Show Firebase Logs:
```bash
adb logcat | findstr "Firebase"
```

### Show Crashes:
```bash
adb logcat | findstr "FATAL|CRASH|Exception"
```

### Show Badge Logs:
```bash
adb logcat | findstr "BADGE"
```

### Show Chapter Name Logs:
```bash
adb logcat | findstr "WeakTopicRow"
```

### Show All Errors:
```bash
adb logcat | findstr "Error|ERROR"
```

---

## DEVICE SETUP

### Enable Developer Options:
1. Settings → About Phone
2. Tap Build Number 7 times
3. Developer Options enabled

### Enable USB Debugging:
1. Settings → Developer Options
2. Enable USB Debugging
3. Connect device via USB

### Verify ADB Connection:
```bash
adb devices
```

Should show your device.

---

## FINAL CHECKLIST

- [ ] Release APK built successfully
- [ ] APK installed on device
- [ ] App launches without crash
- [ ] Parental consent screen appears
- [ ] Firebase Analytics enabled after consent
- [ ] Firebase Crashlytics enabled after consent
- [ ] Quiz flow works
- [ ] Badge earning works
- [ ] Chapter names display correctly
- [ ] No crashes in Logcat
- [ ] No crashes in Firebase Crashlytics
- [ ] App restarts and progress persists
- [ ] Offline behavior is graceful

---

**All tests pass?** → Ready for closed testing ✅

**Any test fails?** → Fix the issue and test again ❌

