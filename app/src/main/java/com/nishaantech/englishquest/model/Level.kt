package com.nishaantech.englishquest.model

data class Level(
    val index: Int,          // 0-based, used for navigation
    val title: String,
    val subtitle: String,
    val isUnlocked: Boolean,
    val starsEarned: Int = 0 // 0 = not attempted, 1-3 = completed
)

object LevelData {

    /**
     * Returns base Level objects for the given world, derived from [LevelConfigData].
     * [isUnlocked] and [starsEarned] are set to defaults here; LevelViewModel
     * overwrites them with live values from GameRepository.
     */
    fun forWorld(worldId: String): List<Level> =
        LevelConfigData.forWorld(worldId).map { config ->
            Level(
                index      = config.levelIndex,
                title      = "Level ${config.levelIndex + 1}",
                subtitle   = config.subtitle,
                isUnlocked = config.levelIndex == 0
            )
        }
}
