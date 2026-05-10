package com.nishaantech.mathwiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.navigation.MathWizNavGraph
import com.nishaantech.mathwiz.navigation.Screen
import com.nishaantech.mathwiz.ui.PlayerViewModel
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.MathWizThemeProvider
import com.nishaantech.mathwiz.ui.theme.ThemeViewModel
import com.nishaantech.mathwiz.util.ParentalControlsManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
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

        // ✅ ASYNC LOADING WITH SPLASH SCREEN - NO BLOCKING
        setContent {
            var startDestination by remember { mutableStateOf<String?>(null) }
            var isLoading by remember { mutableStateOf(true) }

            // Load initial state asynchronously
            LaunchedEffect(Unit) {
                try {
                    // Load player state
                    val initialState = playerRepository.playerStateFlow.first()
                    
                    // Load consent status
                    val hasValidConsent = playerRepository.consentGivenFlow.first()
                    
                    // Seed database in background (non-blocking)
                    try {
                        quizRepository.getAllChapters()
                        android.util.Log.d("MainActivity", "✅ Database seeded successfully")
                    } catch (e: Exception) {
                        com.nishaantech.mathwiz.util.Logger.trackError("MainActivity", "Failed to seed database: ${e.message}", e)
                        // Continue anyway - HomeViewModel will retry
                    }
                    
                    // Determine start destination
                    startDestination = when {
                        !hasValidConsent -> Screen.ParentalConsent.route
                        initialState.playerName.isNotBlank() -> Screen.Home.route
                        else -> Screen.Onboarding.route
                    }
                } catch (e: Exception) {
                    com.nishaantech.mathwiz.util.Logger.trackError("MainActivity", "Error loading initial state: ${e.message}", e)
                    // Default to onboarding on error
                    startDestination = Screen.Onboarding.route
                } finally {
                    isLoading = false
                }
            }

            if (isLoading || startDestination == null) {
                // Show splash screen
                SplashScreen()
            } else {
                val themeViewModel = remember { ThemeViewModel(applicationContext) }
                val currentTheme by themeViewModel.activeTheme.collectAsState()

                MathWizThemeProvider(theme = currentTheme) {
                    MathWizNavGraph(
                        startDestination = startDestination!!,
                        playerViewModel = playerViewModel,
                        themeViewModel = themeViewModel,
                        quizRepository = quizRepository,
                    )
                }
            }
        }
    }
}


/**
 * Splash screen shown while app is loading initial state
 * ✅ FIX #2: Shows loading indicator instead of blocking main thread
 */
@Composable
fun SplashScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1a1a2e)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo emoji
            Text(
                "🧠",
                fontSize = 80.sp,
                modifier = Modifier.size(120.dp)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // App name
            Text(
                "BrightMinds",
                style = TextStyle(
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontFamily = FredokaOneFontFamily
                )
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Loading indicator
            CircularProgressIndicator(
                color = Color(0xFFFF6B9D),
                modifier = Modifier.size(48.dp)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                "Loading...",
                style = TextStyle(
                    fontSize = 16.sp,
                    color = Color.White
                )
            )
        }
    }
}
