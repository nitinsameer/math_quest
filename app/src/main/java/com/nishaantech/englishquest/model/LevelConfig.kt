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
                .mapValues { (worldId, list) ->
                    val base = list.sortedBy { it.levelIndex }
                    expandTo25(worldId, base)
                }
        }
    }

    /** All level configs for a world, sorted by [LevelConfig.levelIndex]. */
    fun forWorld(worldId: String): List<LevelConfig> = _byWorld[worldId] ?: emptyList()

    /** Config for a specific level, or null if the world/level doesn't exist in the data. */
    fun forLevel(worldId: String, levelIndex: Int): LevelConfig? =
        _byWorld[worldId]?.getOrNull(levelIndex)

    private fun expandTo25(worldId: String, base: List<LevelConfig>): List<LevelConfig> {
        // If the assets already provide enough levels, don't touch them.
        if (base.size >= 25) return base
        if (base.size != 5) return base

        // Deterministic (non-random) content expansion: 5 templates × 5 variants = 25 levels.
        return buildList(25) {
            for (variant in 0 until 5) {
                for (cfg in base) {
                    val newIndex = variant * 5 + cfg.levelIndex.coerceIn(0, 4)
                    add(
                        cfg.copy(
                            levelIndex = newIndex,
                            subtitle = mutateSubtitle(cfg.subtitle, variant),
                            miniGame = mutateMiniGame(worldId, cfg.miniGame, variant)
                        )
                    )
                }
            }
        }.sortedBy { it.levelIndex }
    }

    private fun mutateSubtitle(subtitle: String, variant: Int): String {
        // Keep meaning, change ordering slightly so the map feels less repetitive.
        return if (variant == 0) subtitle else "$subtitle • ${variant + 1}"
    }

    private fun mutateMiniGame(worldId: String, mini: MiniGame, variant: Int): MiniGame {
        val shift = stableShift(worldId, variant)
        return when (mini) {
            is MiniGame.TapChoose -> {
                val options = mini.options.rotate(shift)
                val answers = mini.answers.toList().rotate(shift).take(2).toSet().ifEmpty { mini.answers }
                // Ensure answers exist in options; if not, fall back to original answers/options.
                val safeAnswers = if (answers.all { it in options }) answers else mini.answers
                mini.copy(
                    prompt = mutatePrompt(mini.prompt, variant),
                    options = options,
                    answers = safeAnswers
                )
            }

            is MiniGame.SentenceBuilder -> {
                mini.copy(
                    prompt = mutatePrompt(mini.prompt, variant),
                    sentence = mini.sentence.rotate(shift)
                )
            }

            is MiniGame.WordRunner -> {
                mini.copy(
                    prompt = mutatePrompt(mini.prompt, variant),
                    correct = mini.correct.rotate(shift),
                    distractors = mini.distractors.rotate(shift + 1)
                )
            }

            is MiniGame.BattleQuiz -> {
                val rounds = mini.rounds.rotate(shift).map { r ->
                    val opts = r.options.rotate(shift)
                    val ans = if (r.answer in opts) r.answer else opts.firstOrNull() ?: r.answer
                    r.copy(
                        question = mutateQuestion(r.question, variant),
                        options = opts,
                        answer = ans
                    )
                }
                MiniGame.BattleQuiz(rounds)
            }

            is MiniGame.MatchPairs -> {
                mini.copy(
                    prompt = mutatePrompt(mini.prompt, variant),
                    pairs = mini.pairs.rotate(shift)
                )
            }
        }
    }

    private fun mutatePrompt(prompt: String, variant: Int): String {
        // No rule change; just a tiny deterministic variation to avoid identical repeats.
        return if (variant == 0) prompt else prompt.replace("!", "!!")
    }

    private fun mutateQuestion(question: String, variant: Int): String {
        return if (variant == 0) question else question.replace("?", "??")
    }

    private fun stableShift(worldId: String, variant: Int): Int {
        val x = (worldId.hashCode() * 31) xor (variant * 131)
        return kotlin.math.abs(x)
    }

    private fun <T> List<T>.rotate(shift: Int): List<T> {
        if (isEmpty()) return this
        val k = shift % size
        if (k == 0) return this
        return drop(k) + take(k)
    }
}
