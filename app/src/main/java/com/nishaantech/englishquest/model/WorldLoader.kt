package com.nishaantech.englishquest.model

import android.content.Context
import org.json.JSONArray

/**
 * Reads [worlds.json] from app assets and parses it into a [List] of [World] objects.
 *
 * JSON format per entry:
 * ```json
 * {
 *   "worldId":         "name-island",
 *   "worldName":       "Name Island",
 *   "emoji":           "🏝️",
 *   "concept":         "nouns",
 *   "backgroundColor": "#0D47A1",
 *   "accentColor":     "#29B6F6",
 *   "description":     "Find the naming words!",
 *   "totalLevels":     5
 * }
 * ```
 * [grammarConcept] is stored on the model but never surfaced in any UI composable.
 * Level subtitles and questions live in [levels.json] — see [LevelLoader].
 */
object WorldLoader {

    private const val FILE = "worlds.json"

    fun load(context: Context): List<World> {
        return try {
            val json = context.assets.open(FILE).bufferedReader().use { it.readText() }
            val array = JSONArray(json)

            (0 until array.length()).mapNotNull { i ->
                val obj = array.optJSONObject(i) ?: return@mapNotNull null
                val id = obj.optString("worldId")
                val name = obj.optString("worldName")
                if (id.isBlank() || name.isBlank()) return@mapNotNull null

                World(
                    id              = id,
                    name            = name,
                    emoji           = obj.optString("emoji", "🌍"),
                    grammarConcept  = obj.optString("concept", ""),
                    backgroundColor = parseColorOrDefault(obj.optString("backgroundColor"), 0xFF0D47A1L),
                    accentColor     = parseColorOrDefault(obj.optString("accentColor"), 0xFF29B6F6L),
                    description     = obj.optString("description", ""),
                    totalLevels     = obj.optInt("totalLevels", 5)
                )
            }
        } catch (_: Throwable) {
            emptyList()
        }
    }

    /**
     * Converts a 6-digit hex color string (e.g. "#0D47A1") to the packed Long
     * format used by Compose Color (0xFFRRGGBB), always with full opacity.
     */
    private fun parseColorOrDefault(hex: String, default: Long): Long {
        return try {
            val digits = hex.removePrefix("#")
            if (digits.length != 6) default
            else 0xFF000000L or digits.toLong(radix = 16)
        } catch (_: Throwable) {
            default
        }
    }
}
