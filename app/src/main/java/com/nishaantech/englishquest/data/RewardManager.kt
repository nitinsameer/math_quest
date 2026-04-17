package com.nishaantech.englishquest.data

import com.nishaantech.englishquest.model.Reward
import com.nishaantech.englishquest.model.RewardProgress
import com.nishaantech.englishquest.model.RewardType

/**
 * Manages reward definitions, unlock logic, and progress tracking.
 * Handles both level milestone rewards and world mastery rewards.
 */
class RewardManager(private val rewardStorage: RewardStorage) {

    private var lastUnlockedReward: Reward? = null

    /**
     * Gets all level milestone rewards (6 total).
     * These are unlocked when the player reaches specific levels.
     */
    fun getLevelMilestones(): List<Reward> {
        return LEVEL_MILESTONES.map { reward ->
            reward.copy(
                isUnlocked = rewardStorage.isRewardUnlocked(reward.id),
                unlockedDate = rewardStorage.getUnlockDate(reward.id)
            )
        }
    }

    /**
     * Gets all world mastery rewards (22 total).
     * These are unlocked when the player completes all levels in a world with 3 stars each.
     */
    fun getWorldMasteryRewards(): List<Reward> {
        return WORLD_MASTERY_REWARDS.map { reward ->
            reward.copy(
                isUnlocked = rewardStorage.isRewardUnlocked(reward.id),
                unlockedDate = rewardStorage.getUnlockDate(reward.id)
            )
        }
    }

    /**
     * Checks if the player has unlocked any new level milestone rewards.
     * Should be called whenever the player level increases.
     *
     * @param playerLevel The current player level
     * @return The newly unlocked reward, or null if no new reward was unlocked
     */
    fun checkLevelMilestones(playerLevel: Int): Reward? {
        val milestone = LEVEL_MILESTONES.find { it.triggerValue == playerLevel }
            ?: return null

        if (rewardStorage.isRewardUnlocked(milestone.id)) {
            return null  // Already unlocked
        }

        // Unlock the reward
        val unlockedDate = System.currentTimeMillis()
        rewardStorage.saveReward(milestone.id, unlockedDate)

        val unlockedReward = milestone.copy(
            isUnlocked = true,
            unlockedDate = unlockedDate
        )
        lastUnlockedReward = unlockedReward
        return unlockedReward
    }

    /**
     * Checks if the player has unlocked a world completion reward.
     * Should be called whenever a level is completed or stars are updated.
     *
     * @param worldId The ID of the world (e.g., "name-island", "royal-city")
     * @param allLevelsCompleted Whether all levels in the world have been completed (stars > 0)
     * @return The newly unlocked reward, or null if no new reward was unlocked
     */
    fun checkWorldMastery(worldId: String, allLevelsCompleted: Boolean): Reward? {
        if (!allLevelsCompleted) {
            return null  // Not all levels have been completed yet
        }

        val reward = WORLD_MASTERY_REWARDS.find { it.id == "world_$worldId" }
            ?: return null

        if (rewardStorage.isRewardUnlocked(reward.id)) {
            return null  // Already unlocked
        }

        // Unlock the reward
        val unlockedDate = System.currentTimeMillis()
        rewardStorage.saveReward(reward.id, unlockedDate)

        val unlockedReward = reward.copy(
            isUnlocked = true,
            unlockedDate = unlockedDate
        )
        lastUnlockedReward = unlockedReward
        return unlockedReward
    }

    /**
     * Gets the progress towards unlocking each reward.
     *
     * @param playerLevel The current player level
     * @param worldProgress Map of world IDs to their completion status (all levels have 3 stars)
     * @return List of RewardProgress for all rewards
     */
    fun getRewardProgress(
        playerLevel: Int,
        worldProgress: Map<String, Boolean>
    ): List<RewardProgress> {
        val progress = mutableListOf<RewardProgress>()

        // Level milestone progress
        LEVEL_MILESTONES.forEach { reward ->
            progress.add(
                RewardProgress(
                    rewardId = reward.id,
                    currentValue = playerLevel,
                    targetValue = reward.triggerValue,
                    isUnlocked = rewardStorage.isRewardUnlocked(reward.id),
                    unlockedDate = rewardStorage.getUnlockDate(reward.id)
                )
            )
        }

        // World mastery progress
        WORLD_MASTERY_REWARDS.forEach { reward ->
            val worldId = reward.id.removePrefix("world_")
            val isComplete = worldProgress[worldId] ?: false
            progress.add(
                RewardProgress(
                    rewardId = reward.id,
                    currentValue = if (isComplete) 1 else 0,
                    targetValue = 1,
                    isUnlocked = rewardStorage.isRewardUnlocked(reward.id),
                    unlockedDate = rewardStorage.getUnlockDate(reward.id)
                )
            )
        }

        return progress
    }

    /**
     * Gets the most recently unlocked reward.
     * Useful for displaying the unlock popup after level completion.
     *
     * @return The last unlocked reward, or null if none
     */
    fun getLastUnlockedReward(): Reward? {
        return lastUnlockedReward
    }

    /**
     * Clears the last unlocked reward (should be called after displaying the popup).
     */
    fun clearLastUnlockedReward() {
        lastUnlockedReward = null
    }

    /**
     * Gets the total number of unlocked rewards.
     */
    fun getTotalUnlockedRewards(): Int {
        return rewardStorage.loadRewards().size
    }

    /**
     * Gets the total number of available rewards (always 28).
     */
    fun getTotalRewards(): Int = TOTAL_REWARDS

    companion object {
        const val TOTAL_REWARDS = 28  // 6 level milestones + 22 world mastery

        // ── Level Milestone Rewards (6 total) ────────────────────────────────

        private val LEVEL_MILESTONES = listOf(
            Reward(
                id = "level_5",
                type = RewardType.LEVEL_MILESTONE,
                name = "Rising Star",
                description = "Reached Level 5",
                icon = "⭐",
                triggerValue = 5
            ),
            Reward(
                id = "level_10",
                type = RewardType.LEVEL_MILESTONE,
                name = "Bright Scholar",
                description = "Reached Level 10",
                icon = "📚",
                triggerValue = 10
            ),
            Reward(
                id = "level_15",
                type = RewardType.LEVEL_MILESTONE,
                name = "Word Master",
                description = "Reached Level 15",
                icon = "🎓",
                triggerValue = 15
            ),
            Reward(
                id = "level_20",
                type = RewardType.LEVEL_MILESTONE,
                name = "Grammar Guru",
                description = "Reached Level 20",
                icon = "🧠",
                triggerValue = 20
            ),
            Reward(
                id = "level_25",
                type = RewardType.LEVEL_MILESTONE,
                name = "Language Legend",
                description = "Reached Level 25",
                icon = "👑",
                triggerValue = 25
            ),
            Reward(
                id = "level_30",
                type = RewardType.LEVEL_MILESTONE,
                name = "English Expert",
                description = "Reached Level 30",
                icon = "🏆",
                triggerValue = 30
            )
        )

        // ── World Mastery Rewards (22 total) ─────────────────────────────────

        private val WORLD_MASTERY_REWARDS = listOf(
            Reward(
                id = "world_name-island",
                type = RewardType.WORLD_MASTERY,
                name = "Name Island Master",
                description = "Completed all levels in Name Island",
                icon = "🏝️✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_royal-city",
                type = RewardType.WORLD_MASTERY,
                name = "Royal City Master",
                description = "Completed all levels in Royal City",
                icon = "👑✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_action-arena",
                type = RewardType.WORLD_MASTERY,
                name = "Action Arena Master",
                description = "Completed all levels in Action Arena",
                icon = "⚡✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_color-kingdom",
                type = RewardType.WORLD_MASTERY,
                name = "Color Kingdom Master",
                description = "Completed all levels in Color Kingdom",
                icon = "🎨✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_position-planet",
                type = RewardType.WORLD_MASTERY,
                name = "Position Planet Master",
                description = "Completed all levels in Position Planet",
                icon = "🧭✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_bridge-builder-bay",
                type = RewardType.WORLD_MASTERY,
                name = "Bridge Builder Bay Master",
                description = "Completed all levels in Bridge Builder Bay",
                icon = "🔗✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_opposite-world",
                type = RewardType.WORLD_MASTERY,
                name = "Opposite World Master",
                description = "Completed all levels in Opposite World",
                icon = "⚔️✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_twin-town",
                type = RewardType.WORLD_MASTERY,
                name = "Twin Town Master",
                description = "Completed all levels in Twin Town",
                icon = "🔁✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_number-forest",
                type = RewardType.WORLD_MASTERY,
                name = "Number Forest Master",
                description = "Completed all levels in Number Forest",
                icon = "🧮✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_identity-castle",
                type = RewardType.WORLD_MASTERY,
                name = "Identity Castle Master",
                description = "Completed all levels in Identity Castle",
                icon = "👑✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_mystery-mask-land",
                type = RewardType.WORLD_MASTERY,
                name = "Mystery Mask Land Master",
                description = "Completed all levels in Mystery Mask Land",
                icon = "🕵️✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_target-town",
                type = RewardType.WORLD_MASTERY,
                name = "Target Town Master",
                description = "Completed all levels in Target Town",
                icon = "🎯✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_time-travel-zone",
                type = RewardType.WORLD_MASTERY,
                name = "Time Travel Zone Master",
                description = "Completed all levels in Time Travel Zone",
                icon = "⏳✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_sentence-factory",
                type = RewardType.WORLD_MASTERY,
                name = "Sentence Factory Master",
                description = "Completed all levels in Sentence Factory",
                icon = "🧱✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_expression-theater",
                type = RewardType.WORLD_MASTERY,
                name = "Expression Theater Master",
                description = "Completed all levels in Expression Theater",
                icon = "🎭✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_stop-go-city",
                type = RewardType.WORLD_MASTERY,
                name = "Stop Go City Master",
                description = "Completed all levels in Stop Go City",
                icon = "🛑✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_big-letter-hills",
                type = RewardType.WORLD_MASTERY,
                name = "Big Letter Hills Master",
                description = "Completed all levels in Big Letter Hills",
                icon = "🔠✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_detective-city",
                type = RewardType.WORLD_MASTERY,
                name = "Detective City Master",
                description = "Completed all levels in Detective City",
                icon = "❓✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_robot-assist-lab",
                type = RewardType.WORLD_MASTERY,
                name = "Robot Assist Lab Master",
                description = "Completed all levels in Robot Assist Lab",
                icon = "🤖✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_speed-galaxy",
                type = RewardType.WORLD_MASTERY,
                name = "Speed Galaxy Master",
                description = "Completed all levels in Speed Galaxy",
                icon = "🚀✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_emotion-park",
                type = RewardType.WORLD_MASTERY,
                name = "Emotion Park Master",
                description = "Completed all levels in Emotion Park",
                icon = "🎉✨",
                triggerValue = 5
            ),
            Reward(
                id = "world_balance-world",
                type = RewardType.WORLD_MASTERY,
                name = "Balance World Master",
                description = "Completed all levels in Balance World",
                icon = "⚖️✨",
                triggerValue = 5
            )
        )
    }
}
