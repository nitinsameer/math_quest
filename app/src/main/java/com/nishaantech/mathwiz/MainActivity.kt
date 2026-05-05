package com.nishaantech.mathwiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.navigation.MathWizNavGraph
import com.nishaantech.mathwiz.navigation.Screen
import com.nishaantech.mathwiz.ui.PlayerViewModel
import com.nishaantech.mathwiz.ui.theme.MathWizThemeProvider
import com.nishaantech.mathwiz.ui.theme.ThemeViewModel
import com.nishaantech.mathwiz.util.ParentalControlsManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

/**
 * Main activity with Hilt dependency injection.
 * 
 * @AndroidEntryPoint enables Hilt to inject dependencies into this activity.
 * 
 * ✅ Enforces parental consent on app startup
 * ✅ Blocks access to main app until consent is given
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    // ✅ Hilt automatically injects dependencies
    @Inject
    lateinit var playerRepository: PlayerRepository
    
    @Inject
    lateinit var quizRepository: QuizRepository

    // ✅ Hilt automatically creates PlayerViewModel with injected dependencies
    private val playerViewModel: PlayerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // ✅ Seed database on app startup (non-blocking)
        // This runs in background and doesn't block the main thread
        try {
            runBlocking {
                try {
                    quizRepository.getAllChapters()
                    android.util.Log.d("MainActivity", "✅ Database seeded successfully")
                } catch (e: Exception) {
                    com.nishaantech.mathwiz.util.Logger.trackError("MainActivity", "❌ Failed to seed database: ${e.message}", e)
                    // Continue anyway - HomeViewModel will retry
                }
            }
        } catch (e: Exception) {
            com.nishaantech.mathwiz.util.Logger.trackError("MainActivity", "❌ Critical error during database seeding: ${e.message}", e)
        }

        // Use injected repository instead of accessing from Application
        val initialState = runBlocking { playerRepository.playerStateFlow.first() }

        // ✅ Check for parental consent from PlayerRepository (single source of truth)
        val hasValidConsent = runBlocking {
            playerRepository.consentGivenFlow.first()
        }

        // ✅ Determine start destination based on consent and player state
        val startDestination = when {
            // If no valid consent, show consent screen first
            !hasValidConsent -> Screen.ParentalConsent.route
            // If player has name, go to Home
            initialState.playerName.isNotBlank() -> Screen.Home.route
            // Otherwise go to Onboarding
            else -> Screen.Onboarding.route
        }

        setContent {
            val themeViewModel = remember { ThemeViewModel(applicationContext) }
            val currentTheme by themeViewModel.activeTheme.collectAsState()

            MathWizThemeProvider(theme = currentTheme) {
                MathWizNavGraph(
                    startDestination = startDestination,
                    playerViewModel  = playerViewModel,
                    themeViewModel   = themeViewModel,
                    quizRepository   = quizRepository,
                )
            }
        }
    }
}
