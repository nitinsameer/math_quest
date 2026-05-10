# Daily Challenge Implementation Analysis

## Overview
The Daily Challenge feature in MathWiz is a gamified daily quiz that resets every day at midnight (00:00). It offers mixed questions from all subjects and provides XP rewards for completion.

---

## 1. RESET TIMING & LOGIC

### When Does It Reset?
- **Reset Time**: Midnight (00:00) every day
- **Date Format**: Uses `LocalDate.now()` in `yyyy-MM-dd` format
- **Location**: `DailyChallengeManager.kt` - `getTodayChallenge()` function

### How Reset Works:
```kotlin
suspend fun getTodayChallenge(): DailyChallenge? {
    val today = LocalDate.now().format(DATE_FORMATTER)  // Gets today's date
    val existingChallenge = getCurrentChallenge()
    
    // If challenge exists and is for today, return it
    if (existingChallenge != null && existingChallenge.date == today) {
        return existingChallenge
    }
    
    // Generate new challenge for today (if date changed)
    val newChallenge = generateDailyChallenge(today)
    saveDailyChallenge(newChallenge)
    return newChallenge
}
```

### Key Points:
- ✅ **Date-based reset**: Compares stored challenge date with `LocalDate.now()`
- ✅ **Automatic generation**: New challenge auto-generates when date changes
- ✅ **Persistent storage**: Uses DataStore (encrypted preferences) to save challenges

---

## 2. SCENARIO: User at 11:59 PM

### What Happens at 11:59 PM?
1. User opens Daily Challenge screen
2. `getTodayChallenge()` is called
3. Current date is still **today** (e.g., "2026-05-10")
4. Stored challenge date matches current date
5. **Same challenge is returned** ✅

### Can User Complete at 11:59 PM?
- **YES** ✅ - User can start and complete the challenge
- Challenge is marked as `isCompleted = true`
- XP reward (100 XP) is awarded
- Streak is updated

### What Happens at 12:01 AM?
1. User opens Daily Challenge screen
2. `getTodayChallenge()` is called
3. Current date is now **tomorrow** (e.g., "2026-05-11")
4. Stored challenge date is **yesterday** ("2026-05-10")
5. **New challenge is generated** for today ✅
6. User can start the new challenge immediately

### Timeline Example:
```
11:59 PM (May 10):
  - Challenge date: "2026-05-10"
  - Current date: "2026-05-10"
  - Status: Can complete today's challenge ✅

12:01 AM (May 11):
  - Challenge date: "2026-05-11" (NEW)
  - Current date: "2026-05-11"
  - Status: New challenge available ✅
```

---

## 3. WHERE IS DAILY CHALLENGE OFFERED?

### Primary Location: Home Screen
- **File**: `app/src/main/java/com/nishaantech/mathwiz/ui/home/HomeScreen.kt`
- **Navigation**: `onDailyChallengeClick` callback
- **Route**: `Screen.DailyChallenge.route`

### Navigation Flow:
```
Home Screen
    ↓
    onDailyChallengeClick()
    ↓
DailyChallengeScreen (Main Challenge Hub)
    ├─ Shows today's challenge
    ├─ Shows streak (current & longest)
    ├─ Shows challenge details (10 questions, 100 XP reward)
    ├─ "Start Challenge" button
    ↓
DailyChallengeQuizScreen (Quiz Interface)
    ├─ Shows questions one by one
    ├─ Tracks user answers
    ├─ Calculates score
    ↓
DailyChallengeResultScreen (Results & Review)
    ├─ Shows score, stars, XP earned
    ├─ Shows all questions with answers
    ├─ Updates streak
```

### UI Components:

#### 1. **DailyChallengeScreen** (Main Hub)
- **Location**: `app/src/main/java/com/nishaantech/mathwiz/ui/dailychallenge/DailyChallengeScreen.kt`
- **Shows**:
  - 🔥 Current streak
  - ⭐ Longest streak
  - Challenge card with:
    - 📚 10 questions
    - ⭐ 100 XP reward
  - "Start Challenge" button (if not completed)
  - "Completed" badge (if already completed today)
  - Results summary (if completed)
  - Question review cards (if completed)

#### 2. **DailyChallengeQuizScreen** (Quiz Interface)
- **Location**: `app/src/main/java/com/nishaantech/mathwiz/ui/dailychallenge/DailyChallengeQuizScreen.kt`
- **Shows**:
  - Questions one by one
  - Multiple choice options
  - Progress indicator
  - Navigation buttons

#### 3. **DailyChallengeResultScreen** (Results)
- **Location**: `app/src/main/java/com/nishaantech/mathwiz/ui/dailychallenge/DailyChallengeResultScreen.kt`
- **Shows**:
  - Score percentage
  - Stars earned (0-3)
  - Correct/Wrong count
  - XP earned
  - Motivational message
  - Question review

---

## 4. CHALLENGE GENERATION

### What Questions Are Included?
- **10 random questions** from all subjects
- **Mixed subjects**: Math, English, GK, EVS, Hindi, Computer, Reasoning
- **Randomly shuffled** each day

### Generation Process:
```kotlin
private fun generateChallengeFromChapters(date: String, chapters: List<Chapter>): DailyChallenge? {
    // 1. Collect all questions from all subjects
    val allQuestions = mutableListOf<DailyChallengeQuestionData>()
    
    chapters.forEach { chapter ->
        chapter.sets.forEach { set ->
            set.questions.forEach { question ->
                allQuestions.add(question)
            }
        }
    }
    
    // 2. Shuffle and pick 10 random questions
    val selectedQuestions = allQuestions.shuffled().take(10)
    
    // 3. Shuffle options for each question
    val challengeQuestions = selectedQuestions.map { q ->
        val shuffledOptions = q.options.shuffled()
        DailyChallengeQuestion(
            question = q.question,
            correctAnswer = q.correctAnswer,
            options = shuffledOptions,
            subject = q.subject,
            chapterId = q.chapterId
        )
    }
    
    // 4. Create challenge
    return DailyChallenge(
        id = "challenge_$date",
        date = date,
        questions = challengeQuestions,
        questionCount = 10,
        xpReward = 100
    )
}
```

---

## 5. STREAK SYSTEM

### How Streaks Work:
```kotlin
private suspend fun updateProgress(today: String, score: Int) {
    val currentProgress = getProgress()
    val lastCompletedDate = currentProgress.lastCompletedDate
    val yesterday = LocalDate.now().minusDays(1).format(DATE_FORMATTER)
    
    // Calculate streak
    val newStreak = if (lastCompletedDate == yesterday) {
        currentProgress.currentStreak + 1  // Continue streak
    } else {
        1  // Reset to 1
    }
    
    val longestStreak = maxOf(currentProgress.longestStreak, newStreak)
}
```

### Streak Rules:
- ✅ **Continues** if you complete challenge on consecutive days
- ❌ **Resets to 1** if you miss a day
- 📊 **Longest streak** is tracked separately

### Example:
```
May 10: Complete ✅ → Streak = 1
May 11: Complete ✅ → Streak = 2
May 12: Complete ✅ → Streak = 3
May 13: Miss ❌ → Streak = 0 (resets)
May 14: Complete ✅ → Streak = 1 (starts over)
```

---

## 6. REWARDS & SCORING

### XP Rewards:
- **Base reward**: 100 XP per completed challenge
- **Bonus**: 10 XP per correct answer (tracked separately)
- **Total XP**: 100 + (correct_answers × 10)

### Score Calculation:
```
Score = (Correct Answers / Total Questions) × 100
```

### Star Rating:
- ⭐⭐⭐ (3 stars): Score ≥ 90%
- ⭐⭐ (2 stars): Score ≥ 70%
- ⭐ (1 star): Score ≥ 60%
- ☆ (0 stars): Score < 60%

---

## 7. DATA STORAGE

### Storage Location:
- **Type**: Android DataStore (Encrypted Preferences)
- **File**: `daily_challenge_prefs`
- **Keys**:
  - `DAILY_CHALLENGE_KEY`: Current challenge
  - `DAILY_CHALLENGE_PROGRESS_KEY`: Progress tracking
  - `DAILY_CHALLENGE_STATS_KEY`: Subject-wise stats

### Data Persistence:
- ✅ Challenges persist across app restarts
- ✅ Progress is saved immediately after completion
- ✅ Streak data is maintained

---

## 8. COMPLETION LOGIC

### When Challenge is Completed:
```kotlin
suspend fun completeDailyChallenge(
    score: Int,
    correctAnswers: Int,
    totalQuestions: Int,
    userAnswers: List<String> = emptyList(),
) {
    val challenge = getTodayChallenge() ?: return
    
    // 1. Update questions with user answers
    val updatedQuestions = challenge.questions.mapIndexed { index, question ->
        question.copy(userAnswer = userAnswers.getOrNull(index) ?: "")
    }
    
    // 2. Mark as completed
    val completedChallenge = challenge.copy(
        isCompleted = true,
        score = score,
        correctAnswers = correctAnswers,
        questions = updatedQuestions
    )
    
    // 3. Save challenge
    saveDailyChallenge(completedChallenge)
    
    // 4. Update progress & streak
    updateProgress(today, score)
    
    // 5. Update subject-wise stats
    updateStats(subject, subjectScore)
}
```

### After Completion:
- ✅ Challenge marked as `isCompleted = true`
- ✅ Cannot be retaken today
- ✅ "Completed" badge shown on screen
- ✅ Results and review visible
- ✅ Message: "Come back tomorrow for a new challenge!"

---

## 9. KEY FINDINGS

### ✅ Strengths:
1. **Automatic daily reset** - No manual intervention needed
2. **Persistent storage** - Data survives app restarts
3. **Streak motivation** - Encourages daily engagement
4. **Mixed questions** - Variety from all subjects
5. **Immediate availability** - New challenge ready at 12:01 AM

### ⚠️ Potential Issues:
1. **Timezone dependency** - Uses device's local timezone
2. **No server sync** - Relies on device date/time
3. **Can be exploited** - User can change device time to reset challenge
4. **No grace period** - Exactly at midnight, not a time window

### 🔧 Recommendations:
1. Consider server-side validation for production
2. Add timezone awareness for international users
3. Implement time-based grace period (e.g., 11:59 PM - 12:05 AM)
4. Add server sync for challenge generation (optional)

---

## 10. SUMMARY TABLE

| Aspect | Details |
|--------|---------|
| **Reset Time** | Midnight (00:00) daily |
| **Reset Trigger** | Date change detected by `LocalDate.now()` |
| **Questions** | 10 random mixed questions |
| **XP Reward** | 100 XP base + 10 XP per correct answer |
| **Streak** | Continues if completed on consecutive days |
| **Storage** | Android DataStore (encrypted) |
| **Completion** | Once per day, cannot be retaken |
| **UI Location** | Home Screen → Daily Challenge Hub |
| **Screens** | Challenge Hub → Quiz → Results |
| **11:59 PM** | Can complete today's challenge ✅ |
| **12:01 AM** | New challenge available ✅ |

---

## 11. CODE FILES REFERENCE

| File | Purpose |
|------|---------|
| `DailyChallengeManager.kt` | Core logic for generation, reset, completion |
| `DailyChallenge.kt` | Data models |
| `DailyChallengeScreen.kt` | Main UI hub |
| `DailyChallengeQuizScreen.kt` | Quiz interface |
| `DailyChallengeResultScreen.kt` | Results display |
| `DailyChallengeViewModel.kt` | Screen state management |
| `DailyChallengeQuizViewModel.kt` | Quiz state management |
| `NavGraph.kt` | Navigation setup |

