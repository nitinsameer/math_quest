# Daily Challenge Testing Guide

## Quick Test Scenarios

### ✅ Test 1: Complete Challenge Flow
**Steps:**
1. Open app and navigate to Daily Challenge tab
2. Verify "Start Challenge" button is visible
3. Click "Start Challenge"
4. Answer all 10 questions
5. Click "See Results"
6. Verify result screen shows:
   - Score percentage
   - Stars (1-3 based on score)
   - XP earned (+100 XP)
   - Current and longest streak
   - All 10 questions with answers

**Expected Result:** ✅ All information displays correctly

---

### ✅ Test 2: State Persistence
**Steps:**
1. Complete a daily challenge (follow Test 1)
2. Navigate to Home tab
3. Navigate back to Daily Challenge tab
4. Verify "View Results" button is shown (NOT "Start Challenge")
5. Click "View Results"
6. Verify result screen shows same data as before

**Expected Result:** ✅ State persists, can view results again

---

### ✅ Test 3: Navigation Safety
**Steps:**
1. Start a daily challenge
2. Answer 2-3 questions
3. Press back button
4. Verify exit dialog appears
5. Click "Continue"
6. Verify quiz continues
7. Press back again
8. Click "Exit"
9. Verify returns to Daily Challenge screen
10. Click home icon in bottom nav
11. Verify navigates to home successfully

**Expected Result:** ✅ All navigation works correctly

---

### ✅ Test 4: One Challenge Per Day
**Steps:**
1. Complete a daily challenge
2. Return to Daily Challenge screen
3. Verify "View Results" button (NOT "Start Challenge")
4. Try to start challenge again
5. Verify it only shows "View Results"

**Expected Result:** ✅ Cannot start challenge again same day

---

### ✅ Test 5: Question Review
**Steps:**
1. Complete a daily challenge
2. View results
3. Scroll through all questions
4. Verify each question shows:
   - ✅ or ❌ indicator
   - Question number and subject
   - Question text
   - All options
   - Correct answer highlighted in green
   - Your wrong answer highlighted in red (if wrong)

**Expected Result:** ✅ All questions display correctly with proper indicators

---

### ✅ Test 6: Theme Switching
**Steps:**
1. Complete a daily challenge
2. View results
3. Go to Profile → Settings
4. Switch theme (Light ↔ Dark)
5. Return to Daily Challenge
6. View results again
7. Verify all colors adapt to theme

**Expected Result:** ✅ All screens are theme-aware

---

### ✅ Test 7: Streak Tracking
**Steps:**
1. Complete a daily challenge
2. Note the current streak (should be 1 if first time)
3. Check result screen shows same streak
4. Next day, complete another challenge
5. Verify streak increments to 2
6. Skip a day
7. Complete challenge
8. Verify streak resets to 1

**Expected Result:** ✅ Streak tracks correctly

---

### ✅ Test 8: XP Award
**Steps:**
1. Note current XP in profile
2. Complete a daily challenge
3. Check result screen shows "+100 XP"
4. Go to Profile
5. Verify XP increased by 100

**Expected Result:** ✅ XP awarded correctly

---

### ✅ Test 9: Back Button from Result
**Steps:**
1. Complete a daily challenge
2. View results
3. Click back button (‹)
4. Verify returns to Daily Challenge screen
5. Verify shows "View Results" button
6. Verify home navigation works

**Expected Result:** ✅ Back navigation works correctly

---

### ✅ Test 10: Loading States
**Steps:**
1. Open Daily Challenge tab
2. Verify loading indicator appears briefly
3. Verify challenge loads successfully
4. Start challenge
5. Verify quiz loads without issues

**Expected Result:** ✅ No stuck loading screens

---

## Edge Cases to Test

### 🔍 Edge Case 1: Network/Data Issues
**Steps:**
1. Clear app data
2. Open app
3. Navigate to Daily Challenge
4. Verify challenge generates successfully

**Expected Result:** ✅ Handles first-time generation

---

### 🔍 Edge Case 2: Rapid Navigation
**Steps:**
1. Complete challenge
2. Rapidly switch between tabs
3. Return to Daily Challenge multiple times
4. Verify state remains consistent

**Expected Result:** ✅ No state corruption

---

### 🔍 Edge Case 3: App Restart
**Steps:**
1. Complete challenge
2. Force close app
3. Reopen app
4. Navigate to Daily Challenge
5. Verify shows "View Results"
6. View results
7. Verify all data persists

**Expected Result:** ✅ Data persists across app restarts

---

### 🔍 Edge Case 4: Midnight Rollover
**Steps:**
1. Complete challenge before midnight
2. Wait until after midnight (or change device time)
3. Open Daily Challenge
4. Verify new challenge is generated
5. Verify can start new challenge

**Expected Result:** ✅ New challenge generated at midnight

---

## Visual Verification Checklist

### Daily Challenge Screen (Not Completed)
- [ ] Header shows "🎯 Daily Challenge"
- [ ] Streak card shows current and best streak
- [ ] Challenge card shows:
  - [ ] "Daily Challenge" title
  - [ ] "MIXED SUBJECTS" subtitle
  - [ ] "📚 Questions: 10"
  - [ ] "⭐ Reward: 100 XP"
  - [ ] "Start Challenge" button (gradient)
- [ ] Bottom navigation visible

### Daily Challenge Screen (Completed)
- [ ] Header shows "🎯 Daily Challenge"
- [ ] Streak card shows updated streak
- [ ] Challenge card shows:
  - [ ] "Daily Challenge" title with ✅
  - [ ] "MIXED SUBJECTS" subtitle
  - [ ] "📚 Questions: 10"
  - [ ] "⭐ Reward: 100 XP"
  - [ ] Stars (⭐⭐⭐ or ⭐⭐ or ⭐)
  - [ ] "+100 XP" badge
  - [ ] "View Results" button (gradient)
  - [ ] "Come back tomorrow" message
- [ ] Bottom navigation visible

### Quiz Screen
- [ ] Top bar shows:
  - [ ] "🎯 Daily Challenge"
  - [ ] "Question X/10"
  - [ ] Score pill (e.g., "0/10")
  - [ ] Exit button (✕)
- [ ] Progress bar shows current progress
- [ ] Subject tag (e.g., "📚 Mathematics")
- [ ] Question card with question text
- [ ] 4 option buttons
- [ ] After answering:
  - [ ] Correct answer shows ✅ and green border
  - [ ] Wrong answer shows ❌ and red border
  - [ ] "Next Question" or "See Results" button appears

### Result Screen
- [ ] Back button (‹) in top left
- [ ] "🎯 Daily Challenge" title centered
- [ ] Result card shows:
  - [ ] Celebration emoji (🎉, 🌟, 👍, or 💪)
  - [ ] Score percentage (large)
  - [ ] Stars (⭐⭐⭐ or ⭐⭐ or ⭐)
  - [ ] "X out of 10 correct"
  - [ ] "+100 XP" badge
- [ ] Streak card shows current and best streak
- [ ] "📝 Review Your Answers" header
- [ ] All 10 questions displayed with:
  - [ ] ✅ or ❌ indicator
  - [ ] Question number
  - [ ] Subject tag
  - [ ] Question text
  - [ ] All options
  - [ ] Correct answer with ✓ and green background
  - [ ] Wrong answer with ✗ and red background (if applicable)
- [ ] Bottom navigation visible

---

## Performance Checklist

- [ ] No lag when navigating between screens
- [ ] Smooth animations
- [ ] No memory leaks
- [ ] No ANR (Application Not Responding)
- [ ] Quick data loading
- [ ] Efficient state updates

---

## Accessibility Checklist

- [ ] All buttons have proper touch targets
- [ ] Text is readable in both themes
- [ ] Color contrast meets standards
- [ ] Navigation is intuitive
- [ ] Error states are clear

---

## Bug Report Template

If you find any issues, report using this template:

```
**Issue Title:** [Brief description]

**Steps to Reproduce:**
1. 
2. 
3. 

**Expected Behavior:**
[What should happen]

**Actual Behavior:**
[What actually happens]

**Screenshots:**
[If applicable]

**Device Info:**
- Device: 
- Android Version: 
- App Version: 

**Additional Context:**
[Any other relevant information]
```

---

## Success Criteria

All tests should pass with:
- ✅ No crashes
- ✅ No broken navigation
- ✅ State persists correctly
- ✅ One challenge per day enforced
- ✅ Results viewable anytime during the day
- ✅ All questions show with correct/wrong indicators
- ✅ Theme-aware design
- ✅ Smooth user experience
