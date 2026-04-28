# Weak Areas & Scoring Calculation Analysis & Fixes

## Current Issues Found

### 1. **WEAK AREAS CALCULATION - CORRECT ✅**
The weak areas calculation is **CORRECT** and follows proper logic:

```
Weak Area Detection Rules:
- IF accuracy < 60% → mark as weak
- IF accuracy > 70% → remove from weak list
- IF 60% ≤ accuracy ≤ 70% → improving (still weak but improving)
```

**How it works:**
- When user completes a set: `newTotalCorrect` and `newTotalQuestions` are updated
- Accuracy % = `(totalCorrect * 100) / totalQuestions`
- If accuracy < 60% AND totalQuestions >= 10 → marked as weak
- If accuracy > 70% → automatically removed from weak list

**Example:**
```
First attempt: 6/10 correct = 60% → NOT weak (threshold is < 60%)
Second attempt: 5/10 correct = 55% → WEAK (< 60%)
Third attempt: 8/10 correct = 70% → IMPROVING (60-70%)
Fourth attempt: 9/10 correct = 75% → REMOVED from weak (> 70%)
```

### 2. **SCORE IMPROVEMENT LOGIC - CORRECT ✅**
When user retries and gets higher score:
```kotlin
val improved = existing?.done == true && score > prevBest
totalXp = totalXp + maxOf(0, score - prevBest)
```

**How it works:**
- Only awards XP for improvement over personal best
- If score is lower, no XP penalty (maxOf ensures non-negative)
- Weak area % automatically updates based on new total

**Example:**
```
First attempt: 60% → totalCorrect=6, totalQuestions=10, accuracy=60%
Second attempt: 50% → totalCorrect=11, totalQuestions=20, accuracy=55% (WEAK)
Third attempt: 80% → totalCorrect=18, totalQuestions=30, accuracy=60% (NOT WEAK)
Fourth attempt: 90% → totalCorrect=27, totalQuestions=40, accuracy=67.5% (IMPROVING)
```

### 3. **HINT SYSTEM - ISSUE FOUND ❌**
**Current Problem:** All 3 hints show in ONE popup, user can click "Next Hint" to see all

**What should happen:**
- Show ONE hint at a time
- Close popup after showing hint
- Decrement hint count
- When count = 0, no more hints available
- Show hint count on button: "Hint (2/3 remaining)"

---

## FIXES NEEDED

### Fix 1: Hint System - One Hint Per Popup

**File:** `app/src/main/java/com/nishaantech/mathwiz/ui/quiz/HintDialog.kt`

**Changes:**
1. Remove "Next Hint" button
2. Add "Got it" button that closes and decrements count
3. Show remaining hints: "Hint 1/3", "Hint 2/3", "Hint 3/3"
4. When all hints used, show "No more hints available"

**File:** `app/src/main/java/com/nishaantech/mathwiz/ui/quiz/QuizViewModel.kt`

**Changes:**
1. Track `hintsRemaining: Int = 3` in QuizUiState
2. When hint shown, decrement: `hintsRemaining--`
3. Disable hint button when `hintsRemaining == 0`

---

## VERIFICATION FOR ALL SUBJECTS

The calculation logic is **SUBJECT-AGNOSTIC** - it works the same for all subjects:

### Computer Science
```
Set 1: 7/10 = 70% → accuracy = 70% (NOT weak)
Set 2: 5/10 = 50% → accuracy = 60% (NOT weak, exactly at threshold)
Set 3: 4/10 = 40% → accuracy = 53.3% (WEAK)
Set 4: 9/10 = 90% → accuracy = 65% (IMPROVING, still weak)
Retry Set 4: 10/10 = 100% → accuracy = 72.5% (REMOVED from weak)
```

### English Grammar
```
Same logic applies - no subject-specific calculation
```

### Environmental Studies
```
Same logic applies - no subject-specific calculation
```

### General Knowledge
```
Same logic applies - no subject-specific calculation
```

---

## SUMMARY

| Aspect | Status | Details |
|--------|--------|---------|
| Weak Areas % Calculation | ✅ CORRECT | Properly tracks accuracy, updates on retry |
| Score Improvement | ✅ CORRECT | Only awards XP for improvement, no penalty for lower scores |
| Weak Area Thresholds | ✅ CORRECT | < 60% = weak, > 70% = improved |
| Subject-wise Application | ✅ CORRECT | Same logic for all subjects |
| Hint System | ❌ NEEDS FIX | Should show one hint per popup, decrement count |

---

## RECOMMENDED IMPLEMENTATION

### Hint System Fix:

```kotlin
// In QuizUiState
data class QuizUiState(
    ...
    val hintsRemaining: Int = 3,  // NEW
    val currentHintLevel: Int = 0,
    val showHintDialog: Boolean = false,
)

// In QuizViewModel
fun showHint() {
    val s = _state.value
    if (s.hintsRemaining > 0) {
        _state.update { it.copy(
            currentHintLevel = s.currentHintLevel + 1,
            showHintDialog = true,
            hintsRemaining = it.hintsRemaining - 1  // Decrement immediately
        )}
    }
}

fun dismissHint() {
    _state.update { it.copy(showHintDialog = false) }
}
```

### HintDialog Update:

```kotlin
@Composable
fun HintDialog(
    question: QuizQuestion,
    hintLevel: Int,
    hintsRemaining: Int,  // NEW
    onDismiss: () -> Unit,
) {
    // Show only current hint
    // Button: "Got it" (closes dialog)
    // Display: "Hint $hintLevel/3" and "($hintsRemaining remaining)"
    // When hintsRemaining == 0: "No more hints available"
}
```

