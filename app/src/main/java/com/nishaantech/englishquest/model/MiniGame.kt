package com.nishaantech.englishquest.model

/**
 * Discriminated union of every playable mini-game type.
 * Each subclass carries exactly the data its UI needs — no more.
 *
 * Adding a new game type = add a subclass here + a case in [LevelLoader] + a composable.
 */
sealed class MiniGame {

    /**
     * Game 1 — Tap Choose
     * Player taps all correct words from a grid of options.
     * Stars: all correct + no wrong = 3, all correct + wrong picks = 2,
     *        some correct = 1, none correct = 0.
     */
    data class TapChoose(
        val prompt: String,
        val options: List<String>,
        val answers: Set<String>
    ) : MiniGame()

    /**
     * Game 2 — Sentence Builder
     * Player taps scrambled word chips to assemble a sentence in the correct order.
     * [sentence] is the correct word order. The UI shuffles them for display.
     * Stars: perfect order = 3, ≤1 word wrong = 2, any correct word placed = 1, empty = 0.
     */
    data class SentenceBuilder(
        val prompt: String,
        val sentence: List<String>
    ) : MiniGame()

    /**
     * Game 3 — Word Runner
     * Words appear one at a time with a countdown. Player taps CATCH or SKIP.
     * Catching a [correct] word = point. Catching a distractor or skipping a correct = lose a life.
     * Stars based on correctly caught count vs total [correct].
     */
    data class WordRunner(
        val prompt: String,
        val correct: List<String>,
        val distractors: List<String>
    ) : MiniGame()

    /**
     * Game 4 — Battle Quiz
     * Turn-based: player and bot each have HP. Correct answer → bot takes damage, wrong → player does.
     * Stars = number of [rounds] answered correctly (max 3).
     */
    data class BattleQuiz(
        val rounds: List<BattleRound>
    ) : MiniGame()

    /**
     * Game 5 — Match Pairs
     * 4 pairs (8 cards) shuffled face-down in a grid. Tap two cards to try to match them.
     * Matched cards stay revealed. Stars based on mismatch count.
     */
    data class MatchPairs(
        val prompt: String,
        val pairs: List<Pair<String, String>>
    ) : MiniGame()
}

/** One round inside a [MiniGame.BattleQuiz]. */
data class BattleRound(
    val question: String,
    val options: List<String>,
    val answer: String
)
