package com.nishaantech.englishquest.model

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/**
 * Reads [levels.json] from app assets and parses it into a flat [List] of [LevelConfig].
 *
 * Each entry must have:
 *   "worldId", "level" (1-based int), "subtitle", "gameType"
 *
 * Additional fields depend on [gameType]:
 *
 * | gameType          | extra fields                                   |
 * |-------------------|------------------------------------------------|
 * | tap_choose        | prompt, options[], answers[]                   |
 * | sentence_builder  | prompt, sentence[]                             |
 * | word_runner       | prompt, correct[], distractors[]               |
 * | battle_quiz       | rounds[]{question, options[], answer}          |
 * | match_pairs       | prompt, pairs[[left,right]]                    |
 */
object LevelLoader {

    private const val FILE = "levels.json"

    fun load(context: Context): List<LevelConfig> {
        return try {
            val json = context.assets.open(FILE).bufferedReader().use { it.readText() }
            val array = JSONArray(json)

            (0 until array.length()).mapNotNull { i ->
                val obj = array.optJSONObject(i) ?: return@mapNotNull null
                val worldId  = obj.optString("worldId")
                val levelRaw = obj.optInt("level", 0)
                val subtitle = obj.optString("subtitle")
                val gameType = obj.optString("gameType")
                if (worldId.isBlank() || levelRaw <= 0 || subtitle.isBlank() || gameType.isBlank()) return@mapNotNull null

                val levelIdx = levelRaw - 1 // 1-based → 0-based
                val miniGame = when (gameType) {
                    "tap_choose"       -> parseTapChoose(obj)
                    "sentence_builder" -> parseSentenceBuilder(obj)
                    "word_runner"      -> parseWordRunner(obj)
                    "battle_quiz"      -> parseBattleQuiz(obj)
                    "match_pairs"      -> parseMatchPairs(obj)
                    else               -> return@mapNotNull null
                }

                LevelConfig(
                    worldId    = worldId,
                    levelIndex = levelIdx,
                    subtitle   = subtitle,
                    miniGame   = miniGame
                )
            }
        } catch (_: Throwable) {
            emptyList()
        }
    }

    // ── parsers ──────────────────────────────────────────────────────────────

    private fun parseTapChoose(obj: JSONObject): MiniGame.TapChoose {
        val optionsArr = obj.getJSONArray("options")
        val answersArr = obj.getJSONArray("answers")
        return MiniGame.TapChoose(
            prompt  = obj.getString("prompt"),
            options = List(optionsArr.length()) { optionsArr.getString(it) },
            answers = List(answersArr.length()) { answersArr.getString(it) }.toSet()
        )
    }

    private fun parseSentenceBuilder(obj: JSONObject): MiniGame.SentenceBuilder {
        val sentenceArr = obj.getJSONArray("sentence")
        return MiniGame.SentenceBuilder(
            prompt   = obj.getString("prompt"),
            sentence = List(sentenceArr.length()) { sentenceArr.getString(it) }
        )
    }

    private fun parseWordRunner(obj: JSONObject): MiniGame.WordRunner {
        val correctArr     = obj.getJSONArray("correct")
        val distractorsArr = obj.getJSONArray("distractors")
        return MiniGame.WordRunner(
            prompt      = obj.getString("prompt"),
            correct     = List(correctArr.length())     { correctArr.getString(it) },
            distractors = List(distractorsArr.length()) { distractorsArr.getString(it) }
        )
    }

    private fun parseBattleQuiz(obj: JSONObject): MiniGame.BattleQuiz {
        val roundsArr = obj.getJSONArray("rounds")
        val rounds = (0 until roundsArr.length()).map { i ->
            val r       = roundsArr.getJSONObject(i)
            val optsArr = r.getJSONArray("options")
            BattleRound(
                question = r.getString("question"),
                options  = List(optsArr.length()) { optsArr.getString(it) },
                answer   = r.getString("answer")
            )
        }
        return MiniGame.BattleQuiz(rounds)
    }

    private fun parseMatchPairs(obj: JSONObject): MiniGame.MatchPairs {
        val pairsArr = obj.getJSONArray("pairs")
        val pairs = (0 until pairsArr.length()).map { i ->
            val pair = pairsArr.getJSONArray(i)
            pair.getString(0) to pair.getString(1)
        }
        return MiniGame.MatchPairs(
            prompt = obj.getString("prompt"),
            pairs  = pairs
        )
    }
}
