# Quick Reference - XP System

## At a Glance

### XP Requirements by Level
```
Level 1-5:   0, 50, 125, 225, 350 XP (EASY)
Level 6-10:  500, 675, 875, 1100, 1350 XP (MEDIUM)
Level 11-15: 1625, 1925, 2250, 2600, 2975 XP (HARD)
Level 16-20: 3375, 3800, 4250, 4725, 5225 XP (VERY HARD)
Level 21-25: 5750, 6300, 6875, 7475, 8100 XP (EXTREME)
Level 26+:   8750, 9400, 10050, ... XP (LEGENDARY)
```

### Milestone Badges
```
🏆 Level 5:  Rising Star (350 XP)
🎯 Level 10: Dedicated Learner (1,350 XP)
🌟 Level 15: Knowledge Seeker (2,975 XP)
👑 Level 20: Master Scholar (5,225 XP)
💎 Level 25: Legendary Wizard (8,100 XP)
```

### Time to Reach (1 set/day = 100 XP/day)
```
Level 5:  ~4 days
Level 10: ~2 weeks
Level 15: ~1 month
Level 20: ~2 months
Level 25: ~3 months
Level 30: ~4 months
```

---

## Code Usage

### Get Current Level
```kotlin
val level = playerState.level
// Uses: XpLevelConfig.getLevel(totalXp)
```

### Get XP to Next Level
```kotlin
val xpNeeded = playerState.xpToNextLevel
// Example: 75 XP to Level 13
```

### Get Progress to Next Level (0.0-1.0)
```kotlin
val progress = playerState.progressToNextLevel
// Example: 0.75 = 75% progress to next level
```

### Check if Milestone Level
```kotlin
if (playerState.isMilestoneLevel) {
    val name = playerState.milestoneName  // "Rising Star"
    val emoji = playerState.milestoneEmoji // "🏆"
}
```

### Get XP for Specific Level
```kotlin
val xpForLevel10 = XpLevelConfig.getXpForLevel(10)
// Returns: 1350
```

---

## HomeScreen Display

```
⭐ 1,250 XP    🚀 Level 12    🔥 7-day streak

▓▓▓▓▓░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
75 XP to Level 13
```

---

## Badge Unlock Logic

### Level Badges
```kotlin
if (playerState.level >= 5) {
    // Unlock 🏆 Rising Star
}
if (playerState.level >= 10) {
    // Unlock 🎯 Dedicated Learner
}
// ... and so on
```

### Streak Badges (Independent)
```kotlin
if (playerState.streak >= 3) {
    // Unlock 🔥 Warm Up
}
// Works at any level
```

### Accuracy Badges (Independent)
```kotlin
if (chapterAccuracy >= 90) {
    // Unlock 🎯 Sharp Shooter
}
// Works at any level
```

### Daily Challenge Badges (Independent)
```kotlin
if (dailyChallengesCompleted >= 7) {
    // Unlock 📆 Weekly Champion
}
// Works at any level
```

---

## Files Reference

| File | Purpose |
|------|---------|
| `XpLevelConfig.kt` | XP system configuration |
| `PlayerState.kt` | Player data model |
| `BadgeDefinitions.kt` | Badge definitions |
| `HomeScreen.kt` | UI display |

---

## Key Properties

### PlayerState
```kotlin
val totalXp: Int              // Total XP earned
val level: Int                // Current level (1-25+)
val xpToNextLevel: Int        // XP needed to next level
val progressToNextLevel: Float // Progress 0.0-1.0
val xpInCurrentLevel: Int     // XP earned in current level
val isMilestoneLevel: Boolean // Is this a milestone level?
val milestoneName: String?    // Name of milestone
val milestoneEmoji: String?   // Emoji of milestone
```

---

## Testing Examples

### Test Level Calculation
```kotlin
assertEquals(1, XpLevelConfig.getLevel(0))      // Level 1
assertEquals(2, XpLevelConfig.getLevel(50))     // Level 2
assertEquals(5, XpLevelConfig.getLevel(350))    // Level 5
assertEquals(10, XpLevelConfig.getLevel(1350))  // Level 10
assertEquals(25, XpLevelConfig.getLevel(8100))  // Level 25
```

### Test XP Requirements
```kotlin
assertEquals(0, XpLevelConfig.getXpForLevel(1))
assertEquals(50, XpLevelConfig.getXpForLevel(2))
assertEquals(350, XpLevelConfig.getXpForLevel(5))
assertEquals(1350, XpLevelConfig.getXpForLevel(10))
assertEquals(8100, XpLevelConfig.getXpForLevel(25))
```

### Test Progress
```kotlin
val progress = XpLevelConfig.getProgressToNextLevel(375)
// At 375 XP (Level 5), progress to Level 6 (500 XP)
// Progress = (375 - 350) / (500 - 350) = 25 / 150 = 0.167
assertEquals(0.167f, progress, 0.01f)
```

---

## Difficulty Progression

```
EASY (Levels 1-5)
  Level 1: 0 XP
  Level 2: 50 XP (+50)
  Level 3: 125 XP (+75)
  Level 4: 225 XP (+100)
  Level 5: 350 XP (+125)

MEDIUM (Levels 6-10)
  Level 6: 500 XP (+150)
  Level 7: 675 XP (+175)
  Level 8: 875 XP (+200)
  Level 9: 1,100 XP (+225)
  Level 10: 1,350 XP (+250)

HARD (Levels 11-15)
  Level 11: 1,625 XP (+275)
  Level 12: 1,925 XP (+300)
  Level 13: 2,250 XP (+325)
  Level 14: 2,600 XP (+350)
  Level 15: 2,975 XP (+375)

VERY HARD (Levels 16-20)
  Level 16: 3,375 XP (+400)
  Level 17: 3,800 XP (+425)
  Level 18: 4,250 XP (+450)
  Level 19: 4,725 XP (+475)
  Level 20: 5,225 XP (+500)

EXTREME (Levels 21-25)
  Level 21: 5,750 XP (+525)
  Level 22: 6,300 XP (+550)
  Level 23: 6,875 XP (+575)
  Level 24: 7,475 XP (+600)
  Level 25: 8,100 XP (+625)

LEGENDARY (Levels 26+)
  Level 26: 8,750 XP (+650)
  Level 27: 9,400 XP (+650)
  Level 28: 10,050 XP (+650)
  ...
```

---

## Common Questions

**Q: How much XP per set?**
A: ~100 XP (improvement over personal best)

**Q: How long to reach Level 5?**
A: ~4 days (1 set/day)

**Q: How long to reach Level 25?**
A: ~3 months (1 set/day)

**Q: Can I earn multiple badges at once?**
A: Yes! Level badges, streak badges, accuracy badges, and daily challenge badges are all independent.

**Q: What happens after Level 25?**
A: Levels 26+ continue with 650+ XP per level for endless progression.

**Q: Are badges automatic?**
A: Yes! All badges unlock automatically when conditions are met.

---

**Last Updated**: May 3, 2026
**Status**: ✅ Ready for Use
