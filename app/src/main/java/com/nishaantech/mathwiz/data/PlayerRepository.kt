package com.nishaantech.mathwiz.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.nishaantech.mathwiz.data.model.PlayerState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "player_prefs")

open class PlayerRepository(private val context: Context) {

    private val PLAYER_STATE_KEY   = stringPreferencesKey("player_state")
    private val CONSENT_GIVEN_KEY  = booleanPreferencesKey("parental_consent_given")

    open val playerStateFlow: Flow<PlayerState> = context.dataStore.data.map { prefs ->
        val json = prefs[PLAYER_STATE_KEY]
        if (json != null) Json.decodeFromString<PlayerState>(json) else PlayerState()
    }

    open val consentGivenFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[CONSENT_GIVEN_KEY] ?: false
    }

    open suspend fun saveConsentGiven() {
        context.dataStore.edit { prefs ->
            prefs[CONSENT_GIVEN_KEY] = true
        }
    }

    open suspend fun savePlayerName(name: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[PLAYER_STATE_KEY]
                ?.let { runCatching { Json.decodeFromString<PlayerState>(it) }.getOrNull() }
                ?: PlayerState()
            prefs[PLAYER_STATE_KEY] = Json.encodeToString(current.copy(playerName = name))
        }
    }

    open suspend fun savePlayerState(state: PlayerState) {
        context.dataStore.edit { prefs ->
            prefs[PLAYER_STATE_KEY] = Json.encodeToString(state)
        }
    }

    open suspend fun clearAll() {
        context.dataStore.edit { it.clear() }
    }
}
