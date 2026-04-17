package com.nishaantech.englishquest.data

import android.content.Context
import android.content.SharedPreferences

/** Persists user sound preferences across sessions. */
object SoundSettings {

    private const val PREFS_NAME = "sound_settings"
    private const val KEY_MUSIC  = "music_enabled"
    private const val KEY_SFX    = "sfx_enabled"
    private const val KEY_HAPTIC = "haptics_enabled"

    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    var isMusicEnabled: Boolean
        get()      = prefs.getBoolean(KEY_MUSIC, false)
        set(value) { prefs.edit().putBoolean(KEY_MUSIC, value).commit() }

    var isSfxEnabled: Boolean
        get()      = prefs.getBoolean(KEY_SFX, true)
        set(value) { prefs.edit().putBoolean(KEY_SFX, value).commit() }

    var isHapticsEnabled: Boolean
        get()      = prefs.getBoolean(KEY_HAPTIC, true)
        set(value) { prefs.edit().putBoolean(KEY_HAPTIC, value).commit() }
}
