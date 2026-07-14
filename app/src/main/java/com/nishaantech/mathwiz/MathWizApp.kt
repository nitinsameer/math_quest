package com.nishaantech.mathwiz

import android.app.Application
import android.util.Log
import androidx.preference.PreferenceManager
import com.nishaantech.mathwiz.util.CrashReporter
import com.nishaantech.mathwiz.util.FirebaseAnalyticsManager
import com.nishaantech.mathwiz.util.FirebaseCrashlyticsManager
import com.nishaantech.mathwiz.util.Logger
import com.nishaantech.mathwiz.util.ParentalControlsManager
import com.nishaantech.mathwiz.util.PerformanceMonitor
import com.nishaantech.mathwiz.util.TamperDetectionManager
import com.nishaantech.mathwiz.util.CertificatePinningManager
import com.nishaantech.mathwiz.data.db.VersionMigrationManager
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

/**
 * Application class with Hilt dependency injection.
 * 
 * Hilt automatically provides:
 * - QuizRepository
 * - PlayerRepository
 * - DailyChallengeManager
 * - QuizDatabase
 * 
 * All dependencies are injected into ViewModels automatically.
 * 
 * Initialization:
 * - Crash reporting setup
 * - Global exception handler for uncaught exceptions
 * - Parental controls manager initialization
 * - Logger initialization
 * - Performance monitoring initialization
 * - Database migration logging
 * - Analytics initialization (if enabled in BuildConfig)
 */
@HiltAndroidApp
class MathWizApp : Application() {

    private lateinit var crashReporter: CrashReporter
    private lateinit var parentalControlsManager: ParentalControlsManager
    private lateinit var performanceMonitor: PerformanceMonitor
    
    // ✅ FIX #2: Application-level coroutine scope for Firebase operations
    // Uses SupervisorJob so one failed coroutine doesn't cancel others
    // Uses Dispatchers.IO for background operations
    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        
        // ✅ DEBUG: Add StrictMode to catch main thread I/O in debug builds
        if (BuildConfig.DEBUG) {
            enableStrictMode()
        }

        // ✅ SHOULD FIX #2: Track startup performance
        val startupStartTime = System.currentTimeMillis()

        // Initialize logger first (needed by other systems)
        Logger.info("MathWizApp", "🚀 Starting MathWiz App initialization...")

        // Perform security checks
        val securityCheckResult = TamperDetectionManager.performSecurityCheck(this)
        TamperDetectionManager.logSecurityCheckResults(securityCheckResult)
        
        if (!securityCheckResult.isSafe && BuildConfig.DEBUG) {
            Logger.warning("MathWizApp", "⚠️ Security threats detected in debug build")
        }

        // Initialize certificate pinning
        CertificatePinningManager.logCertificatePinningInfo()

        // ✅ Firebase is disabled by default in AppModule.provideFirebaseAnalytics()
        // It will be enabled after parental consent is obtained in ParentalConsentScreen
        Logger.info("MathWizApp", "⏸️ Firebase services disabled by default (will be enabled after parental consent)")
        
        // ✅ DEBUG: Initialize FirebaseAnalyticsManager for testing in debug builds
        if (BuildConfig.DEBUG) {
            FirebaseAnalyticsManager.initialize(this)
            Logger.info("MathWizApp", "✅ FirebaseAnalyticsManager initialized for testing (debug build)")
        }

        // Initialize crash reporter (local only, no network)
        crashReporter = CrashReporter(this)
        Logger.info("MathWizApp", "✅ Crash reporter initialized")
        
        // Initialize parental controls manager
        parentalControlsManager = ParentalControlsManager(this)
        Logger.info("MathWizApp", "✅ Parental controls manager initialized")
        
        // Initialize performance monitor
        performanceMonitor = PerformanceMonitor(this)
        Logger.info("MathWizApp", "✅ Performance monitor initialized")
        
        // ✅ PHASE 3: Initialize SessionManager
        val prefs = PreferenceManager.getDefaultSharedPreferences(this)
        com.nishaantech.mathwiz.util.SessionManager.initialize(prefs)
        com.nishaantech.mathwiz.util.SessionManager.startSession()
        Logger.info("MathWizApp", "✅ SessionManager initialized and session started")
        
        // ✅ FIX #12: Initialize SoundManager with proper coroutine scope
        com.nishaantech.mathwiz.data.SoundManager.initialize()
        Logger.info("MathWizApp", "✅ SoundManager initialized")
        
        // Log version migration info
        val versionManager = VersionMigrationManager()
        versionManager.logVersionInfo(VersionMigrationManager.CURRENT_VERSION)
        
        // ✅ PHASE 2: Track retention events (first_open, returned_day_1/7/30)
        applicationScope.launch {
            trackRetentionMetrics()
        }
        
        // Set up global exception handler for uncaught exceptions
        setupGlobalExceptionHandler()
        
        // ✅ SHOULD FIX #2: Log startup performance
        val startupTotalTime = System.currentTimeMillis() - startupStartTime
        Logger.info("MathWizApp", "✅ MathWiz App initialization complete in ${startupTotalTime}ms")
        
        // ✅ PHASE 7: Send startup performance to Firebase
        performanceMonitor.logAppStartup(startupTotalTime)
        
        if (startupTotalTime > 3000) {
            Logger.warning("MathWizApp", "⚠️ Slow startup detected: ${startupTotalTime}ms (target: <3000ms)")
        }
    }

    /**
     * ✅ ANR PREVENTION: Enable StrictMode in debug builds
     * Detects main thread I/O and crashes app to alert developer
     */
    private fun enableStrictMode() {
        try {
            android.os.StrictMode.setThreadPolicy(
                android.os.StrictMode.ThreadPolicy.Builder()
                    .detectDiskReads()
                    .detectDiskWrites()
                    .detectNetwork()
                    .penaltyLog()
                    .penaltyFlashScreen()
                    .build()
            )
            android.os.StrictMode.setVmPolicy(
                android.os.StrictMode.VmPolicy.Builder()
                    .detectLeakedSqlLiteObjects()
                    .detectLeakedClosableObjects()
                    .penaltyLog()
                    .build()
            )
            Logger.info("MathWizApp", "✅ StrictMode enabled for ANR detection")
        } catch (e: Exception) {
            Logger.warning("MathWizApp", "⚠️ Failed to enable StrictMode: ${e.message}")
        }
    }

    /**
     * Set up global exception handler to catch uncaught exceptions
     */
    private fun setupGlobalExceptionHandler() {
        val defaultHandler = Thread.getDefaultUncaughtExceptionHandler()
        
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            // Log the crash
            if (BuildConfig.ENABLE_CRASH_REPORTING) {
                try {
                    crashReporter.logCrash(
                        exception = throwable,
                        tag = "UncaughtException",
                        severity = CrashReporter.Severity.CRITICAL,
                        context = "Thread: ${thread.name}"
                    )
                } catch (e: Exception) {
                    Log.e("MathWizApp", "Failed to log crash", e)
                }
            }
            
            // Call the default handler to ensure normal crash behavior
            defaultHandler?.uncaughtException(thread, throwable)
        }
    }
    
    /**
     * ✅ PHASE 2: Track retention metrics
     * - first_open: Fire only on very first app launch
     * - user_returned_day_1: Fire 24h after first open
     * - user_returned_day_7: Fire 7 days after first open
     * - user_returned_day_30: Fire 30 days after first open
     */
    private suspend fun trackRetentionMetrics() {
        try {
            // Get PlayerRepository via Hilt (requires dependency)
            val playerRepo = dagger.hilt.android.EntryPointAccessors
                .fromApplication<com.nishaantech.mathwiz.di.RepositoryProvider>(this)
                .playerRepository()
            
            // Track first_open
            if (!playerRepo.hasFirstOpenFired()) {
                FirebaseAnalyticsManager.logEvent("first_open", mapOf(
                    "app_version" to BuildConfig.VERSION_NAME
                ))
                playerRepo.markFirstOpenFired()
                Logger.info("MathWizApp", "📊 first_open event fired")
            }
            
            // Save current open date
            playerRepo.saveLastOpenDate()
            
            // Check for retention milestones (D1, D7, D30)
            val daysSinceLastOpen = playerRepo.daysSinceLastOpen()
            
            // D1 Retention (exactly 1 day)
            if (daysSinceLastOpen >= 1 && !playerRepo.hasRetentionD1Fired()) {
                FirebaseAnalyticsManager.logEvent("user_returned_day_1")
                playerRepo.markRetentionD1Fired()
                Logger.info("MathWizApp", "📊 user_returned_day_1 event fired")
            }
            
            // D7 Retention (exactly 7 days)
            if (daysSinceLastOpen >= 7 && !playerRepo.hasRetentionD7Fired()) {
                FirebaseAnalyticsManager.logEvent("user_returned_day_7")
                playerRepo.markRetentionD7Fired()
                Logger.info("MathWizApp", "📊 user_returned_day_7 event fired")
            }
            
            // D30 Retention (exactly 30 days)
            if (daysSinceLastOpen >= 30 && !playerRepo.hasRetentionD30Fired()) {
                FirebaseAnalyticsManager.logEvent("user_returned_day_30")
                playerRepo.markRetentionD30Fired()
                Logger.info("MathWizApp", "📊 user_returned_day_30 event fired")
            }
        } catch (e: Exception) {
            Logger.trackError("MathWizApp", "Error tracking retention metrics: ${e.message}", e)
        }
    }

    /**
     * Get the parental controls manager instance
     */
    fun getParentalControlsManager(): ParentalControlsManager = parentalControlsManager

    /**
     * Get the performance monitor instance
     */
    fun getPerformanceMonitor(): PerformanceMonitor = performanceMonitor
    
    /**
     * Get the application-level coroutine scope for Firebase operations
     * ✅ FIX #2: Provides proper lifecycle management for background tasks
     */
    fun getApplicationScope(): CoroutineScope = applicationScope

    /**
     * Cleanup resources when app is terminated.
     * ✅ FIX #12: Properly cleanup SoundManager coroutines
     * ✅ FIX #2: Cancel application scope to prevent memory leaks
     */
    override fun onTerminate() {
        super.onTerminate()
        
        // ✅ PHASE 3: End session tracking
        com.nishaantech.mathwiz.util.SessionManager.endSession()
        Logger.info("MathWizApp", "✅ Session ended")
        
        // Cancel application scope to stop all pending Firebase operations
        applicationScope.cancel()
        Logger.info("MathWizApp", "✅ Application scope cancelled")
        
        // Cleanup SoundManager to cancel all pending coroutines
        com.nishaantech.mathwiz.data.SoundManager.cleanup()
        Logger.info("MathWizApp", "✅ SoundManager cleaned up")
        
        Logger.info("MathWizApp", "🛑 MathWiz App terminated")
    }
}
