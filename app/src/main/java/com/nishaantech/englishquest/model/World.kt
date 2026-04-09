package com.nishaantech.englishquest.model

data class World(
    val id: String,
    val name: String,               // Fun display name — NEVER shown alongside grammar terms
    val emoji: String,
    val description: String,
    val backgroundColor: Long,
    val accentColor: Long,
    val totalLevels: Int = 5,
    /** Internal only — identifies the grammar concept. Never displayed to the player. */
    val grammarConcept: String = "",
    // UI state — overridden by WorldViewModel from GameRepository
    val isUnlocked: Boolean = false,
    val completedLevels: Int = 0,
    val starsEarned: Int = 0
) {
    val progressFraction: Float
        get() = if (totalLevels == 0) 0f else completedLevels / totalLevels.toFloat()
    val maxStars: Int
        get() = totalLevels * 3
}

/**
 * Runtime registry for worlds.
 * Populated once in [com.nishaantech.englishquest.EnglishQuestApp.onCreate]
 * via [WorldLoader] before any ViewModel accesses it.
 */
object WorldData {

    private var _all: List<World> = emptyList()

    val all: List<World>
        get() = _all

    /** Called once by the Application class. Subsequent calls are no-ops. */
    fun init(worlds: List<World>) {
        if (_all.isEmpty()) {
            // Content expansion: keep rules identical, just increase available levels per world.
            _all = worlds.map { it.copy(totalLevels = 25) }
        }
    }

    fun findById(id: String): World? = _all.find { it.id == id }

    fun indexOfId(id: String): Int = _all.indexOfFirst { it.id == id }
}
