package com.nishaantech.englishquest.data

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONObject

/**
 * Manages persistent storage of reward data using SharedPreferences.
 * All operations use commit() for synchronous writes to ensure data is saved immediately.
 */
class RewardStorage(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    /**
     * Saves a newly unlocked reward to persistent storage.
     *
     * @param rewardId The ID of the reward to save
     * @param unlockedDate The timestamp when the reward was unlocked
     */
    fun saveReward(rewardId: String, unlockedDate: Long) {
        val unlockedRewards = loadUnlockedRewards().toMutableSet().apply { add(rewardId) }
        val unlockedDates = loadUnlockedDates().toMutableMap().apply { put(rewardId, unlockedDate) }
        
        val json = JSONObject().apply {
            put(KEY_UNLOCKED_REWARDS, unlockedRewards.joinToString(","))
            put(KEY_UNLOCKED_DATES, JSONObject(unlockedDates as Map<*, *>))
        }
        
        prefs.edit().putString(KEY_REWARDS_DATA, json.toString()).commit()
    }

    /**
     * Loads all unlocked reward IDs from persistent storage.
     *
     * @return Set of reward IDs that have been unlocked
     */
    fun loadRewards(): Set<String> {
        return loadUnlockedRewards()
    }

    /**
     * Checks if a specific reward has been unlocked.
     *
     * @param rewardId The ID of the reward to check
     * @return True if the reward has been unlocked, false otherwise
     */
    fun isRewardUnlocked(rewardId: String): Boolean {
        return loadUnlockedRewards().contains(rewardId)
    }

    /**
     * Gets the unlock date for a specific reward.
     *
     * @param rewardId The ID of the reward
     * @return The timestamp when the reward was unlocked, or null if not unlocked
     */
    fun getUnlockDate(rewardId: String): Long? {
        return loadUnlockedDates()[rewardId]
    }

    /**
     * Clears all reward data (useful for testing or reset scenarios).
     */
    fun clearAllRewards() {
        prefs.edit().remove(KEY_REWARDS_DATA).commit()
    }

    // ── Private helpers ──────────────────────────────────────────────────────

    private fun loadUnlockedRewards(): Set<String> {
        return try {
            val json = prefs.getString(KEY_REWARDS_DATA, null) ?: return emptySet()
            val obj = JSONObject(json)
            val rewardsStr = obj.optString(KEY_UNLOCKED_REWARDS, "")
            if (rewardsStr.isEmpty()) emptySet() else rewardsStr.split(",").toSet()
        } catch (e: Exception) {
            emptySet()
        }
    }

    private fun loadUnlockedDates(): Map<String, Long> {
        return try {
            val json = prefs.getString(KEY_REWARDS_DATA, null) ?: return emptyMap()
            val obj = JSONObject(json)
            val datesObj = obj.optJSONObject(KEY_UNLOCKED_DATES) ?: return emptyMap()
            
            val map = mutableMapOf<String, Long>()
            datesObj.keys().forEach { key ->
                map[key] = datesObj.getLong(key)
            }
            map
        } catch (e: Exception) {
            emptyMap()
        }
    }

    companion object {
        private const val PREFS_NAME = "rewards_prefs"
        private const val KEY_REWARDS_DATA = "rewards_data"
        private const val KEY_UNLOCKED_REWARDS = "unlocked_rewards"
        private const val KEY_UNLOCKED_DATES = "unlocked_dates"
    }
}
