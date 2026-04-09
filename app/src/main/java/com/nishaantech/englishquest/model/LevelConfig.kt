package com.nishaantech.englishquest.model

/**
 * Immutable description of one level: its position, display subtitle, and playable mini-game.
 * Loaded from [assets/levels.json] via [LevelLoader].
 */
data class LevelConfig(
    val worldId: String,
    val levelIndex: Int,   // 0-based internally; stored as 1-based in JSON
    val subtitle: String,
    val miniGame: MiniGame
)

/**
 * Runtime registry for level configs.
 * Populated once in [com.nishaantech.englishquest.EnglishQuestApp.onCreate]
 * before any ViewModel accesses it.
 */
object LevelConfigData {

    private var _byWorld: Map<String, List<LevelConfig>> = emptyMap()

    /** Called once by the Application class. Subsequent calls are no-ops. */
    fun init(configs: List<LevelConfig>) {
        if (_byWorld.isEmpty()) {
            _byWorld = configs
                .groupBy { it.worldId }
                .mapValues { (_, list) -> list.sortedBy { it.levelIndex } }
        }
    }

    /** All level configs for a world, sorted by [LevelConfig.levelIndex]. */
    fun forWorld(worldId: String): List<LevelConfig> = _byWorld[worldId] ?: emptyList()

    /** Config for a specific level, or null if the world/level doesn't exist in the data. */
    fun forLevel(worldId: String, levelIndex: Int): LevelConfig? =
        _byWorld[worldId]?.getOrNull(levelIndex)
}
