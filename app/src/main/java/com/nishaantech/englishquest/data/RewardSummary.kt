package com.nishaantech.englishquest.data

/**
 * Captures exactly what the player earned during one level attempt.
 * Stored as [GameState.lastReward] so the Result screen can animate it once,
 * then cleared by [GameRepository.clearLastReward].
 *
 * All deltas are ≥ 0. On a replay with no improvement every delta is 0.
 */
data class RewardSummary(
    /** Stars earned on this attempt (1–3), regardless of previous best. */
    val starsThisAttempt: Int,
    /** Star improvement above previous best. 0 if replay didn't improve. */
    val starsDelta: Int,
    /** Coins awarded this attempt (0 on no-improvement replays). */
    val coinsEarned: Int,
    /** XP awarded this attempt (0 on no-improvement replays). */
    val xpEarned: Int,
    /** Player level before this attempt. */
    val playerLevelBefore: Int,
    /** Player level after this attempt — equal to [playerLevelBefore] if no level-up. */
    val playerLevelAfter: Int,
    /** Display name of the newly unlocked world, or null if none was unlocked. */
    val worldUnlockedName: String? = null
) {
    val leveledUp: Boolean get() = playerLevelAfter > playerLevelBefore
}
