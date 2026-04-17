package com.nishaantech.englishquest.model

/**
 * Represents a reward that can be earned by the player.
 *
 * @param id Unique identifier for the reward (e.g., "level_5", "world_name-island")
 * @param type Type of reward (LEVEL_MILESTONE or WORLD_MASTERY)
 * @param name Display name of the reward (e.g., "Rising Star")
 * @param description Description of what was achieved (e.g., "Reached Level 5")
 * @param icon Emoji icon representing the reward (e.g., "⭐")
 * @param triggerValue The value that triggers this reward (e.g., 5 for level 5, 5 for 5 stars)
 * @param isUnlocked Whether this reward has been unlocked
 * @param unlockedDate Timestamp when the reward was unlocked (null if not unlocked)
 */
data class Reward(
    val id: String,
    val type: RewardType,
    val name: String,
    val description: String,
    val icon: String,
    val triggerValue: Int,
    val isUnlocked: Boolean = false,
    val unlockedDate: Long? = null
)

/**
 * Enum representing the type of reward.
 */
enum class RewardType {
    LEVEL_MILESTONE,    // Reward for reaching a player level milestone
    WORLD_MASTERY       // Reward for completing all levels in a world with 3 stars
}

/**
 * Represents the progress towards unlocking a reward.
 *
 * @param rewardId Unique identifier of the reward
 * @param currentValue Current progress value (e.g., current player level or stars in world)
 * @param targetValue Target value needed to unlock (e.g., 5 for level 5 milestone)
 * @param isUnlocked Whether the reward has been unlocked
 * @param unlockedDate Timestamp when the reward was unlocked (null if not unlocked)
 */
data class RewardProgress(
    val rewardId: String,
    val currentValue: Int,
    val targetValue: Int,
    val isUnlocked: Boolean,
    val unlockedDate: Long? = null
)
