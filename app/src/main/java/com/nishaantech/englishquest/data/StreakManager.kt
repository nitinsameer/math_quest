package com.nishaantech.englishquest.data

import android.content.Context
import android.content.SharedPreferences
import java.util.concurrent.TimeUnit

/**
 * Manages the daily play streak using SharedPreferences.
 *
 * Streak rules:
 * - Playing on consecutive calendar days increments the streak.
 * - Skipping a day resets the streak to 1.
 * - Playing multiple times in the same day counts as one day.
 *
 * Bonus coins are awarded once per day (the first level completion of that day).
 */
object StreakManager {

    private const val PREFS_NAME   = "streak"
    private const val KEY_LAST_DAY = "last_epoch_day"
    private const val KEY_STREAK   = "current_streak"

    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    /** Current streak in days. 0 if never played. */
    fun currentStreak(): Int = prefs.getInt(KEY_STREAK, 0)

    /**
     * Records that the player completed a level today.
     * If this is the first completion of the day, updates streak and returns bonus coins.
     * Returns 0 if the player already played today.
     */
    fun recordPlay(): Int {
        val today   = todayEpochDay()
        val lastDay = prefs.getLong(KEY_LAST_DAY, -1L)
        val streak  = prefs.getInt(KEY_STREAK, 0)

        if (lastDay == today) return 0  // already counted today

        val newStreak = if (lastDay == today - 1) streak + 1 else 1
        prefs.edit()
            .putLong(KEY_LAST_DAY, today)
            .putInt(KEY_STREAK, newStreak)
            .commit()
        return bonusCoins(newStreak)
    }

    private fun todayEpochDay(): Long =
        TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())

    private fun bonusCoins(streak: Int): Int = when {
        streak >= 7 -> 15
        streak >= 3 -> 10
        else        -> 5
    }
}
