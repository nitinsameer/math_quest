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

    override fun onCreate() {
        super.onCreate()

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

        // DO NOT initialize Firebase services here - they will be initialized
        // after parental consent is obtained in initializeAnalyticsWithConsent()
        Logger.info("MathWizApp", "⏸️ Firebase services deferred until parental consent")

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
        
        Logger.info("MathWizApp", "✅ MathWiz App initialization complete")
    }

    /**
     * Initialize analytics services after parental consent is obtained.
     * This should be called from the UI after consent is given.
     * 
     * @param analyticsConsent Whether analytics consent was given (optional)
     */
    fun initializeAnalyticsWithConsent(analyticsConsent: Boolean = false) {
        // Only initialize if consent was given and analytics is enabled
        if (analyticsConsent && BuildConfig.ENABLE_ANALYTICS) {
            FirebaseAnalyticsManager.initialize(this)
            Logger.info("MathWizApp", "✅ Firebase Analytics initialized with consent")
            
            // Log session start
            FirebaseAnalyticsManager.logSessionStart()
        } else {
            Logger.info("MathWizApp", "⏸️ Firebase Analytics disabled (no consent or disabled in build)")
        }

        // Initialize Crashlytics only if crash reporting is enabled
        // Note: Crashlytics does not require explicit consent for kids apps if properly configured
        // to not collect personal data, but we initialize it here for consistency
        if (BuildConfig.ENABLE_CRASH_REPORTING) {
            FirebaseCrashlyticsManager.initialize(this)
            Logger.info("MathWizApp", "✅ Firebase Crashlytics initialized")
            
            // Log app initialization
            crashReporter.logCrash(
                exception = Exception("App initialized with consent"),
                tag = "MathWizApp",
                severity = CrashReporter.Severity.INFO,
                context = "Version: ${BuildConfig.VERSION_NAME}, Debug: ${BuildConfig.DEBUG}"
            )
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
     * Cleanup resources when app is terminated.
     * ✅ FIX #12: Properly cleanup SoundManager coroutines
     */
    override fun onTerminate() {
        super.onTerminate()
        
        // Cleanup SoundManager to cancel all pending coroutines
        com.nishaantech.mathwiz.data.SoundManager.cleanup()
        Logger.info("MathWizApp", "✅ SoundManager cleaned up")
        
        Logger.info("MathWizApp", "🛑 MathWiz App terminated")
    }
}
