# Adaptive Difficulty System

## Overview
The adaptive difficulty system automatically adjusts quiz difficulty based on player performance, helping users focus on areas that need improvement.

## How It Works

### 1. Accuracy Tracking
- **Per Chapter**: Tracks correct answers and total questions for each chapter
- **Real-time Updates**: Updates after every quiz completion
- **Persistent Storage**: Saved in PlayerState for long-term tracking

### 2. Difficulty Recommendation Rules

```
IF accuracy < 50% → BEGINNER level
IF accuracy 50-80% → INTERMEDIATE level  
IF accuracy > 80% → PRO level
```

### 3. Weak Topic Prioritization

```
IF weak topic exists (accuracy < 50%) → Prioritize that topic
ELSE → Continue normal flow
```

## Implementation Details

### Data Models

#### ChapterAccuracy
```kotlin
data class ChapterAccuracy(
    val totalCorrect: Int = 0,
    val totalQuestions: Int = 0,
    val lastScore: Int = 0
) {
    val accuracyPercentage: Int
    val recommendedLevel: String
    val isWeakTopic: Boolean
}
```

#### PlayerState (Updated)
```kotlin
data class PlayerState(
    // ... existing fields ...
    val chapterAccuracy: Map<String, ChapterAccuracy> = emptyMap()
) {
    fun getRecommendedLevel(chapterId: String): String
    fun getWeakTopics(): List<Pair<String, Int>>
    fun shouldPrioritizeChapter(chapterId: String): Boolean
}
```

### Core Components

#### 1. AdaptiveDifficultyManager
Central manager for all adaptive difficulty logic:
- `getRecommendedLevel()` - Get recommended difficulty for a chapter
- `getWeakTopics()` - Get list of chapters needing practice
- `shouldPrioritizeChapter()` - Check if chapter should be prioritized
- `getNextRecommendedChapter()` - Get next chapter to practice
- `getDifficultyBadge()` - Get UI badge for difficulty level
- `getPerformanceMessage()` - Get encouraging message based on performance

#### 2. AdaptiveDifficultyCard (UI Component)
Displays player performance and recommendations:
- Shows accuracy percentage with color coding
- Displays correct/total questions
- Shows last quiz score
- Recommends difficulty level
- Highlights weak topics with priority indicator
- Provides encouraging performance message

#### 3. WeakTopicsCard (UI Component)
Home screen card showing topics needing practice:
- Lists up to 3 weak topics
- Shows accuracy for each topic
- Clickable to navigate to chapter
- Only appears when weak topics exist

## Usage Examples

### In ChapterDetailScreen
```kotlin
// Show adaptive difficulty recommendation
AdaptiveDifficultyCard(
    playerState = playerState,
    chapterId = chapterId
)
```

### In HomeScreen
```kotlin
// Show weak topics that need practice
WeakTopicsCard(
    playerState = playerState,
    allChapters = chapters,
    onChapterClick = { chapterId -> 
        // Navigate to chapter
    }
)
```

### In ViewModel
```kotlin
// Get recommended level for quiz selection
val recommendedLevel = AdaptiveDifficultyManager.getRecommendedLevel(
    playerState = playerState,
    chapterId = chapterId
)

// Check if chapter should be prioritized
val isPriority = AdaptiveDifficultyManager.shouldPrioritizeChapter(
    playerState = playerState,
    chapterId = chapterId
)
```

## User Experience Flow

### First Time User
1. No accuracy data exists
2. System recommends BEGINNER level
3. User completes quiz
4. Accuracy is tracked and stored

### Returning User
1. System checks chapter accuracy
2. Recommends appropriate difficulty level
3. Shows weak topics on home screen
4. User can focus on areas needing improvement

### Progression
1. User practices weak topics
2. Accuracy improves over time
3. System automatically recommends higher difficulty
4. User advances through BEGINNER → INTERMEDIATE → PRO

## Visual Indicators

### Accuracy Colors
- **Red (< 50%)**: Needs practice
- **Yellow (50-80%)**: Making progress
- **Green (> 80%)**: Mastered

### Difficulty Badges
- **🟢 BEGINNER**: For accuracy < 50%
- **🟡 INTERMEDIATE**: For accuracy 50-80%
- **🔴 PRO**: For accuracy > 80%

### Priority Indicators
- **⚠️ Priority topic**: Shows for weak topics (< 50% accuracy)

## Performance Messages

Based on accuracy percentage:
- **< 30%**: "Keep practicing! You'll improve with time."
- **30-50%**: "Good effort! Try reviewing the basics."
- **50-70%**: "Nice work! You're making progress."
- **70-85%**: "Great job! You're doing well."
- **> 85%**: "Excellent! You've mastered this topic!"

## Benefits

### For Students
- **Personalized Learning**: Difficulty adjusts to their level
- **Focus on Weaknesses**: Highlights areas needing improvement
- **Motivation**: Encouraging messages and visible progress
- **Efficient Practice**: Spend time where it matters most

### For Teachers/Parents
- **Progress Tracking**: See which topics need attention
- **Data-Driven**: Decisions based on actual performance
- **Automatic Adaptation**: No manual difficulty selection needed

## Future Enhancements

### Potential Additions
1. **Time-based Decay**: Reduce accuracy over time if not practiced
2. **Spaced Repetition**: Suggest review of mastered topics periodically
3. **Learning Curves**: Track improvement rate over time
4. **Comparative Analytics**: Compare with peer performance
5. **Custom Goals**: Set target accuracy for each chapter
6. **Adaptive Question Selection**: Select questions based on difficulty within a level

## Technical Notes

### Data Persistence
- Stored in PlayerState using Kotlin Serialization
- Automatically saved after each quiz
- Survives app restarts

### Performance
- Calculations are lightweight (simple percentage math)
- No network calls required
- Instant recommendations

### Compatibility
- Works with existing quiz system
- No breaking changes to current data models
- Backward compatible (missing accuracy data defaults to BEGINNER)

## Testing Scenarios

### Test Case 1: New User
- **Given**: No accuracy data
- **When**: User starts first quiz
- **Then**: System recommends BEGINNER

### Test Case 2: Low Performance
- **Given**: User has 40% accuracy
- **When**: User views chapter
- **Then**: System recommends BEGINNER and marks as priority

### Test Case 3: Medium Performance
- **Given**: User has 65% accuracy
- **When**: User views chapter
- **Then**: System recommends INTERMEDIATE

### Test Case 4: High Performance
- **Given**: User has 90% accuracy
- **When**: User views chapter
- **Then**: System recommends PRO

### Test Case 5: Multiple Weak Topics
- **Given**: User has 3 chapters with < 50% accuracy
- **When**: User views home screen
- **Then**: WeakTopicsCard shows all 3 topics sorted by accuracy

## Integration Checklist

- [x] Create ChapterAccuracy data class
- [x] Update PlayerState with chapterAccuracy field
- [x] Implement AdaptiveDifficultyManager
- [x] Create AdaptiveDifficultyCard UI component
- [x] Create WeakTopicsCard UI component
- [ ] Integrate AdaptiveDifficultyCard in ChapterDetailScreen
- [ ] Integrate WeakTopicsCard in HomeScreen
- [ ] Update QuizViewModel to use recommended levels
- [ ] Add unit tests for AdaptiveDifficultyManager
- [ ] Add UI tests for adaptive components
- [ ] Update user documentation

## Files Created/Modified

### New Files
1. `AdaptiveDifficultyManager.kt` - Core logic
2. `AdaptiveDifficultyCard.kt` - Chapter detail UI
3. `WeakTopicsCard.kt` - Home screen UI
4. `ADAPTIVE_DIFFICULTY_SYSTEM.md` - This documentation

### Modified Files
1. `PlayerState.kt` - Added chapterAccuracy field and helper methods
2. `ChapterAccuracy.kt` - New data class (appended to PlayerState.kt)

### Files to Integrate
1. `ChapterDetailScreen.kt` - Add AdaptiveDifficultyCard
2. `HomeScreen.kt` - Add WeakTopicsCard
3. `QuizViewModel.kt` - Use recommended levels (optional)
