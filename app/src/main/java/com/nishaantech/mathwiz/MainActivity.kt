package com.nishaantech.mathwiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import com.nishaantech.mathwiz.navigation.MathWizNavGraph
import com.nishaantech.mathwiz.navigation.Screen
import com.nishaantech.mathwiz.ui.theme.MathWizTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repo = (application as MathWizApp).playerRepository

        lifecycleScope.launch {
            val playerState = repo.playerStateFlow.first()
            val startDestination = if (playerState.playerName.isNotBlank()) {
                Screen.Home.route
            } else {
                Screen.Onboarding.route
            }

            setContent {
                MathWizTheme {
                    MathWizNavGraph(startDestination = startDestination)
                }
            }
        }
    }
}
