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
        val json = context.assets.open(FILE).bufferedReader().use { it.readText() }
        val array = JSONArray(json)

        return (0 until array.length()).map { i ->
            val obj = array.getJSONObject(i)
            World(
                id              = obj.getString("worldId"),
                name            = obj.getString("worldName"),
                emoji           = obj.getString("emoji"),
                grammarConcept  = obj.getString("concept"),
                backgroundColor = parseColor(obj.getString("backgroundColor")),
                accentColor     = parseColor(obj.getString("accentColor")),
                description     = obj.getString("description"),
                totalLevels     = obj.optInt("totalLevels", 5)
            )
        }
    }

    /**
     * Converts a 6-digit hex color string (e.g. "#0D47A1") to the packed Long
     * format used by Compose Color (0xFFRRGGBB), always with full opacity.
     */
    private fun parseColor(hex: String): Long {
        val digits = hex.removePrefix("#")
        return 0xFF000000L or digits.toLong(radix = 16)
    }
}
