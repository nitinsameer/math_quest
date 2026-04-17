# Rewards System - Design Document

## Architecture Overview

```
┌─────────────────────────────────────────────────────────┐
│                    UI Layer                             │
├─────────────────────────────────────────────────────────┤
│  HomeScreen (Modified)                                  │
│  ├─ Top Bar: [Level] [Stars] [Streak]                 │
│  ├─ Hero Section                                        │
│  ├─ Play Button                                         │
│  └─ Bottom Buttons: [Rewards] [Settings]               │
│                                                         │
│  RewardsScreen (New)                                    │
│  ├─ Progress Overview                                   │
│  ├─ Level Milestones Section                           │
│  └─ World Mastery Section                              │
│                                                         │
│  RewardUnlockPopup (New)                               │
│  └─ Celebration animation                              │
└─────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────┐
│                  ViewModel Layer                        │
├─────────────────────────────────────────────────────────┤
│  HomeViewModel (Modified)                               │
│  ├─ totalStars                                          │
│  ├─ earnedRewards                                       │
│  └─ totalRewards                                        │
│                                                         │
│  RewardsViewModel (New)                                 │
│  ├─ levelMilestones                                     │
│  ├─ worldMasteryRewards                                 │
│  ├─ earnedRewards                                       │
│  └─ rewardProgress                                      │
└─────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────┐
│                  Repository Layer                       │
├─────────────────────────────────────────────────────────┤
│  GameRepository (Modified)                              │
│  ├─ checkLevelMilestones()                             │
│  ├─ checkWorldMastery()                                │
│  └─ unlockReward()                                      │
│                                                         │
│  RewardManager (New)                                    │
│  ├─ getLevelMilestones()                               │
│  ├─ getWorldMasteryRewards()                           │
│  ├─ checkRewardUnlock()                                │
│  └─ getRewardProgress()                                │
└─────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────┐
│                  Storage Layer                          │
├─────────────────────────────────────────────────────────┤
│  RewardStorage (New)                                    │
│  ├─ saveReward()                                        │
│  ├─ loadRewards()                                       │
│  ├─ isRewardUnlocked()                                 │
│  └─ getUnlockDate()                                     │
│                                                         │
│  SharedPreferences                                      │
│  └─ rewards_json                                        │
└─────────────────────────────────────────────────────────┘
```

---

## Data Models

### Reward Model
```kotlin
data class Reward(
    val id: String,                    // "level_5", "world_name-island"
    val type: RewardType,              // LEVEL_MILESTONE or WORLD_MASTERY
    val name: String,                  // "Rising Star"
    val description: String,           // "Reached Player Level 5"
    val icon: String,                  // "⭐"
    val triggerValue: Int,             // 5 (for level) or 5 (for stars)
    val isUnlocked: Boolean = false,
    val unlockedDate: Long? = null     // Timestamp
)

enum class RewardType {
    LEVEL_MILESTONE,
    WORLD_MASTERY
}
```

### RewardProgress Model
```kotlin
data class RewardProgress(
    val rewardId: String,
    val currentValue: Int,             // Current level or stars
    val targetValue: Int,              // Target level or stars
    val isUnlocked: Boolean,
    val unlockedDate: Long? = null
)
```

### RewardState (in GameState)
```kotlin
data class GameState(
    // ... existing fields ...
    val unlockedRewards: Set<String> = emptySet(),  // Set of reward IDs
    val rewardUnlockDates: Map<String, Long> = emptyMap()
)
```

---

## Reward Definitions

### Level Milestones (6 total)
```kotlin
val LEVEL_MILESTONES = listOf(
    Reward("level_5", LEVEL_MILESTONE, "Rising Star", "Reached Level 5", "⭐", 5),
    Reward("level_10", LEVEL_MILESTONE, "Bright Scholar", "Reached Level 10", "📚", 10),
    Reward("level_15", LEVEL_MILESTONE, "Word Master", "Reached Level 15", "🎓", 15),
    Reward("level_20", LEVEL_MILESTONE, "Grammar Guru", "Reached Level 20", "🧠", 20),
    Reward("level_25", LEVEL_MILESTONE, "Language Legend", "Reached Level 25", "👑", 25),
    Reward("level_30", LEVEL_MILESTONE, "English Expert", "Reached Level 30", "🏆", 30)
)
```

### World Mastery Rewards (22 total)
```kotlin
val WORLD_MASTERY_REWARDS = listOf(
    Reward("world_name-island", WORLD_MASTERY, "Name Island Master", 
           "Mastered all naming words", "🏝️✨", 5),
    Reward("world_royal-city", WORLD_MASTERY, "Royal City Master", 
           "Mastered all special names", "👑✨", 5),
    // ... 20 more worlds ...
)
```

---

## Reward Unlock Logic

### Level Milestone Check
```
Trigger: When playerLevel increases
Logic:
  1. Get current player level from GameState
  2. Check against LEVEL_MILESTONES
  3. For each milestone:
     - If playerLevel >= triggerValue AND reward not unlocked
     - Call unlockReward(rewardId)
     - Show RewardUnlockPopup
```

### World Mastery Check
```
Trigger: When any level is completed with stars > 0
Logic:
  1. Get world progress from GameState
  2. Check if all levels in world have starsPerLevel > 0
  3. If yes AND reward not unlocked:
     - Call unlockReward(worldRewardId)
     - Show RewardUnlockPopup
```

---

## File Structure

```
app/src/main/java/com/nishaantech/englishquest/
├── model/
│   ├── Reward.kt                    (NEW)
│   └── RewardType.kt                (NEW)
│
├── data/
│   ├── RewardManager.kt             (NEW)
│   ├── RewardStorage.kt             (NEW)
│   └── GameRepository.kt            (MODIFY)
│
├── ui/
│   ├── home/
│   │   ├── HomeScreen.kt            (MODIFY)
│   │   └── HomeViewModel.kt         (MODIFY)
│   │
│   ├── rewards/                     (NEW FOLDER)
│   │   ├── RewardsScreen.kt         (NEW)
│   │   ├── RewardsViewModel.kt      (NEW)
│   │   └── RewardUnlockPopup.kt     (NEW)
│   │
│   └── result/
│       └── ResultScreen.kt          (MODIFY - show popup)
```

---

## Component Details

### HomeScreen Changes
```kotlin
// Top Bar: [Level] [Stars] [Streak]
Row {
    PlayerLevelBadge(level)
    StarChip(totalStars)              // NEW
    StreakChip(streak)
}

// Bottom Buttons: [Rewards] [Settings]
Row {
    RewardsButton(earnedRewards, totalRewards)  // NEW
    SettingsButton()                            // MOVED from top
}
```

### RewardsScreen
```kotlin
Column {
    TopBar(onBack)
    ProgressOverview(earned, total)
    
    LevelMilestonesSection(
        milestones = levelMilestones,
        earned = earnedLevelRewards
    )
    
    WorldMasterySection(
        rewards = worldMasteryRewards,
        earned = earnedWorldRewards
    )
}
```

### RewardUnlockPopup
```kotlin
Dialog {
    Column(horizontalAlignment = Center) {
        Text("🎉 REWARD UNLOCKED! 🎉")
        Text(reward.icon, fontSize = 60.sp)
        Text(reward.name)
        Text(reward.description)
        Button("Claim")
    }
}
```

---

## State Management

### HomeViewModel
```kotlin
class HomeViewModel : ViewModel() {
    val totalStars: StateFlow<Int>
    val earnedRewards: StateFlow<Int>
    val totalRewards: StateFlow<Int> = 28  // 6 + 22
}
```

### RewardsViewModel
```kotlin
class RewardsViewModel : ViewModel() {
    val levelMilestones: StateFlow<List<RewardProgress>>
    val worldMasteryRewards: StateFlow<List<RewardProgress>>
    val totalEarned: StateFlow<Int>
    val totalRewards: StateFlow<Int> = 28
}
```

---

## Persistence

### RewardStorage
```kotlin
class RewardStorage(context: Context) {
    fun saveReward(rewardId: String, unlockedDate: Long)
    fun loadRewards(): Set<String>
    fun isRewardUnlocked(rewardId: String): Boolean
    fun getUnlockDate(rewardId: String): Long?
}
```

### Storage Format (JSON)
```json
{
  "unlockedRewards": ["level_5", "level_10", "world_name-island"],
  "unlockedDates": {
    "level_5": 1705334400000,
    "level_10": 1705420800000,
    "world_name-island": 1705507200000
  }
}
```

---

## Integration Points

### GameRepository.completeLevel()
```kotlin
fun completeLevel(worldId: String, levelIndex: Int, stars: Int) {
    // ... existing logic ...
    
    // NEW: Check for reward unlocks
    rewardManager.checkLevelMilestones(newPlayerLevel)
    rewardManager.checkWorldMastery(worldId, updatedStars)
}
```

### ResultScreen
```kotlin
LaunchedEffect(uiState.reward) {
    if (uiState.reward != null) {
        // Check if new reward was unlocked
        val newReward = rewardManager.getLastUnlockedReward()
        if (newReward != null) {
            showRewardUnlockPopup(newReward)
        }
    }
}
```

---

## Correctness Properties

1. **Reward Uniqueness:** Each reward can only be unlocked once
2. **Unlock Persistence:** Unlocked rewards persist across app sessions
3. **Unlock Ordering:** Level milestones unlock in order (5, 10, 15, 20, 25, 30)
4. **World Mastery:** Only unlocks when ALL levels have 3 stars
5. **Progress Accuracy:** Reward progress always reflects current game state
