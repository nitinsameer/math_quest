package com.nishaantech.englishquest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.nishaantech.englishquest.navigation.NavGraph
import com.nishaantech.englishquest.ui.theme.EnglishQuestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EnglishQuestTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}
