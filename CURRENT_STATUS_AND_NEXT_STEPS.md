# Current Status & Next Steps

## ✅ What's Been Fixed

### 1. Subject Name Mismatch ✅
- Fixed subject names to match database exactly
- Daily Challenge now generates successfully

### 2. Mixed Questions from All Subjects ✅
- Changed from 5 questions (one subject) to 10 questions (mixed)
- Questions are randomly selected from all subjects
- Example: 3 Math + 2 English + 2 GK + 2 EVS + 1 Hindi

### 3. Increased Rewards ✅
- XP: 50 → 100 XP
- Questions: 5 → 10

### 4. UI Improvements ✅
- Shows "MIXED SUBJECTS" instead of single subject
- Displays score after completion
- Shows "Come back tomorrow" message
- Better completion feedback

### 5. Bottom Navigation Fix ✅ (Just Fixed)
- **Problem**: Navigation was being called but not working
- **Root Cause**: `popUpTo(Screen.Home.route)` was creating invalid navigation state
- **Solution**: Changed to `popUpTo(navController.graph.startDestinationId)`
- **Status**: Should work now in new APK

---

## ⚠️ Known Issues

### 1. Start Challenge Button Does Nothing ❌
**Why**: I temporarily disabled it because we need a custom quiz screen

**Current Code**:
```kotlin
onChallengeStart = { challengeId ->
    // TODO: Navigate to special Daily Challenge Quiz screen
    Timber.d("Starting daily challenge: $challengeId")
    // Temporarily disabled until we create DailyChallengeQuizScreen
},
```

**What's Needed**:
- Create `DailyChallengeQuizScreen.kt`
- Load questions from `DailyChallenge.questions` (not from chapter/set)
- Show subject tag per question
- Save user answers back to challenge
- Navigate to results

### 2. One Attempt Per Day Not Enforced ❌
**Current**: UI shows "completed" but user could theoretically start again
**Needed**: Disable start button if `isCompleted == true`

---

## 📦 Latest APK

- **Location**: `app/build/outputs/apk/debug/app-debug.apk`
- **Build Time**: May 1, 2026 1:43 PM
- **Changes**: Fixed bottom navigation

### Install:
```bash
adb uninstall com.nishaantech.mathwiz
adb install app/build/outputs/apk/debug/app-debug.apk
```

---

## 🧪 Test This APK

### Navigation Test:
1. Open app
2. Go to Daily Challenge
3. **Click Home button** → Should navigate to Home now ✅
4. **Click Progress** → Should navigate to Progress ✅
5. **Click Profile** → Should navigate to Profile ✅
6. **Click Daily** → Should navigate back to Daily Challenge ✅

### Daily Challenge Test:
1. Go to Daily Challenge
2. See "MIXED SUBJECTS" and "10 Questions"
3. **Click "Start Challenge"** → Nothing happens (expected, needs custom quiz screen)

---

## 🚀 Next Steps (Priority Order)

### CRITICAL: Create Daily Challenge Quiz Screen

This is the most important missing piece. Here's what needs to be done:

#### Step 1: Create DailyChallengeQuizScreen.kt
```kotlin
@Composable
fun DailyChallengeQuizScreen(
    challengeId: String,
    onFinish: (score: Int, correct: Int, total: Int) -> Unit,
    onBack: () -> Unit,
    viewModel: DailyChallengeQuizViewModel = viewModel(...)
) {
    // Load challenge by ID
    // Display questions one by one
    // Show subject tag per question
    // Save user answers
    // Calculate score
    // Call onFinish
}
```

#### Step 2: Create DailyChallengeQuizViewModel.kt
```kotlin
class DailyChallengeQuizViewModel(
    private val challengeId: String,
    private val dailyChallengeManager: DailyChallengeManager,
) : ViewModel() {
    
    // Load challenge
    fun loadChallenge() {
        val challenge = dailyChallengeManager.getTodayChallenge()
        // Set up questions
    }
    
    // Handle answer selection
    fun selectAnswer(questionIndex: Int, answer: String) {
        // Save answer
    }
    
    // Complete challenge
    fun completeChallenge() {
        // Calculate score
        // Save to manager
        // Trigger onFinish
    }
}
```

#### Step 3: Add Navigation Route
```kotlin
// In Screen.kt
object DailyChallengeQuiz : Screen {
    const val ARG_CHALLENGE_ID = "challengeId"
    override val route = "daily_challenge_quiz/{$ARG_CHALLENGE_ID}"
    fun createRoute(challengeId: String) = "daily_challenge_quiz/$challengeId"
}
```

#### Step 4: Update NavGraph
```kotlin
composable(
    route = Screen.DailyChallengeQuiz.route,
    arguments = listOf(
        navArgument(Screen.DailyChallengeQuiz.ARG_CHALLENGE_ID) {
            type = NavType.StringType
        }
    )
) { backStackEntry ->
    val challengeId = backStackEntry.arguments?.getString(...)
    
    DailyChallengeQuizScreen(
        challengeId = challengeId,
        onFinish = { score, correct, total ->
            // Navigate to results or back to daily challenge
            navController.popBackStack()
        },
        onBack = { navController.popBackStack() }
    )
}
```

#### Step 5: Update DailyChallengeScreen
```kotlin
onChallengeStart = { challengeId ->
    navController.navigate(
        Screen.DailyChallengeQuiz.createRoute(challengeId)
    )
},
```

---

## 📋 Additional Improvements Needed

### 1. Enforce One Attempt Per Day
```kotlin
// In DailyChallengeScreen.kt
if (!isCompleted) {
    // Show Start button
} else {
    // Show "Completed" message
    // Disable button
    // Show "Come back tomorrow"
}
```

### 2. Add Answer Review Screen
- After completion, show all questions
- Show user's answer vs correct answer
- Color code: green for correct, red for wrong
- Show subject breakdown

### 3. Add Subject Breakdown
```kotlin
// After completion, show:
Mathematics: 3/4 (75%)
English: 2/2 (100%)
GK: 2/3 (67%)
EVS: 1/1 (100%)
```

### 4. Save User Answers
```kotlin
// Update DailyChallenge model to store answers
val updatedChallenge = challenge.copy(
    questions = challenge.questions.mapIndexed { index, q ->
        q.copy(userAnswer = userAnswers[index])
    }
)
```

---

## 💡 Design Considerations

### Daily Challenge Quiz Screen Design

```
┌─────────────────────────────────┐
│ ← Daily Challenge               │
├─────────────────────────────────┤
│ Question 3/10                   │
│ 📚 Mathematics                  │ ← Subject tag
│                                 │
│ What is 5 + 3?                  │
│                                 │
│ ○ 6                             │
│ ○ 7                             │
│ ○ 8                             │ ← Selected
│ ○ 9                             │
│                                 │
│ [Next Question →]               │
└─────────────────────────────────┘
```

### After Completion

```
┌─────────────────────────────────┐
│ 🎉 Challenge Complete!          │
├─────────────────────────────────┤
│ Score: 85%                      │
│ Correct: 8/10                   │
│ XP Earned: +100                 │
│                                 │
│ Subject Breakdown:              │
│ • Math: 3/4 (75%)               │
│ • English: 2/2 (100%)           │
│ • GK: 2/3 (67%)                 │
│ • EVS: 1/1 (100%)               │
│                                 │
│ [View Answers]                  │
│ [Back to Home]                  │
└─────────────────────────────────┘
```

---

## 🎯 Summary

### What Works Now:
✅ Daily Challenge generates with 10 mixed questions
✅ Subject names match database
✅ Streak tracking works
✅ XP rewards (100 XP)
✅ UI shows completion status
✅ Bottom navigation works (in new APK)

### What Doesn't Work:
❌ Start Challenge button (needs custom quiz screen)
❌ One-attempt enforcement (needs logic)
❌ Answer review (needs screen)

### Priority:
1. **Create DailyChallengeQuizScreen** (CRITICAL - blocks everything else)
2. Enforce one-attempt-per-day
3. Add answer review
4. Add subject breakdown

---

## 📞 Questions to Answer

### About Streaks:
**Q**: What happens to streak if user misses a day?
**A**: Resets to 0, but best streak is preserved

**Q**: Can user see streak history?
**A**: Not yet implemented, but could add calendar view

### About Rewards:
**Q**: What can users do with XP?
**A**: Currently just accumulates. Future: unlock features, levels, badges

**Q**: Should there be streak bonuses?
**A**: Good idea! E.g., 7-day streak = 2x XP

### About Questions:
**Q**: Should questions repeat?
**A**: Currently yes (random from pool). Could track "seen" questions to avoid repeats

**Q**: Should difficulty increase with streak?
**A**: Good idea for future! Higher streak = harder questions

---

**Next Action**: Install new APK and test if navigation works. Then we'll create the Daily Challenge Quiz Screen!
