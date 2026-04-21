package com.nishaantech.mathwiz

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.nishaantech.mathwiz.navigation.MathWizNavGraph
import com.nishaantech.mathwiz.navigation.Screen
import com.nishaantech.mathwiz.ui.PlayerViewModel
import com.nishaantech.mathwiz.ui.theme.MathWizTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    private val playerViewModel: PlayerViewModel by viewModels {
        PlayerViewModel.factory(application as MathWizApp)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)

        val repo = (application as MathWizApp).playerRepository
        val initialState = runBlocking { repo.playerStateFlow.first() }
        val startDestination = if (initialState.playerName.isNotBlank()) {
            Screen.Home.route
        } else {
            Screen.Onboarding.route
        }

        setContent {
            val playerState by playerViewModel.playerState.collectAsState()
            val isDark by playerViewModel.isDarkMode.collectAsState()
            val systemDark = isSystemInDarkTheme()

            // Wait for DataStore to emit the real saved state before syncing dark mode.
            // playerState starts as PlayerState() (the default), then DataStore emits
            // the actual persisted value. We use isStateReady from the ViewModel to
            // know when the first real emission has arrived.
            val isStateReady by playerViewModel.isStateReady.collectAsState()

            LaunchedEffect(systemDark, isStateReady) {
                if (isStateReady && !playerState.darkModeManual) {
                    playerViewModel.setDarkMode(enabled = systemDark, manual = false)
                }
            }

            MathWizTheme(darkTheme = isDark) {
                val view = LocalView.current
                SideEffect {
                    val window = (view.context as Activity).window
                    WindowCompat.getInsetsController(window, view)
                        .isAppearanceLightStatusBars = !isDark
                }
                MathWizNavGraph(
                    startDestination = startDestination,
                    playerViewModel  = playerViewModel,
                )
            }
        }
    }
}
