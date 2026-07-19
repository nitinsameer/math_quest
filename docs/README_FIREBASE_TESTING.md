# Firebase Event Testing - Complete Guide

## 📚 Documentation Files

### Quick Start (5 minutes)
- **`FIREBASE_TESTING_START_HERE.md`** - Read this first!
- **`QUICK_FIREBASE_TEST.md`** - Copy/paste commands

### Step-by-Step (30 minutes)
- **`FIREBASE_TESTING_STEP_BY_STEP.md`** - Detailed walkthrough with expected outputs
- **`FIREBASE_TESTING_VISUAL_FLOW.txt`** - ASCII diagram of the flow

### Complete Reference
- **`FIREBASE_EVENT_TESTING_GUIDE.md`** - All 28 events explained
- **`FIREBASE_COMMANDS_REFERENCE.md`** - All commands you need

---

## 🚀 TL;DR - Get Started in 30 Seconds

```bash
# Terminal 1: Monitor events
adb logcat -c
adb logcat | grep -i "firebase\|quiz\|session"

# Terminal 2: Build & install
cd d:\NishaanTech\MathQuest
./gradlew :app:assembleDebug
adb uninstall com.nishaantech.mathwiz.debug
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Terminal 3: Launch app
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity

# Watch Terminal 1 for events!
```

---

## 📊 What You'll Test

### ✅ Instant Events (14 - Test Now)
1. first_open - Fresh install
2. onboarding_started - Consent screen
3. parental_consent_given - Check boxes
4. onboarding_completed - Reach home
5. session_started - App launch
6. subject_opened - Tap subject
7. quiz_started - Take quiz
8. quiz_completed - Submit quiz
9. quiz_failed - Score < 60%
10. hint_used - Tap hint
11. badges_screen_opened - Tap badges
12. daily_challenge_viewed - Tap challenge
13. session_ended - Close app
14. app_startup - Startup time

### ⏰ Retention Events (3 - Test Later)
- user_returned_day_1 (open app day 2)
- user_returned_day_7 (open app day 8)
- user_returned_day_30 (open app day 31)

### 🔄 Automatic Events (11)
- level_up, badge_earned, daily_challenge_completed, etc.

---

## 📖 Which File Should I Read?

| Situation | Read This |
|-----------|-----------|
| "Just tell me the commands" | `QUICK_FIREBASE_TEST.md` |
| "Walk me through it step-by-step" | `FIREBASE_TESTING_STEP_BY_STEP.md` |
| "I want to understand everything" | `FIREBASE_EVENT_TESTING_GUIDE.md` |
| "Show me the flow visually" | `FIREBASE_TESTING_VISUAL_FLOW.txt` |
| "I need a command reference" | `FIREBASE_COMMANDS_REFERENCE.md` |
| "I'm confused, help me start" | `FIREBASE_TESTING_START_HERE.md` |

---

## ✨ Key Features of This Guide

✅ **Copy & Paste Ready** - All commands ready to use  
✅ **Visual Diagrams** - ASCII flowcharts showing the process  
✅ **Expected Output** - Shows what you should see  
✅ **Troubleshooting** - Common issues & fixes  
✅ **Verification Steps** - How to confirm events fired  
✅ **Firebase Console** - How to check in Firebase  

---

## 🎯 Success Criteria

You'll know it's working when you see:

**In Terminal 1 (Logcat):**
```
I/MathWizApp: 📊 first_open event fired
I/ParentalConsentScreen: parental_consent_given event fired
I/QuizViewModel: quiz_completed event fired
```

**In Firebase Console (24h later):**
- Events appear in Analytics → Real-time
- Event count increases with each action

---

## ⏱️ Time Breakdown

| Phase | Time |
|-------|------|
| Build APK | 2-3 min |
| Install & Setup | 2 min |
| Test 14 Events | 10-15 min |
| Monitor in Console | 24 hours |
| **Total Quick Test** | **~20 min** |

---

## 🔧 System Requirements

- ✅ Android SDK tools installed
- ✅ `adb` command available
- ✅ Device or emulator connected
- ✅ USB debugging enabled (for physical device)
- ✅ Firebase project configured

---

## 📝 Recommended Reading Order

1. **Start Here**: `FIREBASE_TESTING_START_HERE.md`
2. **Visual Guide**: `FIREBASE_TESTING_VISUAL_FLOW.txt`
3. **Run Commands**: `QUICK_FIREBASE_TEST.md`
4. **Details**: `FIREBASE_TESTING_STEP_BY_STEP.md`
5. **Reference**: `FIREBASE_COMMANDS_REFERENCE.md`
6. **Complete Ref**: `FIREBASE_EVENT_TESTING_GUIDE.md`

---

## 💡 Pro Tips

💡 **Use 3 Terminals**:
- Terminal 1: Monitoring logcat (stays open)
- Terminal 2: Building & installing
- Terminal 3: Launching app & interacting

💡 **Save Logs**:
```bash
adb logcat > my_test_$(date +%Y%m%d_%H%M%S).txt
```

💡 **Quick Restart**:
```bash
adb shell am force-stop com.nishaantech.mathwiz.debug
adb logcat -c
adb shell am start -n com.nishaantech.mathwiz.debug/.MainActivity
```

💡 **Monitor Specific Event**:
```bash
adb logcat | grep "quiz_completed"
```

---

## 🎓 Learning Resources

### Firebase Documentation
- [Firebase Analytics Guide](https://firebase.google.com/docs/analytics)
- [Firebase Crashlytics](https://firebase.google.com/docs/crashlytics)
- [Firebase Console](https://console.firebase.google.com/)

### Android Testing
- [Android Debug Bridge Documentation](https://developer.android.com/studio/command-line/adb)
- [Logcat Documentation](https://developer.android.com/studio/command-line/logcat)

---

## 🆘 Troubleshooting Quick Links

**Problem: Device not found**
→ See: `FIREBASE_COMMANDS_REFERENCE.md` → Troubleshooting

**Problem: App won't launch**
→ See: `FIREBASE_TESTING_STEP_BY_STEP.md` → Troubleshooting

**Problem: No events appearing**
→ See: `FIREBASE_EVENT_TESTING_GUIDE.md` → Troubleshooting

**Problem: Firebase Console shows nothing**
→ See: `FIREBASE_EVENT_TESTING_GUIDE.md` → Firebase Console Verification

---

## 📞 Quick Support

| Issue | Command |
|-------|---------|
| See errors | `adb logcat \| grep -i error` |
| Check install | `adb shell pm list packages \| grep mathwiz` |
| Clear logs | `adb logcat -c` |
| Stop app | `adb shell am force-stop com.nishaantech.mathwiz.debug` |
| See all logs | `adb logcat` |

---

## 🎯 Next Steps

### Immediate (Today)
1. Read `FIREBASE_TESTING_START_HERE.md`
2. Run commands from `QUICK_FIREBASE_TEST.md`
3. Verify events in logcat

### Short Term (This Week)
1. Check Firebase Console for all events
2. Create funnels for onboarding & quizzes
3. Set up retention cohorts

### Long Term (After Launch)
1. Monitor retention events (D1, D7, D30)
2. Analyze user behavior
3. Optimize based on metrics

---

## 📋 File Overview

```
FIREBASE TESTING DOCUMENTATION:

├── README_FIREBASE_TESTING.md (this file)
│   └── Overview and file guide
│
├── FIREBASE_TESTING_START_HERE.md ⭐
│   └── Best starting point (quick start)
│
├── QUICK_FIREBASE_TEST.md ⭐
│   └── Copy/paste commands (5 min)
│
├── FIREBASE_TESTING_STEP_BY_STEP.md
│   └── Detailed walkthrough (30 min)
│
├── FIREBASE_TESTING_VISUAL_FLOW.txt
│   └── ASCII diagram of flow
│
├── FIREBASE_COMMANDS_REFERENCE.md
│   └── Complete command reference
│
└── FIREBASE_EVENT_TESTING_GUIDE.md
    └── All 28 events detailed (complete reference)
```

---

## ✅ Verification Checklist

After testing, confirm:

- [ ] App installs successfully
- [ ] Parental consent screen appears
- [ ] Events appear in Terminal 1 logcat
- [ ] Firebase Console accessible
- [ ] Events show in Analytics → Real-time (24h)
- [ ] At least 10 events verified
- [ ] No errors in logcat

---

## 🎉 Success!

When you see events like this in Terminal 1:
```
I/MathWizApp: 📊 first_open event fired ✓
I/ParentalConsentScreen: parental_consent_given event fired ✓
I/QuizViewModel: quiz_completed event fired ✓
```

**You've successfully tested Firebase events! 🚀**

---

## 📞 Support

**Need help?**
1. Check the troubleshooting section of relevant file
2. Search for your error message in `FIREBASE_COMMANDS_REFERENCE.md`
3. Review `FIREBASE_TESTING_VISUAL_FLOW.txt` for flow

---

Generated: 2026-07-13  
Firebase Event Testing - Complete Guide v1.0

**Ready to test? Start with `FIREBASE_TESTING_START_HERE.md` 👉**
