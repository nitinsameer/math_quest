package com.nishaantech.mathwiz.data.model

import kotlinx.serialization.Serializable
import java.util.Calendar

@Serializable
data class PlayerState(
    val playerName: String = "",
    val totalXp: Int = 0,
    val totalSets: Int = 0,
    val totalCorrect: Int = 0,
    val totalQuestions: Int = 0,
    val chapterProgress: Map<String, List<SetProgress>> = emptyMap(),
    val unlockedBadges: List<String> = emptyList(),
    val streak: Int = 0,
    val lastPlayDate: String = "",
    val longestStreak: Int = 0,
    val timedModeEnabled: Boolean = false,
    val darkModeEnabled: Boolean = false,
    val darkModeManual: Boolean = false,
) {
    val level: Int get() = (totalXp / 100) + 1

    val overallPct: Int get() =
        if (totalQuestions > 0) (totalCorrect * 100) / totalQuestions else 0

    fun withStreakUpdated(): Pair<PlayerState, Boolean> {
        val today = streakDateKey()
        if (lastPlayDate == today) return this to false
        val newStreak = if (lastPlayDate == streakYesterdayKey()) streak + 1 else 1
        return copy(
            streak       = newStreak,
            lastPlayDate = today,
            longestStreak = maxOf(longestStreak, newStreak),
        ) to true
    }

    fun getSetProgress(chapterId: String, setIndex: Int): SetProgress? =
        chapterProgress[chapterId]?.getOrNull(setIndex)

    fun withSetCompleted(
        chapterId: String,
        setIndex: Int,
        score: Int,     // 0–100
        correct: Int,   // raw correct answers out of 10
    ): PlayerState {
        val existing   = chapterProgress[chapterId]?.getOrNull(setIndex)
        val prevBest   = existing?.bestScore ?: 0
        val wasNewSet  = existing?.done != true
        val improved   = existing?.done == true && score > prevBest

        val currentList = chapterProgress[chapterId]
            ?: List(4) { SetProgress(bestScore = 0, done = false) }

        val updatedList = currentList.toMutableList().apply {
            val old = getOrElse(setIndex) { SetProgress(0, false) }
            set(setIndex, SetProgress(
                bestScore = maxOf(old.bestScore, score),
                done      = true,
                improved  = improved || old.improved,
            ))
        }

        return copy(
            // XP reward = improvement over personal best (first attempt awards full score)
            totalXp         = totalXp + maxOf(0, score - prevBest),
            totalSets       = totalSets + if (wasNewSet) 1 else 0,
            totalCorrect    = totalCorrect + correct,
            totalQuestions  = totalQuestions + 10,
            chapterProgress = chapterProgress + (chapterId to updatedList),
        )
    }
}

internal fun streakDateKey(): String {
    val c = Calendar.getInstance()
    return "${c.get(Calendar.YEAR)}-${c.get(Calendar.MONTH)}-${c.get(Calendar.DAY_OF_MONTH)}"
}

internal fun streakYesterdayKey(): String {
    val c = Calendar.getInstance()
    c.add(Calendar.DAY_OF_MONTH, -1)
    return "${c.get(Calendar.YEAR)}-${c.get(Calendar.MONTH)}-${c.get(Calendar.DAY_OF_MONTH)}"
}
