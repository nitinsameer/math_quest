# Rewards System - Implementation Tasks

## Overview
This document outlines the implementation tasks for the rewards system feature. Tasks are organized by phase and should be completed sequentially.

## Task Format
- `- [ ]` = Not started
- `- [x]` = Completed
- `- [-]` = In progress
- `- [~]` = Queued
- `*` after checkbox = Optional task

---

## Phase 1: Data Models & Storage

### 1.1 Create Reward Data Models
- [ ] 1.1 Create `app/src/main/java/com/nishaantech/englishquest/model/Reward.kt`
  - [ ] 1.1.1 Define `Reward` data class with fields: id, type, name, description, icon, triggerValue, isUnlocked, unlockedDate
  - [ ] 1.1.2 Define `RewardType` enum with LEVEL_MILESTONE and WORLD_MASTERY
  - [ ] 1.1.3 Define `RewardProgress` data class with fields: rewardId, currentValue, targetValue, isUnlocked, unlockedDate

### 1.2 Create Reward Storage Layer
- [ ] 1.2 Create `app/src/main/java/com/nishaantech/englishquest/data/RewardStorage.kt`
  - [ ] 1.2.1 Implement `saveReward(rewardId: String, unlockedDate: Long)` using SharedPreferences with `commit()`
  - [ ] 1.2.2 Implement `loadRewards(): Set<String>` to load all unlocked reward IDs
  - [ ] 1.2.3 Implement `isRewardUnlocked(rewardId: String): Boolean` to check if reward is unlocked
  - [ ] 1.2.4 Implement `getUnlockDate(rewardId: String): Long?` to retrieve unlock timestamp
  - [ ] 1.2.5 Use JSON serialization for storing reward data

### 1.3 Create Reward Manager
- [ ] 1.3 Create `app/src/main/java/com/nishaantech/englishquest/data/RewardManager.kt`
  - [ ] 1.3.1 Define all 6 level milestone rewards (Levels 5, 10, 15, 20, 25, 30)
  - [ ] 1.3.2 Define all 22 world mastery rewards (one per world)
  - [ ] 1.3.3 Implement `getLevelMilestones(): List<Reward>` to return all level milestone rewards
  - [ ] 1.3.4 Implement `getWorldMasteryRewards(): List<Reward>` to return all world mastery rewards
  - [ ] 1.3.5 Implement `checkLevelMilestones(playerLevel: Int): Reward?` to check and unlock level milestones
  - [ ] 1.3.6 Implement `checkWorldMastery(worldId: String, worldStars: Int): Reward?` to check and unlock world mastery
  - [ ] 1.3.7 Implement `getRewardProgress(playerLevel: Int, worldProgress: Map): List<RewardProgress>` to calculate progress
  - [ ] 1.3.8 Implement `getLastUnlockedReward(): Reward?` to retrieve the most recently unlocked reward

---

## Phase 2: HomeScreen UI Updates

### 2.1 Update HomeScreen Layout
- [x] 2.1 Modify `app/src/main/java/com/nishaantech/englishquest/ui/home/HomeScreen.kt`
  - [x] 2.1.1 Update top bar: Remove Settings button, add Stars chip between Level and Streak
  - [x] 2.1.2 Remove CoinChip from top bar (coins shown in stat cards only)
  - [x] 2.1.3 Remove MusicToggleChip from top bar
  - [x] 2.1.4 Add `StarChip` composable showing total stars earned
  - [x] 2.1.5 Update top bar layout to: [🏅 Level] [⭐ Stars] [🔥 Streak]

### 2.2 Add Bottom Action Buttons
- [x] 2.2 Add bottom action buttons section to HomeScreen
  - [x] 2.2.1 Create `RewardsButton` composable showing 🏆 icon, "Rewards" label, and "X/28 earned" subtitle
  - [x] 2.2.2 Create `SettingsButton` composable showing ⚙️ icon, "Settings" label, and "Sound, Haptics" subtitle
  - [x] 2.2.3 Add Row with 2 equal-width buttons at bottom of HomeScreen
  - [x] 2.2.4 Wire RewardsButton to navigate to RewardsScreen
  - [x] 2.2.5 Wire SettingsButton to navigate to SettingsScreen

### 2.3 Update HomeViewModel
- [x] 2.3 Modify `app/src/main/java/com/nishaantech/englishquest/ui/home/HomeViewModel.kt`
  - [x] 2.3.1 Add `totalStars: StateFlow<Int>` to track total stars earned
  - [x] 2.3.2 Add `earnedRewards: StateFlow<Int>` to track number of earned rewards
  - [x] 2.3.3 Add `totalRewards: StateFlow<Int>` constant = 28
  - [x] 2.3.4 Integrate RewardManager to load reward data on ViewModel initialization
  - [x] 2.3.5 Update UI state to include stars and rewards data

---

## Phase 3: Rewards Screen

### 3.1 Create RewardsScreen
- [x] 3.1 Create `app/src/main/java/com/nishaantech/englishquest/ui/rewards/RewardsScreen.kt`
  - [x] 3.1.1 Create top bar with back button and "Rewards" title
  - [x] 3.1.2 Create progress overview section showing "X/28 Rewards Earned"
  - [x] 3.1.3 Create level milestones section with 6 reward cards
  - [x] 3.1.4 Create world mastery section with 22 reward cards
  - [x] 3.1.5 Each reward card shows: icon, name, description, unlock status, unlock date
  - [x] 3.1.6 Locked rewards shown as "Coming Soon" or grayed out
  - [x] 3.1.7 Implement smooth scrolling for all rewards

### 3.2 Create RewardsViewModel
- [x] 3.2 Create `app/src/main/java/com/nishaantech/englishquest/ui/rewards/RewardsViewModel.kt`
  - [x] 3.2.1 Add `levelMilestones: StateFlow<List<RewardProgress>>` to track level milestone progress
  - [x] 3.2.2 Add `worldMasteryRewards: StateFlow<List<RewardProgress>>` to track world mastery progress
  - [x] 3.2.3 Add `totalEarned: StateFlow<Int>` to track total earned rewards
  - [x] 3.2.4 Add `totalRewards: StateFlow<Int>` constant = 28
  - [x] 3.2.5 Load reward data from RewardManager on initialization
  - [x] 3.2.6 Calculate progress for each reward based on current game state

### 3.3 Create Reward Card Composables
- [x] 3.3 Create reward card UI components
  - [x] 3.3.1 Create `RewardCard` composable for displaying individual rewards
  - [x] 3.3.2 Create `LevelMilestoneCard` composable with level-specific styling
  - [x] 3.3.3 Create `WorldMasteryCard` composable with world-specific styling
  - [x] 3.3.4 Implement locked/unlocked visual states
  - [x] 3.3.5 Show unlock date for earned rewards

---

## Phase 4: Reward Unlock Popup

### 4.1 Create RewardUnlockPopup
- [x] 4.1 Create `app/src/main/java/com/nishaantech/englishquest/ui/rewards/RewardUnlockPopup.kt`
  - [x] 4.1.1 Create celebration popup dialog showing reward icon (large, 60sp)
  - [x] 4.1.2 Display "🎉 REWARD UNLOCKED! 🎉" header
  - [x] 4.1.3 Display reward name and description
  - [x] 4.1.4 Add "Claim" button to dismiss popup
  - [x] 4.1.5 Implement celebratory animation (scale, fade)
  - [x] 4.1.6 Play sound effect when popup appears (if sound enabled)
  - [x] 4.1.7 Trigger haptic feedback when popup appears (if haptics enabled)

---

## Phase 5: Integration with Game Flow

### 5.1 Integrate with GameRepository
- [x] 5.1 Modify `app/src/main/java/com/nishaantech/englishquest/data/GameRepository.kt`
  - [x] 5.1.1 Add RewardManager instance to GameRepository
  - [x] 5.1.2 In `completeLevel()` method, add reward unlock checks after level completion
  - [x] 5.1.3 Call `rewardManager.checkLevelMilestones(newPlayerLevel)` when player level increases
  - [x] 5.1.4 Call `rewardManager.checkWorldMastery(worldId, updatedStars)` when world progress updates
  - [x] 5.1.5 Store newly unlocked reward ID in GameState for UI to display
  - [x] 5.1.6 Ensure reward checks don't block level completion flow (< 100ms)

### 5.2 Update ResultScreen
- [x] 5.2 Modify `app/src/main/java/com/nishaantech/englishquest/ui/result/ResultScreen.kt`
  - [x] 5.2.1 Add logic to check if a reward was unlocked during level completion
  - [x] 5.2.2 Show RewardUnlockPopup if new reward was unlocked
  - [x] 5.2.3 Display popup after result animation completes
  - [x] 5.2.4 Allow user to dismiss popup and continue

### 5.3 Update Navigation
- [x] 5.3 Modify `app/src/main/java/com/nishaantech/englishquest/navigation/NavGraph.kt`
  - [x] 5.3.1 Add RewardsScreen route to navigation graph
  - [x] 5.3.2 Add navigation from HomeScreen to RewardsScreen
  - [x] 5.3.3 Add back navigation from RewardsScreen to HomeScreen
  - [x] 5.3.4 Ensure navigation state is preserved correctly

---

## Phase 6: Testing & Verification

### 6.1 Unit Tests
- [ ]* 6.1 Create unit tests for RewardManager
  - [ ]* 6.1.1 Test level milestone unlock logic
  - [ ]* 6.1.2 Test world mastery unlock logic
  - [ ]* 6.1.3 Test reward progress calculation
  - [ ]* 6.1.4 Test reward persistence

### 6.2 Integration Tests
- [ ]* 6.2 Create integration tests for reward flow
  - [ ]* 6.2.1 Test complete level → check rewards → show popup flow
  - [ ]* 6.2.2 Test reward persistence across app restarts
  - [ ]* 6.2.3 Test RewardsScreen displays correct data

### 6.3 Manual Testing
- [ ] 6.3 Manual testing checklist
  - [ ] 6.3.1 Verify level milestones unlock at correct levels (5, 10, 15, 20, 25, 30)
  - [ ] 6.3.2 Verify world mastery unlocks when all levels have 3 stars
  - [ ] 6.3.3 Verify reward popup appears on unlock
  - [ ] 6.3.4 Verify rewards persist after app restart
  - [ ] 6.3.5 Verify RewardsScreen displays all earned and locked rewards
  - [ ] 6.3.6 Verify HomeScreen shows correct earned/total rewards count
  - [ ] 6.3.7 Verify sound plays on reward unlock (if enabled)
  - [ ] 6.3.8 Verify haptic feedback triggers on reward unlock (if enabled)
  - [ ] 6.3.9 Verify no performance issues (reward checks < 100ms)
  - [ ] 6.3.10 Verify UI layout matches design spec

---

## Correctness Properties

These properties must be verified during implementation:

1. **Reward Uniqueness:** Each reward can only be unlocked once
   - Property: `isRewardUnlocked(rewardId) == true` → subsequent unlock attempts have no effect

2. **Unlock Persistence:** Unlocked rewards persist across app sessions
   - Property: After unlocking reward X and restarting app → `isRewardUnlocked(X) == true`

3. **Unlock Ordering:** Level milestones unlock in order (5, 10, 15, 20, 25, 30)
   - Property: Cannot unlock level 10 milestone before level 5 milestone

4. **World Mastery Requirement:** Only unlocks when ALL levels have 3 stars
   - Property: `checkWorldMastery(worldId)` returns reward only if all levels in world have starsPerLevel == 3

5. **Progress Accuracy:** Reward progress always reflects current game state
   - Property: `getRewardProgress()` matches actual player level and world completion status

---

## Dependencies

- Requires: GameRepository, GameState, GameStateStorage
- Requires: SoundManager, HapticManager (for notifications)
- Requires: Navigation setup in NavGraph

## Notes

- All SharedPreferences operations use `commit()` for synchronous writes
- Reward checks should be non-blocking (< 100ms)
- Reward unlock popup should not interrupt gameplay
- All reward data is hardcoded (not loaded from JSON)
- Total rewards: 28 (6 level milestones + 22 world mastery)
