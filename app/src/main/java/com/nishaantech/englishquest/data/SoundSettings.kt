package com.nishaantech.englishquest.data

import android.content.Context
import android.content.SharedPreferences

/** Persists user sound preferences across sessions. */
object SoundSettings {

    private const val PREFS_NAME = "sound_settings"
    private const val KEY_MUSIC  = "music_enabled"

    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    var isMusicEnabled: Boolean
        get()      = prefs.getBoolean(KEY_MUSIC, true)
        set(value) { prefs.edit().putBoolean(KEY_MUSIC, value).apply() }
}
