package com.nishaantech.englishquest.data

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject

/**
 * Best-effort persistence for [GameState].
 *
 * - Stores a single JSON blob in SharedPreferences
 * - Includes a schema version for future migrations
 * - Ignores unknown fields on load
 */
internal class GameStateStorage(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): GameState? {
        val raw = prefs.getString(KEY_STATE_JSON, null) ?: return null
        return try {
            val obj = JSONObject(raw)
            val version = obj.optInt("version", 1)
            if (version != SCHEMA_VERSION) {
                // For now: treat unknown versions as best-effort parse (fields are optional anyway).
            }

            val totalCoins = obj.optInt("totalCoins", 0)
            val totalXp = obj.optInt("totalXp", 0)
            val streakDays = obj.optInt("streakDays", 0)

            val unlockedWorldIds = obj.optJSONArray("unlockedWorldIds")
                ?.toStringList()
                ?.toSet()
                ?: emptySet()

            val worldProgressObj = obj.optJSONObject("worldProgress") ?: JSONObject()
            val worldProgress = buildMap {
                for (worldId in worldProgressObj.keys()) {
                    val wpObj = worldProgressObj.optJSONObject(worldId) ?: continue
                    val unlockedLevels = wpObj.optJSONArray("unlockedLevelIndices")
                        ?.toIntList()
                        ?.toSet()
                        ?: setOf(0)
                    val starsObj = wpObj.optJSONObject("starsPerLevel") ?: JSONObject()
                    val stars = buildMap<Int, Int> {
                        for (levelKey in starsObj.keys()) {
                            val idx = levelKey.toIntOrNull() ?: continue
                            put(idx, starsObj.optInt(levelKey, 0))
                        }
                    }
                    put(
                        worldId,
                        WorldProgress(
                            unlockedLevelIndices = unlockedLevels,
                            starsPerLevel = stars
                        )
                    )
                }
            }

            GameState(
                worldProgress = worldProgress,
                unlockedWorldIds = unlockedWorldIds,
                totalCoins = totalCoins,
                totalXp = totalXp,
                streakDays = streakDays,
                lastReward = null
            )
        } catch (_: Throwable) {
            null
        }
    }

    fun save(state: GameState) {
        try {
            val obj = JSONObject()
                .put("version", SCHEMA_VERSION)
                .put("totalCoins", state.totalCoins)
                .put("totalXp", state.totalXp)
                .put("streakDays", state.streakDays)
                .put("unlockedWorldIds", JSONArray(state.unlockedWorldIds.toList()))

            val wpObj = JSONObject()
            state.worldProgress.forEach { (worldId, wp) ->
                val starsObj = JSONObject()
                wp.starsPerLevel.forEach { (levelIndex, stars) ->
                    starsObj.put(levelIndex.toString(), stars)
                }
                wpObj.put(
                    worldId,
                    JSONObject()
                        .put("unlockedLevelIndices", JSONArray(wp.unlockedLevelIndices.toList()))
                        .put("starsPerLevel", starsObj)
                )
            }
            obj.put("worldProgress", wpObj)

            prefs.edit().putString(KEY_STATE_JSON, obj.toString()).commit()
        } catch (_: Throwable) {
            // best-effort: ignore persistence failures
        }
    }

    private fun JSONArray.toStringList(): List<String> =
        List(length()) { i -> optString(i) }.filter { it.isNotBlank() }

    private fun JSONArray.toIntList(): List<Int> =
        List(length()) { i -> optInt(i) }

    private companion object {
        private const val PREFS_NAME = "game_state"
        private const val KEY_STATE_JSON = "state_json"
        private const val SCHEMA_VERSION = 1
    }
}

