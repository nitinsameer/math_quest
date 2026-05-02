package com.nishaantech.mathwiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.nishaantech.mathwiz.navigation.MathWizNavGraph
import com.nishaantech.mathwiz.navigation.Screen
import com.nishaantech.mathwiz.ui.PlayerViewModel
import com.nishaantech.mathwiz.ui.theme.MathWizThemeProvider
import com.nishaantech.mathwiz.ui.theme.ThemeViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    private val playerViewModel: PlayerViewModel by viewModels {
        PlayerViewModel.factory(application as MathWizApp)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repo = (application as MathWizApp).playerRepository
        val initialState   = runBlocking { repo.playerStateFlow.first() }
        val consentGiven   = runBlocking { repo.consentGivenFlow.first() }

        val startDestination = when {
            initialState.playerName.isNotBlank() -> Screen.Home.route
            consentGiven                         -> Screen.Onboarding.route
            else                                 -> Screen.ParentalConsent.route
        }

        setContent {
            val themeViewModel = remember { ThemeViewModel(applicationContext) }
            val currentTheme by themeViewModel.activeTheme.collectAsState()

            MathWizThemeProvider(theme = currentTheme) {
                MathWizNavGraph(
                    startDestination = startDestination,
                    playerViewModel  = playerViewModel,
                    themeViewModel   = themeViewModel,
                )
            }
        }
    }
}
