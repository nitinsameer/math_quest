package com.nishaantech.englishquest

import android.app.Application
import com.nishaantech.englishquest.data.GameRepository
import com.nishaantech.englishquest.data.ParentGate
import com.nishaantech.englishquest.data.SoundSettings
import com.nishaantech.englishquest.data.StreakManager
import com.nishaantech.englishquest.model.LevelConfigData
import com.nishaantech.englishquest.model.LevelLoader
import com.nishaantech.englishquest.model.WorldData
import com.nishaantech.englishquest.model.WorldLoader

class EnglishQuestApp : Application() {

    override fun onCreate() {
        super.onCreate()
        // Both loaders must run before any ViewModel accesses WorldData or LevelConfigData.
        // GameRepository is a Kotlin object (lazy singleton) so it initialises only when
        // first accessed — by then these two calls will have completed.
        WorldData.init(WorldLoader.load(this))
        LevelConfigData.init(LevelLoader.load(this))
        StreakManager.init(this)
        SoundSettings.init(this)
        ParentGate.init(this)

        // Load persisted progress (best-effort) and ensure streak is synced from prefs.
        GameRepository.init(this)
        GameRepository.refreshStreak()
    }
}
