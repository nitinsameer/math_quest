package com.nishaantech.englishquest.data

import com.nishaantech.englishquest.model.LevelData
import com.nishaantech.englishquest.model.WorldData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// ── XP constants ─────────────────────────────────────────────────────────────

/** XP awarded per star of improvement above the player's previous best. */
private const val XP_PER_STAR_DELTA = 15

/** XP required to reach each player level. Level 1 = 0 XP, Level 2 = 100 XP, etc. */
private fun xpForLevel(level: Int): Int = (level - 1) * 100

/** Derives player level from accumulated XP. Minimum level is 1. */
private fun playerLevelFromXp(xp: Int): Int = (xp / 100) + 1

// ─────────────────────────────────────────────────────────────────────────────

data class WorldProgress(
    val unlockedLevelIndices: Set<Int> = setOf(0),
    val starsPerLevel: Map<Int, Int> = emptyMap()
) {
    val completedCount: Int get() = starsPerLevel.values.count { it > 0 }
}

data class GameState(
    val worldProgress: Map<String, WorldProgress> = WorldData.all.associate { it.id to WorldProgress() },
    val unlockedWorldIds: Set<String> = setOfNotNull(WorldData.all.firstOrNull()?.id),
    val totalCoins: Int = 0,
    val totalXp: Int = 0,
    val streakDays: Int = 0,
    /** Populated by [GameRepository.completeLevel], consumed once by the Result screen. */
    val lastReward: RewardSummary? = null
) {
    val totalStars: Int
        get() = worldProgress.values.sumOf { wp -> wp.starsPerLevel.values.sum() }

    val playerLevel: Int
        get() = playerLevelFromXp(totalXp)

    /** XP progress within the current player level, 0f–1f. */
    val xpProgressInLevel: Float
        get() {
            val currentLevelXp = xpForLevel(playerLevel)
            val nextLevelXp    = xpForLevel(playerLevel + 1)
            val range          = nextLevelXp - currentLevelXp
            return if (range == 0) 1f else (totalXp - currentLevelXp).toFloat() / range
        }
}

object GameRepository {

    private val _state = MutableStateFlow(GameState())
    val state: StateFlow<GameState> = _state.asStateFlow()

    /**
     * Records the outcome of a completed level and returns the full [RewardSummary].
     *
     * Rules:
     * - Stars only improve (never decrease on replay).
     * - Coins and XP are only awarded on improvement above previous best.
     * - Next level within world is unlocked on stars > 0.
     * - Next world is unlocked when all levels of this world are done with stars > 0.
     */
    fun completeLevel(worldId: String, levelIndex: Int, stars: Int) {
        val current = _state.value
        val wp      = current.worldProgress[worldId] ?: WorldProgress()

        // ── Stars ────────────────────────────────────────────────────────────
        val previousBest = wp.starsPerLevel.getOrDefault(levelIndex, 0)
        val starsDelta   = (stars - previousBest).coerceAtLeast(0)
        val updatedStars = wp.starsPerLevel.toMutableMap()
        updatedStars[levelIndex] = maxOf(previousBest, stars)

        // ── Level unlock ─────────────────────────────────────────────────────
        val totalLevels   = LevelData.forWorld(worldId).size
        val updatedUnlocked = wp.unlockedLevelIndices.toMutableSet()
        if (stars > 0 && levelIndex + 1 < totalLevels) updatedUnlocked.add(levelIndex + 1)

        // ── Streak bonus (once per day, regardless of improvement) ──────────
        val streakBonus = StreakManager.recordPlay()
        val newStreak   = StreakManager.currentStreak()

        // ── Coins & XP (improvement only) ────────────────────────────────────
        val coinsEarned = starsDelta * 10 + streakBonus
        val xpEarned    = starsDelta * XP_PER_STAR_DELTA

        // ── World unlock ─────────────────────────────────────────────────────
        val allLevelsDone = updatedStars.size == totalLevels && updatedStars.values.all { it > 0 }
        val updatedUnlockedWorlds = current.unlockedWorldIds.toMutableSet()
        var worldUnlockedName: String? = null
        if (allLevelsDone) {
            val worldIndex = WorldData.indexOfId(worldId)
            val nextWorld  = WorldData.all.getOrNull(worldIndex + 1)
            if (nextWorld != null && nextWorld.id !in updatedUnlockedWorlds) {
                updatedUnlockedWorlds.add(nextWorld.id)
                worldUnlockedName = nextWorld.name
            }
        }

        // ── Player level ─────────────────────────────────────────────────────
        val levelBefore  = current.playerLevel
        val newTotalXp   = current.totalXp + xpEarned
        val levelAfter   = playerLevelFromXp(newTotalXp)

        // ── Commit ───────────────────────────────────────────────────────────
        _state.value = current.copy(
            worldProgress = current.worldProgress + (worldId to wp.copy(
                unlockedLevelIndices = updatedUnlocked,
                starsPerLevel        = updatedStars
            )),
            unlockedWorldIds = updatedUnlockedWorlds,
            totalCoins       = current.totalCoins + coinsEarned,
            totalXp          = newTotalXp,
            streakDays       = newStreak,
            lastReward       = RewardSummary(
                starsThisAttempt  = stars,
                starsDelta        = starsDelta,
                coinsEarned       = coinsEarned,
                xpEarned          = xpEarned,
                playerLevelBefore = levelBefore,
                playerLevelAfter  = levelAfter,
                worldUnlockedName = worldUnlockedName
            )
        )
    }

    /** Called by ResultViewModel once the reward animations have been shown. */
    fun clearLastReward() {
        _state.value = _state.value.copy(lastReward = null)
    }

    /** Called at app startup after StreakManager.init() to load persisted streak into state. */
    fun refreshStreak() {
        _state.value = _state.value.copy(streakDays = StreakManager.currentStreak())
    }

    fun isLevelUnlocked(worldId: String, levelIndex: Int): Boolean =
        _state.value.worldProgress[worldId]
            ?.unlockedLevelIndices
            ?.contains(levelIndex) ?: (levelIndex == 0)

    fun starsFor(worldId: String, levelIndex: Int): Int =
        _state.value.worldProgress[worldId]
            ?.starsPerLevel
            ?.getOrDefault(levelIndex, 0) ?: 0
}
