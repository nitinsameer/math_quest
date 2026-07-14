package com.nishaantech.mathwiz.di

import android.content.Context
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.nishaantech.mathwiz.data.DailyChallengeManager
import com.nishaantech.mathwiz.data.EncryptedDataStoreManager
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.data.db.QuizDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module that provides application-level dependencies.
 * 
 * All dependencies are scoped to @Singleton, meaning they live for the entire app lifecycle.
 * This replaces the manual lazy initialization in MathWizApp.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    /**
     * Provides the Room database instance.
     * Singleton ensures only one database instance exists.
     */
    @Provides
    @Singleton
    fun provideQuizDatabase(
        @ApplicationContext context: Context
    ): QuizDatabase {
        return QuizDatabase.getInstance(context)
    }

    /**
     * Provides the QuizRepository.
     * Depends on Context for asset loading and database seeding.
     */
    @Provides
    @Singleton
    fun provideQuizRepository(
        @ApplicationContext context: Context
    ): QuizRepository {
        return QuizRepository(context)
    }

    /**
     * Provides the EncryptedDataStoreManager.
     * Handles all encrypted data storage with AES-256-GCM encryption.
     */
    @Provides
    @Singleton
    fun provideEncryptedDataStoreManager(
        @ApplicationContext context: Context
    ): EncryptedDataStoreManager {
        return EncryptedDataStoreManager(context)
    }

    /**
     * Provides the PlayerRepository.
     * Depends on Context and EncryptedDataStoreManager for secure data storage.
     */
    @Provides
    @Singleton
    fun providePlayerRepository(
        @ApplicationContext context: Context,
        encryptedDataStoreManager: EncryptedDataStoreManager
    ): PlayerRepository {
        return PlayerRepository(context, encryptedDataStoreManager)
    }

    /**
     * Provides the DailyChallengeManager.
     * Depends on Context and QuizRepository.
     */
    @Provides
    @Singleton
    fun provideDailyChallengeManager(
        @ApplicationContext context: Context,
        quizRepository: QuizRepository
    ): DailyChallengeManager {
        return DailyChallengeManager(context, quizRepository)
    }

    /**
     * Provides Firebase Analytics instance.
     * ✅ DEBUG: Enabled for testing - normally disabled until parental consent
     * This ensures COPPA compliance (no data collection without consent)
     */
    @Provides
    @Singleton
    fun provideFirebaseAnalytics(
        @ApplicationContext context: Context
    ): FirebaseAnalytics {
        val analytics = FirebaseAnalytics.getInstance(context)
        // ✅ DEBUG: Enable for testing in debug builds
        if (com.nishaantech.mathwiz.BuildConfig.DEBUG) {
            analytics.setAnalyticsCollectionEnabled(true)
        } else {
            analytics.setAnalyticsCollectionEnabled(false)
        }
        return analytics
    }

    /**
     * Provides Firebase Crashlytics instance.
     * ✅ DISABLED BY DEFAULT - Only enabled after parental consent
     * This ensures COPPA compliance (no data collection without consent)
     */
    @Provides
    @Singleton
    fun provideFirebaseCrashlytics(): FirebaseCrashlytics {
        val crashlytics = FirebaseCrashlytics.getInstance()
        // ✅ Disable crashlytics by default - will be enabled after parental consent
        crashlytics.setCrashlyticsCollectionEnabled(false)
        return crashlytics
    }
}

/**
 * ✅ PHASE 2: Hilt entry point for accessing repositories from MathWizApp
 * Used for tracking retention metrics during app initialization
 */
@dagger.hilt.EntryPoint
@dagger.hilt.InstallIn(dagger.hilt.components.SingletonComponent::class)
interface RepositoryProvider {
    fun playerRepository(): PlayerRepository
}
