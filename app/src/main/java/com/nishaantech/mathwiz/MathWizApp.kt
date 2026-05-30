package com.nishaantech.mathwiz

import android.app.Application
import android.util.Log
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

        // Initialize crash reporter (local only, no network)
        crashReporter = CrashReporter(this)
        Logger.info("MathWizApp", "✅ Crash reporter initialized")
        
        // Initialize parental controls manager
        parentalControlsManager = ParentalControlsManager(this)
        Logger.info("MathWizApp", "✅ Parental controls manager initialized")
        
        // Initialize performance monitor
        performanceMonitor = PerformanceMonitor(this)
        Logger.info("MathWizApp", "✅ Performance monitor initialized")
        
        // ✅ FIX #12: Initialize SoundManager with proper coroutine scope
        com.nishaantech.mathwiz.data.SoundManager.initialize()
        Logger.info("MathWizApp", "✅ SoundManager initialized")
        
        // Log version migration info
        val versionManager = VersionMigrationManager()
        versionManager.logVersionInfo(VersionMigrationManager.CURRENT_VERSION)
        
        // Set up global exception handler for uncaught exceptions
        setupGlobalExceptionHandler()
        
        // ✅ SHOULD FIX #2: Log startup performance
        val startupTotalTime = System.currentTimeMillis() - startupStartTime
        Logger.info("MathWizApp", "✅ MathWiz App initialization complete in ${startupTotalTime}ms")
        
        if (startupTotalTime > 3000) {
            Logger.warning("MathWizApp", "⚠️ Slow startup detected: ${startupTotalTime}ms (target: <3000ms)")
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
        
        // Cancel application scope to stop all pending Firebase operations
        applicationScope.cancel()
        Logger.info("MathWizApp", "✅ Application scope cancelled")
        
        // Cleanup SoundManager to cancel all pending coroutines
        com.nishaantech.mathwiz.data.SoundManager.cleanup()
        Logger.info("MathWizApp", "✅ SoundManager cleaned up")
        
        Logger.info("MathWizApp", "🛑 MathWiz App terminated")
    }
}
