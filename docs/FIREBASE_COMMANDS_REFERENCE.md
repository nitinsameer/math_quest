# Firebase Testing - All Commands Reference

Copy and paste these commands directly into your terminal.

---

## 🔧 SETUP & BUILD

### Clean Build (First Time)
```bash
cd d:\NishaanTech\MathQuest
./gradlew clean
./gradlew build
```

### Build Debug APK Only (Faster)
```bash
cd d:\NishaanTech\MathQuest
./gradlew :app:assembleDebug
```

### Build Release APK
```bash
cd d:\NishaanTech\MathQuest
./gradlew :app:assembleRelease
```

---

## 📱 DEVICE MANAGEMENT

### List All Devices
```bash
adb devices
```

### Install App (Fresh)
```bash
adb uninstall com.nishaantech.mathwiz.debug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### Install App (Update)
```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### Verify Installed
```bash
adb shell pm list packages | grep mathwiz
```

### Uninstall App
```bash
adb uninstall com.nishaantech.mathwiz.debug
```

---

## 🚀 LAUNCH APP

### Launch App
```bash
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity
```

### Launch with Timing
```bash
adb shell am start -S -n com.nishaantech.mathwiz.debug/.MainActivity
```

### Stop/Force Stop App
```bash
adb shell am force-stop com.nishaantech.mathwiz.debug
```

---

## 📊 LOGCAT MONITORING

### Clear Previous Logs
```bash
adb logcat -c
```

### Basic Monitoring
```bash
adb logcat
```

### Filter by Firebase
```bash
adb logcat | grep -i firebase
```

### Filter by App Tag
```bash
adb logcat | grep "MathWizApp\|SessionManager\|QuizViewModel"
```

### Filter Multiple Keywords
```bash
adb logcat | grep -i "firebase\|quiz_completed\|session_started"
```

### Filter by Log Level (INFO only)
```bash
adb logcat | grep "^I"
```

### Save to File
```bash
adb logcat > firebase_logs.txt
```

### Monitor Live & Save
```bash
adb logcat | tee firebase_logs.txt
```

### Exit Monitoring
Press: `Ctrl + C`

---

## 🎯 SPECIFIC EVENT TESTING

### Test: first_open
```bash
adb uninstall com.nishaantech.mathwiz.debug
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity
adb logcat | grep "first_open"
```

### Test: quiz_completed
```bash
adb logcat | grep "quiz_completed"
```

### Test: session_started
```bash
adb logcat | grep "session_started"
```

### Test: All Firebase Events
```bash
adb logcat | grep -i "firebase"
```

### Test: Error Events
```bash
adb logcat | grep -i "error"
```

---

## 🎮 DEVICE INTERACTION

### Home Button
```bash
adb shell input keyevent 3
```

### Back Button
```bash
adb shell input keyevent 4
```

### Recent Apps
```bash
adb shell input keyevent 187
```

### Power Button (Toggle Screen)
```bash
adb shell input keyevent 26
```

### Volume Up
```bash
adb shell input keyevent 24
```

### Volume Down
```bash
adb shell input keyevent 25
```

---

## 🔧 TROUBLESHOOTING COMMANDS

### Check for Errors
```bash
adb logcat | grep -i "error\|exception"
```

### Check Firebase Initialization
```bash
adb logcat | grep -i "firebase"
```

### Check Analytics Status
```bash
adb logcat | grep -i "analytics"
```

### Check if App Installed
```bash
adb shell pm list packages | grep mathwiz
```

### View App Permissions
```bash
adb shell pm list permissions
```

### Get App Process ID
```bash
adb shell pidof com.nishaantech.mathwiz.debug
```

### View App Data Directory
```bash
adb shell pm path com.nishaantech.mathwiz.debug
```

---

## 💾 ADVANCED LOGCAT COMMANDS

### Monitor Specific Pattern (Real-time)
```bash
adb logcat -v time | grep -E "first_open|quiz_completed|session_started"
```

### Monitor with Timestamps
```bash
adb logcat -v time
```

### Monitor with Process ID
```bash
adb logcat -v threadtime
```

### Get Last 100 Lines
```bash
adb logcat -d | tail -100
```

### Monitor and Count Events
```bash
adb logcat | grep "quiz_completed" | wc -l
```

### Export Logcat for Analysis
```bash
adb logcat -d > logcat_export.txt
```

---

## 🔄 COMPLETE WORKFLOW COMMANDS

### One-Liner: Build, Install, Monitor
```bash
cd d:\NishaanTech\MathQuest && ./gradlew :app:assembleDebug && adb uninstall com.nishaantech.mathwiz.debug && adb install -r app/build/outputs/apk/debug/app-debug.apk && adb logcat | grep -i firebase
```

### Step by Step: Build + Install + Monitor
```bash
# Terminal 1 - Monitor
adb logcat -c
adb logcat | grep -i "firebase\|quiz\|session"

# Terminal 2 - Build & Install
cd d:\NishaanTech\MathQuest
./gradlew :app:assembleDebug
adb uninstall com.nishaantech.mathwiz.debug
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Terminal 3 - Launch
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity
```

---

## 🎯 FIREBASE CONSOLE VERIFICATION

### Web Browser Commands
```
# Open Firebase Console in browser
https://console.firebase.google.com/

# Navigate to:
1. Project name → Analytics → Real-time
2. Or: Project name → Analytics → Events
3. Or: Project name → Crashlytics
```

---

## 📋 QUICK REFERENCE TABLE

| Task | Command |
|------|---------|
| Build debug APK | `./gradlew :app:assembleDebug` |
| Install app | `adb install -r app/build/outputs/apk/debug/app-debug.apk` |
| Launch app | `adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity` |
| Stop app | `adb shell am force-stop com.nishaantech.mathwiz.debug` |
| View logs | `adb logcat` |
| Filter logs | `adb logcat \| grep firebase` |
| Save logs | `adb logcat > logs.txt` |
| Clear logs | `adb logcat -c` |
| List devices | `adb devices` |
| List packages | `adb shell pm list packages \| grep mathwiz` |
| Home button | `adb shell input keyevent 3` |
| Back button | `adb shell input keyevent 4` |

---

## 🚨 COMMON ISSUES & COMMANDS

### Issue: Device Not Found
```bash
# List devices
adb devices

# Enable USB debugging on phone, then:
adb devices -l
```

### Issue: App Won't Install
```bash
# Uninstall first
adb uninstall com.nishaantech.mathwiz.debug

# Then install
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### Issue: Can't Find APK
```bash
# Check if APK exists
dir app\build\outputs\apk\debug\

# If not, rebuild
./gradlew :app:assembleDebug
```

### Issue: App Crashes
```bash
# View crash logs
adb logcat | grep -i "exception\|fatal\|crash"

# View full crash with stack trace
adb logcat | grep -A20 "Exception"
```

### Issue: No Events in Logs
```bash
# Check if Firebase initialized
adb logcat | grep -i "firebase"

# Check if analytics enabled
adb logcat | grep -i "analytics enabled"

# Check for errors
adb logcat | grep -i "error"
```

---

## 💡 TIPS & TRICKS

### Monitor Specific Package Only
```bash
adb logcat "com.nishaantech.mathwiz.debug *:I"
```

### Real-time Event Counter
```bash
watch "adb logcat -d | grep -c 'quiz_completed'"
```

### Create Timestamp Log
```bash
adb logcat -v time -b all > logcat_$(date +%Y%m%d_%H%M%S).txt
```

### Monitor in Real-time with Color
```bash
adb logcat | grep --color=auto -i firebase
```

### Save & Monitor Simultaneously
```bash
adb logcat -v threadtime | tee full_log.txt | grep firebase
```

---

## 📞 HELP COMMANDS

### ADB Help
```bash
adb --help
```

### ADB Version
```bash
adb version
```

### Gradle Version
```bash
./gradlew --version
```

### ADB Shell Help
```bash
adb shell help
```

---

## 🎓 UNDERSTANDING THE COMMANDS

```
adb                           = Android Debug Bridge
shell                         = Execute on device/emulator
am                            = Activity Manager
pm                            = Package Manager
start                         = Start activity/app
force-stop                    = Force close app
logcat                        = View system logs
grep                          = Filter/search text
|                             = Pipe (pass output to next command)
-i                            = Case-insensitive search
-c                            = Clear previous logs
-d                            = Dump and exit
-r                            = Reinstall/replace
```

---

## 🔗 Related Files

- `FIREBASE_TESTING_START_HERE.md` - Overview & quick start
- `QUICK_FIREBASE_TEST.md` - 5-minute testing
- `FIREBASE_TESTING_STEP_BY_STEP.md` - Detailed walkthrough
- `FIREBASE_EVENT_TESTING_GUIDE.md` - Complete guide for all 28 events

---

Generated: 2026-07-13  
Firebase Testing Command Reference v1.0

**Keep this file open while testing - copy/paste commands as needed!**
