# MathQuest v1.0.0 - Testing Guide

## Quick Start

### What You Need to Do
1. **Install the new APK** on your device
2. **Test the app** following the checklist below
3. **Report any issues** you find

### Where to Find the APK
- **Minified version (with ProGuard)**: `app/build/outputs/apk/release/app-release.apk`
- **Non-minified version (backup)**: `app-release-v1.0.0.apk` (in project root)

---

## Installation

### Step 1: Uninstall Previous Version
```bash
# On your device or via ADB
adb uninstall com.nishaantech.mathwiz
```

### Step 2: Install New APK
```bash
# Via ADB
adb install -r app/build/outputs/apk/release/app-release.apk

# Or manually: Copy APK to device and install
```

### Step 3: Launch the App
- Tap the MathQuest icon
- Wait for the app to load (first launch takes 2-3 seconds)

---

## Testing Checklist

### ✅ Basic Functionality

#### Home Screen
- [ ] App launches without crashing
- [ ] Home screen displays without errors
- [ ] All 7 subjects are visible:
  - [ ] Mathematics
  - [ ] English Grammar
  - [ ] Hindi Grammar
  - [ ] Environmental Studies
  - [ ] General Knowledge
  - [ ] Computer
  - [ ] Logical Reasoning

#### Subject Navigation
- [ ] Can tap on each subject
- [ ] Subject detail screen loads
- [ ] Chapters are displayed for each subject
- [ ] Chapter count matches expected (varies by subject)

#### Quiz Functionality
- [ ] Can select a chapter
- [ ] Can select a difficulty level (Beginner/Intermediate/Pro)
- [ ] Quiz loads without errors
- [ ] Questions display correctly
- [ ] Can select answers
- [ ] Can submit answers
- [ ] Results screen shows score

#### Progress Tracking
- [ ] Progress is saved after completing a quiz
- [ ] Can see progress on the Progress screen
- [ ] Progress persists after closing and reopening app

### ⚠️ Performance

#### First Launch
- [ ] App launches within 5 seconds
- [ ] Database seeding completes without errors
- [ ] No "Loading..." screen hangs

#### Subsequent Launches
- [ ] App launches instantly (< 1 second)
- [ ] No lag when navigating between screens
- [ ] Smooth scrolling in chapter lists

#### Memory Usage
- [ ] App doesn't crash due to memory issues
- [ ] No excessive battery drain
- [ ] No excessive data usage

### 🔍 Error Handling

#### Network Issues
- [ ] App works without internet connection
- [ ] No crashes when network is unavailable
- [ ] Graceful error messages if needed

#### Edge Cases
- [ ] App works after clearing app data
- [ ] App works after uninstalling and reinstalling
- [ ] App works on different screen sizes
- [ ] App works in both portrait and landscape

### 📊 Data Integrity

#### JSON Data
- [ ] All questions load correctly
- [ ] No missing questions
- [ ] No duplicate questions
- [ ] Correct answers are marked correctly
- [ ] Hints display properly

#### Database
- [ ] All 7 subjects are in database
- [ ] All chapters are loaded
- [ ] All questions are available
- [ ] No data corruption

---

## Detailed Test Scenarios

### Scenario 1: First Time User
1. Install app
2. Launch app
3. Wait for database seeding (2-3 seconds)
4. Verify home screen loads with all subjects
5. **Expected**: All subjects visible, no errors

### Scenario 2: Complete a Quiz
1. Navigate to Mathematics
2. Select Chapter 1
3. Select Beginner level
4. Answer all questions
5. Submit quiz
6. Check results
7. Go to Progress screen
8. Verify progress is saved
9. **Expected**: Progress shows completed quiz

### Scenario 3: Restart App
1. Complete Scenario 2
2. Close app completely
3. Reopen app
4. Go to Progress screen
5. Verify previous progress is still there
6. **Expected**: Progress persists

### Scenario 4: Different Difficulty Levels
1. Select a chapter
2. Try Beginner level
3. Go back and try Intermediate level
4. Go back and try Pro level
5. **Expected**: Different questions for each level

### Scenario 5: All Subjects
1. Test each of the 7 subjects:
   - Mathematics
   - English Grammar
   - Hindi Grammar
   - Environmental Studies
   - General Knowledge
   - Computer
   - Logical Reasoning
2. Verify each has chapters
3. Verify each has questions
4. **Expected**: All subjects work correctly

---

## What to Look For

### ✅ Good Signs
- App launches quickly
- All subjects and chapters load
- Questions display correctly
- Progress is saved
- No crashes or errors
- Smooth navigation
- Responsive UI

### ❌ Bad Signs
- "Failed to load data" error
- Missing subjects or chapters
- Blank screens
- Crashes when navigating
- Progress not saved
- Slow performance
- Unresponsive UI

---

## Logging and Debugging

### How to Check Logs
```bash
# View real-time logs
adb logcat | grep "MathWiz\|QuizRepository\|HomeViewModel"

# Save logs to file
adb logcat > logs.txt

# Filter for errors
adb logcat | grep "ERROR\|FAILED\|Exception"
```

### What to Look For in Logs
- `✅ Database initialized` - Good sign
- `✅ Loaded X chapters` - Good sign
- `❌ Failed to seed` - Bad sign
- `❌ JSON parsing error` - Bad sign
- `❌ Exception` - Bad sign

### Important Log Messages
```
✅ QuizRepository: 📂 Loading math.json...
✅ QuizRepository: ✅ Parsed math.json: Mathematics with 10 chapters
✅ QuizRepository: ✅ Successfully seeded math.json
✅ QuizRepository: 📊 Seeding complete: 7 succeeded, 0 failed
✅ HomeViewModel: ✅ Loaded 70 chapters from database
```

---

## Reporting Issues

### If You Find a Problem

1. **Note the exact error message**
   - Screenshot the error
   - Write down what you were doing

2. **Check the logs**
   - Run `adb logcat` and capture the error
   - Save the log output

3. **Try to reproduce**
   - Can you make it happen again?
   - What are the exact steps?

4. **Report with details**
   - Device model and Android version
   - Exact error message
   - Steps to reproduce
   - Log output
   - Screenshot if applicable

### Example Bug Report
```
Device: Samsung Galaxy A12
Android: 11
Error: "Failed to load data: Failed to seed any subjects!"
Steps:
1. Installed app
2. Launched app
3. Waited 5 seconds
4. Got error on home screen

Logs:
[ERROR] QuizRepository: ❌ Failed to seed math.json: ...
```

---

## Success Criteria

### Minimum (Must Have)
- [ ] App launches without crashing
- [ ] Home screen displays all 7 subjects
- [ ] Can navigate to subjects and see chapters
- [ ] Can complete a quiz
- [ ] Progress is saved

### Ideal (Should Have)
- [ ] All of the above
- [ ] APK size is smaller than 14.4 MB
- [ ] First launch takes < 3 seconds
- [ ] No errors in logs
- [ ] Smooth performance

### Excellent (Nice to Have)
- [ ] All of the above
- [ ] Works on multiple devices
- [ ] Works on different Android versions
- [ ] No memory leaks
- [ ] No battery drain

---

## Timeline

### Today
- [ ] Install and test basic functionality
- [ ] Report any critical issues

### Tomorrow
- [ ] Test all subjects thoroughly
- [ ] Test edge cases
- [ ] Verify performance

### This Week
- [ ] Complete all testing
- [ ] Compile final report
- [ ] Decide on release readiness

---

## Questions to Answer

After testing, please answer:

1. **Does the app launch successfully?** YES / NO
2. **Do all 7 subjects appear on home screen?** YES / NO
3. **Can you complete a quiz?** YES / NO
4. **Is progress saved?** YES / NO
5. **Are there any crashes?** YES / NO
6. **Any error messages?** YES / NO (if yes, describe)
7. **Overall performance?** GOOD / ACCEPTABLE / POOR
8. **Would you release this?** YES / NO / MAYBE

---

## Troubleshooting

### Problem: "Failed to load data" Error
**Solution**:
1. Check logs for specific error
2. Uninstall and reinstall app
3. Clear app data and try again
4. If persists, use non-minified version

### Problem: App Crashes on Launch
**Solution**:
1. Check device storage (need at least 100 MB free)
2. Check Android version (min SDK 26)
3. Uninstall and reinstall
4. Check logs for crash details

### Problem: Chapters Not Loading
**Solution**:
1. Wait 5 seconds on first launch
2. Check internet connection (not required, but try anyway)
3. Clear app cache
4. Uninstall and reinstall

### Problem: Progress Not Saving
**Solution**:
1. Check device storage
2. Check app permissions
3. Restart device
4. Uninstall and reinstall

---

## Contact

If you have questions or issues:
1. Check this guide first
2. Check the logs
3. Try the troubleshooting steps
4. Report with detailed information

---

**Testing Guide Version**: 1.0
**Last Updated**: May 23, 2026
**Status**: Ready for Testing
