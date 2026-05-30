package com.nishaantech.mathwiz.util

import android.content.Context
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.nishaantech.mathwiz.BuildConfig
import com.nishaantech.mathwiz.MathWizApp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object FirebaseCrashlyticsManager {

    private lateinit var crashlytics: FirebaseCrashlytics
    private var isInitialized = false
    private var appContext: Context? = null

    fun initialize(context: Context) {
        if (!BuildConfig.ENABLE_CRASH_REPORTING) {
            return
        }
        
        appContext = context.applicationContext
        crashlytics = FirebaseCrashlytics.getInstance()
        crashlytics.setCrashlyticsCollectionEnabled(true)
        isInitialized = true
    }

    fun recordException(exception: Throwable, tag: String = "") {
        if (!isInitialized || !BuildConfig.ENABLE_CRASH_REPORTING) return
        
        // ✅ FIX #2: Use application scope instead of GlobalScope
        // This ensures proper lifecycle management and prevents memory leaks
        val app = appContext?.applicationContext as? MathWizApp
        if (app != null) {
            app.getApplicationScope().launch(Dispatchers.IO) {
                try {
                    if (tag.isNotEmpty()) {
                        crashlytics.setCustomKey("tag", tag)
                    }
                    crashlytics.recordException(exception)
                } catch (e: Exception) {
                    // Silently fail to prevent crashes
                }
            }
        }
    }

    fun recordError(message: String, exception: Throwable? = null, tag: String = "") {
        if (!isInitialized || !BuildConfig.ENABLE_CRASH_REPORTING) return
        
        // ✅ FIX #2: Use application scope instead of GlobalScope
        val app = appContext?.applicationContext as? MathWizApp
        if (app != null) {
            app.getApplicationScope().launch(Dispatchers.IO) {
                try {
                    if (tag.isNotEmpty()) {
                        crashlytics.setCustomKey("tag", tag)
                    }
                    crashlytics.log(message)
                    exception?.let { crashlytics.recordException(it) }
                } catch (e: Exception) {
                    // Silently fail to prevent crashes
                }
            }
        }
    }

    fun log(message: String) {
        if (!isInitialized || !BuildConfig.ENABLE_CRASH_REPORTING) return
        
        // ✅ FIX #2: Use application scope instead of GlobalScope
        val app = appContext?.applicationContext as? MathWizApp
        if (app != null) {
            app.getApplicationScope().launch(Dispatchers.IO) {
                try {
                    crashlytics.log(message)
                } catch (e: Exception) {
                    // Silently fail to prevent crashes
                }
            }
        }
    }

    fun setCustomKey(key: String, value: String) {
        if (!isInitialized || !BuildConfig.ENABLE_CRASH_REPORTING) return
        
        // ✅ FIX #2: Use application scope instead of GlobalScope
        val app = appContext?.applicationContext as? MathWizApp
        if (app != null) {
            app.getApplicationScope().launch(Dispatchers.IO) {
                try {
                    crashlytics.setCustomKey(key, value)
                } catch (e: Exception) {
                    // Silently fail to prevent crashes
                }
            }
        }
    }

    /**
     * DO NOT USE - Setting user IDs is prohibited for kids apps.
     * This method is disabled to ensure COPPA compliance.
     */
    @Deprecated("Setting user IDs is prohibited for kids apps", level = DeprecationLevel.ERROR)
    fun setUserId(userId: String) {
        // Intentionally disabled for COPPA compliance
        // Kids apps must not collect or transmit personally identifiable information
    }
}
