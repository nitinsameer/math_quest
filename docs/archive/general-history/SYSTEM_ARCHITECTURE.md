# 🏗️ Adaptive Learning System Architecture

## System Overview

```
┌─────────────────────────────────────────────────────────────────┐
│                    ADAPTIVE LEARNING SYSTEM                      │
├─────────────────────────────────────────────────────────────────┤
│                                                                  │
│  ┌──────────────────────┐      ┌──────────────────────┐        │
│  │  Adaptive Difficulty │      │  Weak Area Detection │        │
│  │                      │      │                      │        │
│  │  < 50% → BEGINNER    │      │  < 60% → MARK WEAK   │        │
│  │  50-80% → INTER      │      │  > 70% → REMOVE      │        │
│  │  > 80% → PRO         │      │                      │        │
│  └──────────────────────┘      └──────────────────────┘        │
│            ↓                              ↓                     │
│  ┌────────────────────────────────────────────────────┐        │
│  │         AdaptiveDifficultyManager                  │        │
│  │  - getRecommendedLevel()                           │        │
│  │  - getWeakTopics()                                 │        │
│  │  - shouldPrioritizeChapter()                       │        │
│  │  - hasImproved()                                   │        │
│  │  - getWeakAreaStatus()                             │        │
│  └────────────────────────────────────────────────────┘        │
│            ↓                              ↓                     │
│  ┌──────────────────────┐      ┌──────────────────────┐        │
│  │ AdaptiveDifficultyCard│      │   WeakTopicsCard     │        │
│  │  (Chapter Detail)     │      │   (Home Screen)      │        │
│  └──────────────────────┘      └──────────────────────┘        │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘
```

## Data Flow Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         USER INTERACTION                         │
└─────────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│                         QUIZ COMPLETION                          │
│  User completes quiz → QuizViewModel → PlayerRepository         │
└─────────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│                      PLAYERSTATE UPDATE                          │
│                                                                  │
│  withSetCompleted(chapterId, setIndex, score, correct)          │
│                                                                  │
│  ┌────────────────────────────────────────────────────────┐    │
│  │  1. Update totalCorrect += correct                     │    │
│  │  2. Update totalQuestions += 10                        │    │
│  │  3. Update lastScore = score                           │    │
│  │  4. Update totalAttempts += 1                          │    │
│  │  5. Calculate newAccuracy = (correct/total) * 100      │    │
│  │                                                         │    │
│  │  6. Apply Weak Area Detection:                         │    │
│  │     IF newAccuracy < 60% AND total >= 10               │    │
│  │       → markedAsWeak = true                            │    │
│  │     IF newAccuracy > 70%                               │    │
│  │       → markedAsWeak = false                           │    │
│  │     ELSE                                               │    │
│  │       → keep current status                            │    │
│  └────────────────────────────────────────────────────────┘    │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│                      CHAPTERACCURACY STATE                       │
│                                                                  │
│  ChapterAccuracy(                                               │
│    totalCorrect: Int,                                           │
│    totalQuestions: Int,                                         │
│    lastScore: Int,                                              │
│    totalAttempts: Int,                                          │
│    markedAsWeak: Boolean                                        │
│  )                                                              │
│                                                                  │
│  Calculated Properties:                                         │
│  - accuracyPercentage: Int                                      │
│  - recommendedLevel: String                                     │
│  - shouldBeMarkedWeak: Boolean                                  │
│  - shouldBeRemovedFromWeak: Boolean                             │
│  - isWeakTopic: Boolean                                         │
│  - statusMessage: String                                        │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│                      UI COMPONENT UPDATES                        │
│                                                                  │
│  ┌──────────────────────┐      ┌──────────────────────┐        │
│  │   Home Screen        │      │  Chapter Detail      │        │
│  │                      │      │                      │        │
│  │  WeakTopicsCard      │      │  AdaptiveDifficulty  │        │
│  │  - Shows if weak     │      │  Card                │        │
│  │    topics exist      │      │  - Shows performance │        │
│  │  - Lists up to 3     │      │  - Shows recommended │        │
│  │  - Sorted by accuracy│      │    level             │        │
│  │  - Clickable         │      │  - Shows status      │        │
│  └──────────────────────┘      └──────────────────────┘        │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘
```

## State Machine Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                    WEAK AREA STATE MACHINE                       │
└─────────────────────────────────────────────────────────────────┘

                    [START: No Data]
                           │
                           │ Complete quiz
                           ↓
                  ┌─────────────────┐
                  │ < 10 questions  │
                  │ INSUFFICIENT    │
                  │ DATA            │
                  └─────────────────┘
                           │
                           │ Reach 10 questions
                           ↓
                  ┌─────────────────┐
                  │ Check accuracy  │
                  └─────────────────┘
                           │
        ┌──────────────────┼──────────────────┐
        │                  │                  │
        ↓                  ↓                  ↓
  < 60%              60-70%              > 70%
        │                  │                  │
        ↓                  ↓                  ↓
┌──────────────┐  ┌──────────────┐  ┌──────────────┐
│   ⚠️ WEAK    │  │ 📈 IMPROVING │  │  ✅ GOOD     │
│              │  │              │  │              │
│ markedAsWeak │  │ markedAsWeak │  │ markedAsWeak │
│   = true     │  │   = true     │  │   = false    │
│              │  │              │  │              │
│ Show in weak │  │ Show in weak │  │ Not in weak  │
│ topics list  │  │ topics list  │  │ topics list  │
└──────────────┘  └──────────────┘  └──────────────┘
        │                  │                  │
        │                  │                  │
        │  Practice more   │  Practice more   │
        │  Improve > 60%   │  Improve > 70%   │
        │                  │                  │
        └────────►─────────┴────────►─────────┤
                                              │
                                              ↓
                                    ┌──────────────────┐
                                    │  🎉 CELEBRATION  │
                                    │  Removed from    │
                                    │  weak list!      │
                                    └──────────────────┘
                                              │
                                              │ Continue practice
                                              │ Reach > 85%
                                              ↓
                                    ┌──────────────────┐
                                    │  🌟 MASTERED     │
                                    │  Excellent!      │
                                    └──────────────────┘
```

## Component Interaction Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                      COMPONENT INTERACTIONS                      │
└─────────────────────────────────────────────────────────────────┘

┌──────────────┐
│ QuizViewModel│
└──────┬───────┘
       │ completeSet()
       ↓
┌──────────────────┐
│ PlayerRepository │
└──────┬───────────┘
       │ updatePlayerState()
       ↓
┌──────────────────────────────────────────────────────────┐
│ PlayerState                                              │
│                                                          │
│  withSetCompleted() {                                    │
│    // Update accuracy                                    │
│    // Apply weak area detection                          │
│    // Return new state                                   │
│  }                                                       │
└──────┬───────────────────────────────────────────────────┘
       │ State updated
       ↓
┌──────────────────────────────────────────────────────────┐
│ AdaptiveDifficultyManager (Static Methods)              │
│                                                          │
│  getRecommendedLevel(playerState, chapterId)            │
│  getWeakTopics(playerState)                             │
│  shouldPrioritizeChapter(playerState, chapterId)        │
│  hasImproved(playerState, chapterId)                    │
│  getWeakAreaStatus(playerState, chapterId)              │
│  getDetailedStatusMessage(playerState, chapterId)       │
└──────┬───────────────────────────────────────────────────┘
       │ Query methods
       ↓
┌──────────────────────────────────────────────────────────┐
│ UI Components                                            │
│                                                          │
│  ┌────────────────────┐    ┌────────────────────┐      │
│  │ WeakTopicsCard     │    │ AdaptiveDifficulty │      │
│  │                    │    │ Card               │      │
│  │ @Composable        │    │                    │      │
│  │ fun WeakTopicsCard(│    │ @Composable        │      │
│  │   playerState,     │    │ fun Adaptive...    │      │
│  │   allChapters,     │    │   playerState,     │      │
│  │   onChapterClick   │    │   chapterId        │      │
│  │ )                  │    │ )                  │      │
│  └────────────────────┘    └────────────────────┘      │
│           │                         │                   │
│           │ Calls Manager           │ Calls Manager    │
│           ↓                         ↓                   │
│  AdaptiveDifficultyManager.getWeakTopics()             │
│  AdaptiveDifficultyManager.getRecommendedLevel()       │
│                                                          │
└──────────────────────────────────────────────────────────┘
```

## Threshold Decision Tree

```
                    [Quiz Completed]
                           │
                           ↓
                  [Calculate Accuracy]
                           │
                           ↓
              ┌────────────┴────────────┐
              │                         │
         < 10 questions            >= 10 questions
              │                         │
              ↓                         ↓
      [No Status Yet]          [Check Accuracy %]
                                        │
                    ┌───────────────────┼───────────────────┐
                    │                   │                   │
                < 60%              60-70%               > 70%
                    │                   │                   │
                    ↓                   ↓                   ↓
            ┌──────────────┐    ┌──────────────┐   ┌──────────────┐
            │ MARK AS WEAK │    │  IMPROVING   │   │ REMOVE FROM  │
            │              │    │              │   │  WEAK LIST   │
            │ markedAsWeak │    │ markedAsWeak │   │              │
            │   = true     │    │   = true     │   │ markedAsWeak │
            │              │    │              │   │   = false    │
            │ Show ⚠️      │    │ Show 📈      │   │              │
            │ Priority     │    │ Keep in list │   │ Show 🎉      │
            │              │    │              │   │ Celebration  │
            └──────────────┘    └──────────────┘   └──────────────┘
                    │                   │                   │
                    └───────────────────┴───────────────────┘
                                        │
                                        ↓
                              [Update PlayerState]
                                        │
                                        ↓
                                [Save to Storage]
                                        │
                                        ↓
                                 [UI Updates]
```

## Class Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                         CLASS STRUCTURE                          │
└─────────────────────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────────────┐
│ PlayerState                                              │
├──────────────────────────────────────────────────────────┤
│ + playerName: String                                     │
│ + totalXp: Int                                           │
│ + totalCorrect: Int                                      │
│ + totalQuestions: Int                                    │
│ + chapterProgress: Map<String, List<SetProgress>>        │
│ + chapterAccuracy: Map<String, ChapterAccuracy>  ← NEW  │
├──────────────────────────────────────────────────────────┤
│ + withSetCompleted(...)                                  │
│ + getRecommendedLevel(chapterId): String                 │
│ + getWeakTopics(): List<Pair<String, Int>>               │
│ + shouldPrioritizeChapter(chapterId): Boolean            │
└──────────────────────────────────────────────────────────┘
                           │
                           │ contains
                           ↓
┌──────────────────────────────────────────────────────────┐
│ ChapterAccuracy                                  ← NEW   │
├──────────────────────────────────────────────────────────┤
│ + totalCorrect: Int                                      │
│ + totalQuestions: Int                                    │
│ + lastScore: Int                                         │
│ + totalAttempts: Int                                     │
│ + markedAsWeak: Boolean                                  │
├──────────────────────────────────────────────────────────┤
│ + accuracyPercentage: Int (calculated)                   │
│ + recommendedLevel: String (calculated)                  │
│ + shouldBeMarkedWeak: Boolean (calculated)               │
│ + shouldBeRemovedFromWeak: Boolean (calculated)          │
│ + isWeakTopic: Boolean (calculated)                      │
│ + statusMessage: String (calculated)                     │
└──────────────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────────────┐
│ AdaptiveDifficultyManager (object)               ← NEW   │
├──────────────────────────────────────────────────────────┤
│ Static Methods:                                          │
│ + getRecommendedLevel(state, id): QuizLevel              │
│ + getRecommendedLevelString(state, id): String           │
│ + getWeakTopics(state): List<Pair<String, Int>>          │
│ + shouldPrioritizeChapter(state, id): Boolean            │
│ + hasImproved(state, id): Boolean                        │
│ + getWeakAreaStatus(state, id): WeakAreaStatus           │
│ + getNextRecommendedChapter(state, ids): String?         │
│ + getDifficultyBadge(state, id): String                  │
│ + getAccuracyColor(accuracy): Long                       │
│ + getPerformanceMessage(accuracy): String                │
│ + getDetailedStatusMessage(state, id): String            │
└──────────────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────────────┐
│ WeakAreaStatus (enum)                            ← NEW   │
├──────────────────────────────────────────────────────────┤
│ INSUFFICIENT_DATA                                        │
│ WEAK                                                     │
│ IMPROVING                                                │
│ GOOD                                                     │
│ MASTERED                                                 │
└──────────────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────────────┐
│ @Composable WeakTopicsCard                       ← NEW   │
├──────────────────────────────────────────────────────────┤
│ Parameters:                                              │
│ - playerState: PlayerState                               │
│ - allChapters: List<Chapter>                             │
│ - onChapterClick: (String) -> Unit                       │
│ - modifier: Modifier                                     │
└──────────────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────────────┐
│ @Composable AdaptiveDifficultyCard               ← NEW   │
├──────────────────────────────────────────────────────────┤
│ Parameters:                                              │
│ - playerState: PlayerState                               │
│ - chapterId: String                                      │
│ - modifier: Modifier                                     │
└──────────────────────────────────────────────────────────┘
```

## File Structure

```
app/src/main/java/com/nishaantech/mathwiz/
│
├── data/
│   ├── model/
│   │   ├── PlayerState.kt                    [MODIFIED]
│   │   │   ├── PlayerState data class
│   │   │   └── ChapterAccuracy data class    [NEW]
│   │   │
│   │   └── ... (other models)
│   │
│   └── AdaptiveDifficultyManager.kt          [NEW]
│       ├── getRecommendedLevel()
│       ├── getWeakTopics()
│       ├── shouldPrioritizeChapter()
│       ├── hasImproved()
│       ├── getWeakAreaStatus()
│       └── ... (other methods)
│
└── ui/
    ├── home/
    │   └── WeakTopicsCard.kt                 [NEW]
    │       └── @Composable WeakTopicsCard()
    │
    └── chapterdetail/
        └── AdaptiveDifficultyCard.kt         [NEW]
            └── @Composable AdaptiveDifficultyCard()

Documentation/
├── ADAPTIVE_DIFFICULTY_SYSTEM.md             [NEW]
├── WEAK_AREA_DETECTION.md                    [NEW]
├── WEAK_AREA_DETECTION_SUMMARY.md            [NEW]
├── IMPLEMENTATION_COMPLETE.md                [NEW]
└── SYSTEM_ARCHITECTURE.md                    [NEW - this file]
```

## Summary

This architecture provides:
- ✅ Automatic weak area detection
- ✅ Real-time accuracy tracking
- ✅ Adaptive difficulty recommendations
- ✅ User-friendly UI components
- ✅ Comprehensive state management
- ✅ Clear separation of concerns
- ✅ Extensible design for future features
