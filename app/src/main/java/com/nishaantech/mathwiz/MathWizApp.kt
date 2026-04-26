package com.nishaantech.mathwiz

import android.app.Application
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.QuizDataSource
import com.nishaantech.mathwiz.data.QuizRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class MathWizApp : Application() {

    val playerRepository: PlayerRepository by lazy { PlayerRepository(this) }
    val quizRepository: QuizRepository by lazy { QuizRepository(this) }

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        // Seed Room from assets on first launch, then prime the in-memory cache.
        appScope.launch {
            val chapters = quizRepository.getAllChapters()
            QuizDataSource.prime(chapters)
        }
    }
}
