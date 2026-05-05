package com.nishaantech.mathwiz.util

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Calendar

private val Context.parentalControlsDataStore by preferencesDataStore(name = "parental_controls")

/**
 * ParentalControlsManager handles COPPA/GDPR compliance and parental controls.
 * Manages consent, data deletion, and feature restrictions.
 */
class ParentalControlsManager(private val context: Context) {

    companion object {
        private const val TAG = "ParentalControls"
    }

    private val dataStore = context.parentalControlsDataStore

    // Preference keys
    private val PARENTAL_CONSENT_KEY = booleanPreferencesKey("parental_consent")
    private val CONSENT_TIMESTAMP_KEY = longPreferencesKey("consent_timestamp")
    private val PARENT_EMAIL_KEY = stringPreferencesKey("parent_email")
    private val CHILD_AGE_KEY = stringPreferencesKey("child_age")
    private val ANALYTICS_CONSENT_KEY = booleanPreferencesKey("analytics_consent")
    private val DAILY_TIME_LIMIT_KEY = longPreferencesKey("daily_time_limit_ms")
    private val SESSION_TIME_LIMIT_KEY = longPreferencesKey("session_time_limit_ms")
    private val RESTRICTED_FEATURES_KEY = stringPreferencesKey("restricted_features")
    private val DATA_DELETION_REQUESTED_KEY = booleanPreferencesKey("data_deletion_requested")
    private val DATA_DELETION_TIMESTAMP_KEY = longPreferencesKey("data_deletion_timestamp")

    // ── Consent Management ────────────────────────────────────────────────────

    /**
     * Save parental consent
     */
    suspend fun saveParentalConsent(
        parentEmail: String,
        childAge: Int,
        analyticsConsent: Boolean
    ) {
        dataStore.edit { preferences ->
            preferences[PARENTAL_CONSENT_KEY] = true
            preferences[CONSENT_TIMESTAMP_KEY] = System.currentTimeMillis()
            preferences[PARENT_EMAIL_KEY] = parentEmail
            preferences[CHILD_AGE_KEY] = childAge.toString()
            preferences[ANALYTICS_CONSENT_KEY] = analyticsConsent
        }
    }

    /**
     * Check if parental consent is given
     */
    fun hasParentalConsent(): Flow<Boolean> {
        return dataStore.data.map { preferences ->
            preferences[PARENTAL_CONSENT_KEY] ?: false
        }
    }

    /**
     * Get consent timestamp
     */
    fun getConsentTimestamp(): Flow<Long> {
        return dataStore.data.map { preferences ->
            preferences[CONSENT_TIMESTAMP_KEY] ?: 0L
        }
    }

    /**
     * Get parent email
     */
    fun getParentEmail(): Flow<String> {
        return dataStore.data.map { preferences ->
            preferences[PARENT_EMAIL_KEY] ?: ""
        }
    }

    /**
     * Get child age
     */
    fun getChildAge(): Flow<Int> {
        return dataStore.data.map { preferences ->
            preferences[CHILD_AGE_KEY]?.toIntOrNull() ?: 0
        }
    }

    /**
     * Check if analytics consent is given
     */
    fun hasAnalyticsConsent(): Flow<Boolean> {
        return dataStore.data.map { preferences ->
            preferences[ANALYTICS_CONSENT_KEY] ?: false
        }
    }

    // ── Time Limits ───────────────────────────────────────────────────────────

    /**
     * Set daily time limit (in milliseconds)
     */
    suspend fun setDailyTimeLimit(limitMs: Long) {
        dataStore.edit { preferences ->
            preferences[DAILY_TIME_LIMIT_KEY] = limitMs
        }
    }

    /**
     * Get daily time limit
     */
    fun getDailyTimeLimit(): Flow<Long> {
        return dataStore.data.map { preferences ->
            preferences[DAILY_TIME_LIMIT_KEY] ?: Long.MAX_VALUE // No limit by default
        }
    }

    /**
     * Set session time limit (in milliseconds)
     */
    suspend fun setSessionTimeLimit(limitMs: Long) {
        dataStore.edit { preferences ->
            preferences[SESSION_TIME_LIMIT_KEY] = limitMs
        }
    }

    /**
     * Get session time limit
     */
    fun getSessionTimeLimit(): Flow<Long> {
        return dataStore.data.map { preferences ->
            preferences[SESSION_TIME_LIMIT_KEY] ?: Long.MAX_VALUE // No limit by default
        }
    }

    // ── Feature Restrictions ──────────────────────────────────────────────────

    /**
     * Restrict specific features
     */
    suspend fun restrictFeatures(features: List<String>) {
        dataStore.edit { preferences ->
            preferences[RESTRICTED_FEATURES_KEY] = features.joinToString(",")
        }
    }

    /**
     * Get restricted features
     */
    fun getRestrictedFeatures(): Flow<List<String>> {
        return dataStore.data.map { preferences ->
            preferences[RESTRICTED_FEATURES_KEY]?.split(",") ?: emptyList()
        }
    }

    /**
     * Check if feature is restricted
     */
    fun isFeatureRestricted(feature: String): Flow<Boolean> {
        return getRestrictedFeatures().map { it.contains(feature) }
    }

    // ── Data Deletion (GDPR/COPPA Compliance) ────────────────────────────────

    /**
     * Request data deletion
     */
    suspend fun requestDataDeletion() {
        dataStore.edit { preferences ->
            preferences[DATA_DELETION_REQUESTED_KEY] = true
            preferences[DATA_DELETION_TIMESTAMP_KEY] = System.currentTimeMillis()
        }
    }

    /**
     * Check if data deletion is requested
     */
    fun isDataDeletionRequested(): Flow<Boolean> {
        return dataStore.data.map { preferences ->
            preferences[DATA_DELETION_REQUESTED_KEY] ?: false
        }
    }

    /**
     * Get data deletion timestamp
     */
    fun getDataDeletionTimestamp(): Flow<Long> {
        return dataStore.data.map { preferences ->
            preferences[DATA_DELETION_TIMESTAMP_KEY] ?: 0L
        }
    }

    /**
     * Clear all parental controls and consent
     */
    suspend fun clearAllConsent() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }

    // ── Compliance Helpers ────────────────────────────────────────────────────

    /**
     * Check if consent is still valid (COPPA requires re-consent periodically)
     * Returns true if consent is less than 1 year old
     */
    fun isConsentStillValid(): Flow<Boolean> {
        return getConsentTimestamp().map { timestamp ->
            if (timestamp == 0L) return@map false
            
            val oneYearAgo = System.currentTimeMillis() - (365 * 24 * 60 * 60 * 1000L)
            timestamp > oneYearAgo
        }
    }

    /**
     * Check if child age is within app's target range (6-10 years)
     */
    fun isAgeAppropriate(): Flow<Boolean> {
        return getChildAge().map { age ->
            age in 6..10
        }
    }

    /**
     * Get compliance status
     */
    data class ComplianceStatus(
        val hasConsent: Boolean,
        val consentValid: Boolean,
        val ageAppropriate: Boolean,
        val analyticsConsent: Boolean,
        val dataDeletionRequested: Boolean
    )

    /**
     * Get overall compliance status
     */
    fun getComplianceStatus(): Flow<ComplianceStatus> {
        return dataStore.data.map { preferences ->
            val hasConsent = preferences[PARENTAL_CONSENT_KEY] ?: false
            val timestamp = preferences[CONSENT_TIMESTAMP_KEY] ?: 0L
            val consentValid = if (timestamp == 0L) false else {
                val oneYearAgo = System.currentTimeMillis() - (365 * 24 * 60 * 60 * 1000L)
                timestamp > oneYearAgo
            }
            val age = preferences[CHILD_AGE_KEY]?.toIntOrNull() ?: 0
            val ageAppropriate = age in 6..10
            val analyticsConsent = preferences[ANALYTICS_CONSENT_KEY] ?: false
            val dataDeletionRequested = preferences[DATA_DELETION_REQUESTED_KEY] ?: false

            ComplianceStatus(
                hasConsent = hasConsent,
                consentValid = consentValid,
                ageAppropriate = ageAppropriate,
                analyticsConsent = analyticsConsent,
                dataDeletionRequested = dataDeletionRequested
            )
        }
    }
}
