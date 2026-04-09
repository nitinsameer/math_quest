package com.nishaantech.englishquest.data

import android.content.Context
import android.content.SharedPreferences
import java.security.MessageDigest

object ParentGate {

    private const val PREFS_NAME = "parent_gate"
    private const val KEY_PIN_HASH = "pin_hash"
    private const val KEY_UNLOCK_UNTIL_MS = "unlock_until_ms"

    private const val UNLOCK_WINDOW_MS = 10 * 60 * 1000L // 10 minutes

    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    val hasPin: Boolean
        get() = prefs.getString(KEY_PIN_HASH, null) != null

    fun isUnlocked(nowMs: Long = System.currentTimeMillis()): Boolean =
        prefs.getLong(KEY_UNLOCK_UNTIL_MS, 0L) > nowMs

    fun lock() {
        prefs.edit().putLong(KEY_UNLOCK_UNTIL_MS, 0L).apply()
    }

    fun setPin(pin: String) {
        prefs.edit()
            .putString(KEY_PIN_HASH, sha256(pin))
            .putLong(KEY_UNLOCK_UNTIL_MS, System.currentTimeMillis() + UNLOCK_WINDOW_MS)
            .apply()
    }

    fun tryUnlock(pin: String): Boolean {
        val stored = prefs.getString(KEY_PIN_HASH, null) ?: return false
        val ok = stored == sha256(pin)
        if (ok) {
            prefs.edit().putLong(KEY_UNLOCK_UNTIL_MS, System.currentTimeMillis() + UNLOCK_WINDOW_MS).apply()
        }
        return ok
    }

    private fun sha256(value: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(value.toByteArray(Charsets.UTF_8))
        return buildString(bytes.size * 2) {
            for (b in bytes) append(((b.toInt() and 0xFF) + 0x100).toString(16).substring(1))
        }
    }
}

