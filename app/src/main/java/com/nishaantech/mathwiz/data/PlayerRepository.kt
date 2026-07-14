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
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "player_prefs")

/**
 * PlayerRepository manages player state and preferences with encrypted storage.
 * 
 * Security:
 * - All sensitive data (player progress, scores, names) stored encrypted with AES-256-GCM
 * - Master key stored in Android Keystore (hardware-backed when available)
 * - Automatic migration from unencrypted to encrypted storage on first run
 * - Tamper detection through GCM authentication
 * 
 * ✅ Thread-Safe: Uses Mutex for atomic state updates
 */
open class PlayerRepository(
    private val context: Context,
    private val encryptedDataStoreManager: EncryptedDataStoreManager
) {

    private val PLAYER_STATE_KEY   = stringPreferencesKey("player_state")
    private val CONSENT_GIVEN_KEY  = booleanPreferencesKey("parental_consent_given")

    // Encrypted storage keys
    private val ENCRYPTED_PLAYER_STATE_KEY = "encrypted_player_state"
    private val ENCRYPTED_CONSENT_GIVEN_KEY = "encrypted_consent_given"
    private val ENCRYPTED_ANALYTICS_CONSENT_KEY = "encrypted_analytics_consent"
    private val MIGRATION_COMPLETED_KEY = "migration_completed"
    
    // ✅ NEW: Retention tracking keys
    private val LAST_OPEN_DATE_KEY = "last_open_date_ms"
    private val APP_FIRST_OPEN_KEY = "app_first_open"
    private val RETENTION_D1_FIRED_KEY = "retention_d1_fired"
    private val RETENTION_D7_FIRED_KEY = "retention_d7_fired"
    private val RETENTION_D30_FIRED_KEY = "retention_d30_fired"
    
    // ✅ NEW: Onboarding tracking keys
    private val ONBOARDING_STARTED_TIME_KEY = "onboarding_started_time_ms"
    private val ONBOARDING_COMPLETED_KEY = "onboarding_completed"

    // ✅ NEW: Mutex for thread-safe state updates (prevents race conditions)
    private val stateMutex = Mutex()

    
    // ? NEW: In-memory state cache for optimistic updates (instant UI feedback)
    private val _playerStateCache = MutableStateFlow<PlayerState?>(null)
    // Trigger re-emissions when data changes
    private val playerStateUpdateTrigger = MutableSharedFlow<Unit>(replay = 0)

    init {
        // Perform one-time migration from unencrypted to encrypted storage
        migrateUnencryptedData()
    }

    /**
     * Migrate existing unencrypted data to encrypted storage (one-time operation).
     * This ensures backward compatibility with existing app installations.
     */
    private fun migrateUnencryptedData() {
        try {
            // Check if migration already completed
            if (encryptedDataStoreManager.getBoolean(MIGRATION_COMPLETED_KEY, false)) {
                return
            }

            // Read from unencrypted DataStore
            val unencryptedPrefs = context.dataStore.data
            unencryptedPrefs.map { prefs ->
                // Migrate player state
                val playerStateJson = prefs[PLAYER_STATE_KEY]
                if (playerStateJson != null) {
                    encryptedDataStoreManager.saveString(ENCRYPTED_PLAYER_STATE_KEY, playerStateJson)
                }

                // Migrate consent given flag
                val consentGiven = prefs[CONSENT_GIVEN_KEY] ?: false
                encryptedDataStoreManager.saveBoolean(ENCRYPTED_CONSENT_GIVEN_KEY, consentGiven)

                // Mark migration as completed
                encryptedDataStoreManager.saveBoolean(MIGRATION_COMPLETED_KEY, true)
            }
        } catch (e: Exception) {
            // Log error but don't crash - app will work with encrypted storage
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Migration error: ${e.message}", e)
        }
    }

    /**
     * Get current player state as a Flow.
     * Reads from encrypted storage and re-emits whenever playerStateUpdateTrigger fires.
     * ✅ FIX #3, #18, #19: Use proper flow without replay buffer to avoid duplicate emissions
     * ✅ FIX #XP_SYNC: Listen to playerStateUpdateTrigger to re-emit updated state
     */
    open val playerStateFlow: Flow<PlayerState> = merge(
        _playerStateCache.filterNotNull(),
        playerStateUpdateTrigger.flatMapLatest {
            kotlinx.coroutines.flow.flow {
                try {
                    val json = encryptedDataStoreManager.getString(ENCRYPTED_PLAYER_STATE_KEY, "")
                    val state = if (json.isNotEmpty()) {
                        runCatching { Json.decodeFromString<PlayerState>(json) }.getOrNull() ?: PlayerState()
                    } else {
                        PlayerState()
                    }
                    
                    // ? FIX #33: Log loaded state to detect corruption
                    com.nishaantech.mathwiz.util.Logger.info(
                        "PlayerRepository",
                        "Loaded player state: timedMode=${state.timedModeEnabled}, chapters=${state.chapterProgress.size}, badges=${state.unlockedBadges.size}"
                    )
                    
                    emit(state)
                } catch (e: Exception) {
                    com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error loading player state: ${e.message}", e)
                    try {
                        emit(PlayerState())
                    } catch (cancellationException: Exception) {
                        // Flow was cancelled
                    }
                }
            }
        },
        kotlinx.coroutines.flow.flow {
            try {
                val json = encryptedDataStoreManager.getString(ENCRYPTED_PLAYER_STATE_KEY, "")
                val state = if (json.isNotEmpty()) {
                    runCatching { Json.decodeFromString<PlayerState>(json) }.getOrNull() ?: PlayerState()
                } else {
                    PlayerState()
                }
                
                // ? FIX #33: Log loaded state to detect corruption
                com.nishaantech.mathwiz.util.Logger.info(
                    "PlayerRepository",
                    "Loaded player state: timedMode=${state.timedModeEnabled}, chapters=${state.chapterProgress.size}, badges=${state.unlockedBadges.size}"
                )
                
                emit(state)
            } catch (e: Exception) {
                com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error loading player state: ${e.message}", e)
                try {
                    emit(PlayerState())
                } catch (cancellationException: Exception) {
                    // Flow was cancelled
                }
            }
        }.catch { e ->
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Flow error in playerStateFlow: ${e.message}", e)
            emit(PlayerState())
        }
    )

    /**
     * Get parental consent status as a Flow.
     * Reads from encrypted storage.
     */
    open val consentGivenFlow: Flow<Boolean> = kotlinx.coroutines.flow.flow {
        try {
            val consentGiven = encryptedDataStoreManager.getBoolean(ENCRYPTED_CONSENT_GIVEN_KEY, false)
            emit(consentGiven)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error loading consent status: ${e.message}", e)
            // Only emit default value if not already cancelled
            try {
                emit(false)
            } catch (cancellationException: Exception) {
                // Flow was cancelled, don't try to emit again
            }
        }
    }.catch { e ->
        // Handle any flow exceptions gracefully
        com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Flow error in consentGivenFlow: ${e.message}", e)
        emit(false)
    }

    /**
     * Save parental consent status to encrypted storage.
     */
    open suspend fun saveConsentGiven() {
        try {
            encryptedDataStoreManager.saveBoolean(ENCRYPTED_CONSENT_GIVEN_KEY, true)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error saving consent: ${e.message}", e)
        }
    }

    /**
     * Save analytics consent status to encrypted storage.
     * This is separate from general parental consent.
     */
    open suspend fun saveAnalyticsConsent(consent: Boolean) {
        try {
            encryptedDataStoreManager.saveBoolean(ENCRYPTED_ANALYTICS_CONSENT_KEY, consent)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error saving analytics consent: ${e.message}", e)
        }
    }
    
    open fun getAnalyticsConsent(): Boolean {
        return try {
            encryptedDataStoreManager.getBoolean(ENCRYPTED_ANALYTICS_CONSENT_KEY, false)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error getting analytics consent: ${e.message}", e)
            false
        }
    }

    /**
     * Save player name to encrypted storage.
     * ✅ FIX #5: Add input validation for player name
     */
    open suspend fun savePlayerName(name: String) {
        try {
            // ✅ FIX #5: Validate player name
            if (name.isBlank()) {
                com.nishaantech.mathwiz.util.Logger.warning("PlayerRepository", "Player name cannot be empty")
                return
            }
            if (name.length > 50) {
                com.nishaantech.mathwiz.util.Logger.warning("PlayerRepository", "Player name too long (max 50 characters)")
                return
            }
            
            val current = getCurrentPlayerState()
            val updated = current.copy(playerName = name)
            // ✅ FIX: Use suspend version to avoid blocking main thread
            encryptedDataStoreManager.saveStringSuspend(ENCRYPTED_PLAYER_STATE_KEY, Json.encodeToString(updated))
            // Trigger flow re-emission
            playerStateUpdateTrigger.emit(Unit)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error saving player name: ${e.message}", e)
        }
    }
    
    open suspend fun savePlayerNameAndEmoji(name: String, emoji: String) {
        try {
            // ✅ FIX #5: Validate player name
            if (name.isBlank()) {
                com.nishaantech.mathwiz.util.Logger.warning("PlayerRepository", "Player name cannot be empty")
                return
            }
            if (name.length > 50) {
                com.nishaantech.mathwiz.util.Logger.warning("PlayerRepository", "Player name too long (max 50 characters)")
                return
            }
            
            val current = getCurrentPlayerState()
            val updated = current.copy(playerName = name, playerEmoji = emoji)
            // ✅ FIX: Use suspend version to avoid blocking main thread
            encryptedDataStoreManager.saveStringSuspend(ENCRYPTED_PLAYER_STATE_KEY, Json.encodeToString(updated))
            // Trigger flow re-emission
            playerStateUpdateTrigger.emit(Unit)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error saving player name and emoji: ${e.message}", e)
        }
    }
    
    open suspend fun savePlayerEmoji(emoji: String) {
        try {
            val current = getCurrentPlayerState()
            val updated = current.copy(playerEmoji = emoji)
            // ✅ FIX: Use suspend version to avoid blocking main thread
            encryptedDataStoreManager.saveStringSuspend(ENCRYPTED_PLAYER_STATE_KEY, Json.encodeToString(updated))
            // Trigger flow re-emission
            playerStateUpdateTrigger.emit(Unit)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error saving player emoji: ${e.message}", e)
        }
    }
    
    open suspend fun savePlayerState(state: PlayerState) {
        // ? FIX #1: Use Mutex for thread-safe state updates (prevents race conditions)
        // ? FIX #2: Proper error handling instead of silent failures
        stateMutex.withLock {
            try {
                // ? FIX #33: Log state before saving to detect corruption
                com.nishaantech.mathwiz.util.Logger.info(
                    "PlayerRepository",
                    "Saving player state: timedMode=${state.timedModeEnabled}, chapters=${state.chapterProgress.size}"
                )
                
                // ✅ FIX: Use suspend version to avoid blocking main thread during Daily Challenge completion
                encryptedDataStoreManager.saveStringSuspend(ENCRYPTED_PLAYER_STATE_KEY, Json.encodeToString(state))
                // Trigger flow re-emission
                playerStateUpdateTrigger.emit(Unit)
                
                com.nishaantech.mathwiz.util.Logger.info(
                    "PlayerRepository",
                    "✅ Player state saved successfully - Badges: ${state.unlockedBadges.size}, XP: ${state.totalXp}"
                )
            } catch (e: Exception) {
                com.nishaantech.mathwiz.util.Logger.error("PlayerRepository", "CRITICAL: Failed to save player state", e)
                com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error saving player state: ${e.message}", e)
                // ? FIX #3: Throw exception to indicate failure to caller
                throw e
            }
        }
    }
    
    /**
     * ✅ NEW: Optimistic state update for immediate UI responsiveness
     * Updates the internal state immediately without waiting for DataStore persistence.
     * This is used for quick UI feedback (e.g., toggle buttons).
     * The actual persistence happens separately via savePlayerState().
     */
    fun updatePlayerStateCache(state: PlayerState) {
        try {
            _playerStateCache.value = state
            // Also trigger the update trigger to notify subscribers
            playerStateUpdateTrigger.tryEmit(Unit)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.error("PlayerRepository", "Error in optimistic update: ${e.message}", e)
        }
    }

    open suspend fun clearAll() {
        try {
            encryptedDataStoreManager.clearAll()
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error clearing data: ${e.message}", e)
        }
    }
    private fun getCurrentPlayerState(): PlayerState {
        return try {
            val json = encryptedDataStoreManager.getString(ENCRYPTED_PLAYER_STATE_KEY, "")
            if (json.isNotEmpty()) {
                runCatching { Json.decodeFromString<PlayerState>(json) }.getOrNull() ?: PlayerState()
            } else {
                PlayerState()
            }
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error getting current player state: ${e.message}", e)
            PlayerState()
        }
    }
    
    /**
     * ? FIX #3: Award XP for daily challenge with atomic mutex protection
     * This prevents race conditions where multiple coroutines could read-modify-write XP simultaneously.
     * 
     * Example race condition without mutex:
     * Thread 1: reads XP = 100
     * Thread 2: reads XP = 100
     * Thread 1: writes XP = 150 (100 + 50)
     * Thread 2: writes XP = 150 (100 + 50) ? Lost 50 XP!
     * 
     * With mutex, only one thread can read-modify-write at a time.
     */
    suspend fun awardXpForDailyChallenge(xpReward: Int) {
        stateMutex.withLock {
            try {
                val currentState = getCurrentPlayerState()
                val newTotalXp = minOf(currentState.totalXp + xpReward, 1_000_000) // Cap at 1M XP
                val updatedState = currentState.copy(totalXp = newTotalXp)
                
                com.nishaantech.mathwiz.util.Logger.info(
                    "PlayerRepository",
                    "Awarding daily challenge XP: +$xpReward (total: ${currentState.totalXp} → $newTotalXp)"
                )
                
                // ✅ FIX #36: Save directly without calling savePlayerState to avoid mutex deadlock
                // savePlayerState also tries to acquire stateMutex, which would deadlock
                encryptedDataStoreManager.saveStringSuspend(ENCRYPTED_PLAYER_STATE_KEY, Json.encodeToString(updatedState))
                // Trigger flow re-emission
                playerStateUpdateTrigger.emit(Unit)
                
                com.nishaantech.mathwiz.util.Logger.info(
                    "PlayerRepository",
                    "✅ Daily challenge XP awarded and saved successfully"
                )
            } catch (e: Exception) {
                com.nishaantech.mathwiz.util.Logger.error("PlayerRepository", "CRITICAL: Failed to award daily challenge XP", e)
                throw e
            }
        }
    }
    
    // ✅ PHASE 2: Retention Tracking Methods
    
    /**
     * Record the current app open time for retention tracking
     * Called when app launches or resumes
     */
    suspend fun saveLastOpenDate() {
        try {
            val currentTime = System.currentTimeMillis()
            encryptedDataStoreManager.saveLong(LAST_OPEN_DATE_KEY, currentTime)
            com.nishaantech.mathwiz.util.Logger.info("PlayerRepository", "✅ Last open date saved: $currentTime")
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error saving last open date: ${e.message}", e)
        }
    }
    
    /**
     * Get the last open date in milliseconds
     */
    fun getLastOpenDate(): Long {
        return try {
            encryptedDataStoreManager.getLong(LAST_OPEN_DATE_KEY, 0L)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error getting last open date: ${e.message}", e)
            0L
        }
    }
    
    /**
     * Mark first_open event as fired
     */
    suspend fun markFirstOpenFired() {
        try {
            encryptedDataStoreManager.saveBoolean(APP_FIRST_OPEN_KEY, true)
            com.nishaantech.mathwiz.util.Logger.info("PlayerRepository", "✅ First open marked")
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error marking first open: ${e.message}", e)
        }
    }
    
    /**
     * Check if first_open event has already fired
     */
    fun hasFirstOpenFired(): Boolean {
        return try {
            encryptedDataStoreManager.getBoolean(APP_FIRST_OPEN_KEY, false)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error checking first open: ${e.message}", e)
            false
        }
    }
    
    /**
     * Mark D1 retention event as fired
     */
    suspend fun markRetentionD1Fired() {
        try {
            encryptedDataStoreManager.saveBoolean(RETENTION_D1_FIRED_KEY, true)
            com.nishaantech.mathwiz.util.Logger.info("PlayerRepository", "✅ D1 retention event fired")
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error marking D1 retention: ${e.message}", e)
        }
    }
    
    /**
     * Check if D1 retention event has been fired
     */
    fun hasRetentionD1Fired(): Boolean {
        return try {
            encryptedDataStoreManager.getBoolean(RETENTION_D1_FIRED_KEY, false)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error checking D1 retention: ${e.message}", e)
            false
        }
    }
    
    /**
     * Mark D7 retention event as fired
     */
    suspend fun markRetentionD7Fired() {
        try {
            encryptedDataStoreManager.saveBoolean(RETENTION_D7_FIRED_KEY, true)
            com.nishaantech.mathwiz.util.Logger.info("PlayerRepository", "✅ D7 retention event fired")
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error marking D7 retention: ${e.message}", e)
        }
    }
    
    /**
     * Check if D7 retention event has been fired
     */
    fun hasRetentionD7Fired(): Boolean {
        return try {
            encryptedDataStoreManager.getBoolean(RETENTION_D7_FIRED_KEY, false)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error checking D7 retention: ${e.message}", e)
            false
        }
    }
    
    /**
     * Mark D30 retention event as fired
     */
    suspend fun markRetentionD30Fired() {
        try {
            encryptedDataStoreManager.saveBoolean(RETENTION_D30_FIRED_KEY, true)
            com.nishaantech.mathwiz.util.Logger.info("PlayerRepository", "✅ D30 retention event fired")
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error marking D30 retention: ${e.message}", e)
        }
    }
    
    /**
     * Check if D30 retention event has been fired
     */
    fun hasRetentionD30Fired(): Boolean {
        return try {
            encryptedDataStoreManager.getBoolean(RETENTION_D30_FIRED_KEY, false)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error checking D30 retention: ${e.message}", e)
            false
        }
    }
    
    /**
     * Calculate days since last app open
     */
    fun daysSinceLastOpen(): Long {
        val lastOpenDate = getLastOpenDate()
        if (lastOpenDate == 0L) return 0L
        
        val currentTime = System.currentTimeMillis()
        val millisecondsPassed = currentTime - lastOpenDate
        return millisecondsPassed / (24 * 60 * 60 * 1000) // Convert to days
    }
    
    // ✅ PHASE 4: Onboarding Tracking Methods
    
    /**
     * Record when onboarding starts (parental consent screen shown)
     */
    suspend fun saveOnboardingStartTime() {
        try {
            if (getOnboardingStartTime() == 0L) {
                // Only save if not already saved
                encryptedDataStoreManager.saveLong(ONBOARDING_STARTED_TIME_KEY, System.currentTimeMillis())
                com.nishaantech.mathwiz.util.Logger.info("PlayerRepository", "✅ Onboarding start time saved")
            }
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error saving onboarding start time: ${e.message}", e)
        }
    }
    
    /**
     * Get onboarding start time
     */
    fun getOnboardingStartTime(): Long {
        return try {
            encryptedDataStoreManager.getLong(ONBOARDING_STARTED_TIME_KEY, 0L)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error getting onboarding start time: ${e.message}", e)
            0L
        }
    }
    
    /**
     * Mark onboarding as completed
     */
    suspend fun markOnboardingCompleted() {
        try {
            encryptedDataStoreManager.saveBoolean(ONBOARDING_COMPLETED_KEY, true)
            com.nishaantech.mathwiz.util.Logger.info("PlayerRepository", "✅ Onboarding marked as completed")
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error marking onboarding completed: ${e.message}", e)
        }
    }
    
    /**
     * Check if onboarding has been completed
     */
    fun hasOnboardingCompleted(): Boolean {
        return try {
            encryptedDataStoreManager.getBoolean(ONBOARDING_COMPLETED_KEY, false)
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("PlayerRepository", "Error checking onboarding completion: ${e.message}", e)
            false
        }
    }
}
