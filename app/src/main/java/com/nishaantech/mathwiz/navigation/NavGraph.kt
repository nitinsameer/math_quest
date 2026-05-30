package com.nishaantech.mathwiz.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navOptions
import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import com.nishaantech.mathwiz.ui.PlayerViewModel
import com.nishaantech.mathwiz.ui.badges.BadgesScreen
import com.nishaantech.mathwiz.ui.chapterdetail.ChapterDetailScreen
import com.nishaantech.mathwiz.ui.components.LevelUpDialog
import com.nishaantech.mathwiz.ui.dailychallenge.DailyChallengeCompletionScreen
import com.nishaantech.mathwiz.ui.dailychallenge.DailyChallengeQuizScreen
import com.nishaantech.mathwiz.ui.dailychallenge.DailyChallengeResultScreen
import com.nishaantech.mathwiz.ui.dailychallenge.DailyChallengeScreen
import com.nishaantech.mathwiz.ui.home.HomeScreen
import com.nishaantech.mathwiz.ui.onboarding.OnboardingScreen
import com.nishaantech.mathwiz.ui.onboarding.ParentalConsentScreen
import com.nishaantech.mathwiz.ui.parent.ParentDashboardScreen
import com.nishaantech.mathwiz.ui.practice.PracticeModeScreen
import com.nishaantech.mathwiz.ui.profile.ProfileScreen
import com.nishaantech.mathwiz.ui.progress.ProgressScreen
import com.nishaantech.mathwiz.ui.quiz.QuizScreen
import com.nishaantech.mathwiz.ui.result.ResultScreen
import com.nishaantech.mathwiz.ui.subject.SubjectScreen
import androidx.compose.material3.MaterialTheme

@Composable
fun MathWizNavGraph(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.ParentalConsent.route,  // ✅ FIX #1: Start with consent screen
    modifier: Modifier = Modifier,
    playerViewModel: PlayerViewModel,
    themeViewModel: com.nishaantech.mathwiz.ui.theme.ThemeViewModel,
    quizRepository: QuizRepository,
) {

    val currentEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentEntry?.destination?.route
    val context = LocalContext.current

    val bottomNavRoutes = remember {
        setOf(
            Screen.Home.route,
            Screen.DailyChallenge.route,
            Screen.Progress.route,
            Screen.Profile.route,
        )
    }

    CompositionLocalProvider(LocalPlayerViewModel provides playerViewModel) {
    val theme = com.nishaantech.mathwiz.ui.theme.LocalAppTheme.current
    
    // ✅ FIX #1: Check if consent already given, skip to onboarding if so
    val consentGiven by playerViewModel.consentGiven.collectAsState(initial = false)
    val playerState by playerViewModel.playerState.collectAsState()
    
    LaunchedEffect(consentGiven, playerState.playerName) {
        // If consent given and player name set, go to home
        if (consentGiven && playerState.playerName.isNotEmpty()) {
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.ParentalConsent.route) { inclusive = true }
            }
        }
        // If consent given but no player name, go to onboarding
        else if (consentGiven && playerState.playerName.isEmpty()) {
            navController.navigate(Screen.Onboarding.route) {
                popUpTo(Screen.ParentalConsent.route) { inclusive = true }
            }
        }
    }
    
    // ÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚Â
    // LEVEL UP DIALOG - Shows celebration when player levels up
    // ÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚Â
    var showLevelUpDialog by remember { androidx.compose.runtime.mutableStateOf(false) }
    var levelUpValue by remember { androidx.compose.runtime.mutableIntStateOf(0) }
    
    androidx.compose.runtime.LaunchedEffect(Unit) {
        playerViewModel.levelUpEvent.collect { newLevel ->
            levelUpValue = newLevel
            showLevelUpDialog = true
        }
    }
    
    if (showLevelUpDialog) {
        com.nishaantech.mathwiz.ui.components.LevelUpDialog(
            level = levelUpValue,
            onDismiss = { showLevelUpDialog = false }
        )
    }
    // ÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚ÂÃƒÂ¢Ã¢â‚¬Â¢Ã‚Â
    
    Scaffold(
        modifier = modifier,
        containerColor = theme.colors.bgPrimary,
        bottomBar = {
            AnimatedVisibility(
                visible = currentRoute in bottomNavRoutes,
                enter = slideInVertically { fullHeight -> fullHeight },
                exit  = slideOutVertically { fullHeight -> fullHeight },
            ) {
                BottomNavBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        // Extract base route (without parameters) for comparison
                        val currentBaseRoute = currentRoute?.substringBefore("/{") ?: ""
                        val targetBaseRoute = route.substringBefore("/{")
                        
                        // Only skip navigation if we're already on the exact same base route
                        val isAlreadyOnRoute = currentBaseRoute == targetBaseRoute
                        
                        if (!isAlreadyOnRoute) {
                            try {
                                // FIX: Use proper navigation with back stack management
                                // This prevents duplicate screens and ensures clean navigation
                                navController.navigate(route, navOptions {
                                    popUpTo(Screen.Home.route) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                })
                            } catch (e: Exception) {
                                // FIX: Add error handling for navigation failures
                                com.nishaantech.mathwiz.util.Logger.trackError(
                                    "BottomNav",
                                    "Navigation failed to $route from $currentRoute",
                                    e
                                )
                            }
                        }
                    },
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController    = navController,
            startDestination = startDestination,
            modifier         = Modifier.padding(innerPadding),
            enterTransition  = {
                slideInHorizontally(tween(300)) { it } + fadeIn(tween(300))
            },
            exitTransition   = {
                slideOutHorizontally(tween(300)) { -it / 3 } + fadeOut(tween(150))
            },
            popEnterTransition  = {
                slideInHorizontally(tween(300)) { -it / 3 } + fadeIn(tween(300))
            },
            popExitTransition   = {
                slideOutHorizontally(tween(300)) { it } + fadeOut(tween(150))
            },
        ) {

            // ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ Parental Consent (COPPA/GDPR Compliance) ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬
            composable(
                route          = Screen.ParentalConsent.route,
                enterTransition = { fadeIn(tween(400)) },
                exitTransition  = { fadeOut(tween(300)) },
            ) {
                ParentalConsentScreen(
                    onConsentGiven = {
                        // After consent, check if player has name
                        val playerState = playerViewModel.playerState.value
                        val nextDestination = if (playerState.playerName.isNotBlank()) {
                            Screen.Home.route
                        } else {
                            Screen.Onboarding.route
                        }
                        navController.navigate(nextDestination) {
                            popUpTo(Screen.ParentalConsent.route) { inclusive = true }
                        }
                    }
                )
            }

            // ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ Onboarding (2 Feature Slides + Login with Consent) ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬
            composable(
                route          = Screen.Onboarding.route,
                enterTransition = { fadeIn(tween(400)) },
                exitTransition  = { fadeOut(tween(300)) },
            ) {
                OnboardingScreen(
                    onComplete = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    },
                )
            }

            // ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ Home ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬
            composable(
                route            = Screen.Home.route,
                enterTransition  = { fadeIn(tween(220)) },
                exitTransition   = { fadeOut(tween(150)) },
                popEnterTransition  = { fadeIn(tween(220)) },
                popExitTransition   = { fadeOut(tween(150)) },
            ) {
                HomeScreen(
                    onChapterClick = { subjectName ->
                        navController.navigate(Screen.Subject.createRoute(subjectName))
                    },
                    onDailyChallengeClick = {
                        navController.navigate(Screen.DailyChallenge.route)
                    },
                    onBadgesClick = { navController.navigate(Screen.Badges.route) },
                )
            }

            // ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ Daily Challenge ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬
            composable(
                route            = Screen.DailyChallenge.route,
                enterTransition  = { fadeIn(tween(220)) },
                exitTransition   = { fadeOut(tween(150)) },
                popEnterTransition  = { fadeIn(tween(220)) },
                popExitTransition   = { fadeOut(tween(150)) },
            ) {
                DailyChallengeScreen(
                    onChallengeStart = { challengeId ->
                        navController.navigate(
                            Screen.DailyChallengeQuiz.createRoute(challengeId)
                        )
                    },
                    onViewResults = { challengeId ->
                        navController.navigate(
                            Screen.DailyChallengeResult.createRoute(challengeId)
                        )
                    },
                )
            }

            // ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ Daily Challenge Quiz ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬
            composable(
                route     = Screen.DailyChallengeQuiz.route,
                arguments = listOf(
                    navArgument(Screen.DailyChallengeQuiz.ARG_CHALLENGE_ID) {
                        type = NavType.StringType
                    },
                ),
                enterTransition  = { slideInVertically(tween(380)) { it / 4 } + fadeIn(tween(380)) },
                popExitTransition = { slideOutVertically(tween(280)) { it / 4 } + fadeOut(tween(200)) },
            ) { backStackEntry ->
                val challengeId = backStackEntry.arguments?.getString(Screen.DailyChallengeQuiz.ARG_CHALLENGE_ID) ?: ""
                DailyChallengeQuizScreen(
                    onFinish = { score, correct, total ->
                        // Calculate stars based on performance
                        val stars = when {
                            correct == total -> 3
                            correct >= (total * 0.66).toInt() -> 2
                            correct >= (total * 0.33).toInt() -> 1
                            else -> 0
                        }
                        // Navigate to completion screen with celebration
                        navController.navigate(
                            Screen.DailyChallengeCompletion.createRoute(score, correct, total, stars)
                        ) {
                            popUpTo(Screen.DailyChallengeQuiz.route) { inclusive = true }
                        }
                    },
                    onBack = { 
                        // ÃƒÂ¢Ã…â€œÃ¢â‚¬Â¦ FIX: Simple pop back for natural navigation
                        navController.popBackStack() 
                    },
                )
            }

            // ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ Daily Challenge Result ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬
            composable(
                route     = Screen.DailyChallengeResult.route,
                arguments = listOf(
                    navArgument(Screen.DailyChallengeResult.ARG_CHALLENGE_ID) {
                        type = NavType.StringType
                    },
                ),
                enterTransition  = { slideInVertically(tween(380)) { it / 4 } + fadeIn(tween(380)) },
                popExitTransition = { slideOutVertically(tween(280)) { it / 4 } + fadeOut(tween(200)) },
            ) {
                DailyChallengeResultScreen(
                    onBack = {
                        // ÃƒÂ¢Ã…â€œÃ¢â‚¬Â¦ FIX: Use simple popBackStack for natural back navigation
                        // If pop fails, explicitly navigate to Daily Challenge screen
                        if (!navController.popBackStack()) {
                            navController.navigate(Screen.DailyChallenge.route) {
                                popUpTo(Screen.Home.route) { inclusive = false }
                                launchSingleTop = true
                            }
                        }
                    },
                )
            }

            // ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ Daily Challenge Completion (Celebration Screen) ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬ÃƒÂ¢Ã¢â‚¬ÂÃ¢â€šÂ¬
            composable(
                route     = Screen.DailyChallengeCompletion.route,
                arguments = listOf(
                    navArgument(Screen.DailyChallengeCompletion.ARG_SCORE) { type = NavType.IntType },
                    navArgument(Screen.DailyChallengeCompletion.ARG_CORRECT) { type = NavType.IntType },
                    navArgument(Screen.DailyChallengeCompletion.ARG_TOTAL) { type = NavType.IntType },
                    navArgument(Screen.DailyChallengeCompletion.ARG_STARS) { type = NavType.IntType },
                ),
                enterTransition  = { slideInVertically(tween(380)) { it / 4 } + fadeIn(tween(380)) },
                popExitTransition = { slideOutVertically(tween(280)) { it / 4 } + fadeOut(tween(200)) },
            ) { backStackEntry ->
                val score = backStackEntry.arguments?.getInt(Screen.DailyChallengeCompletion.ARG_SCORE) ?: 0
                val correct = backStackEntry.arguments?.getInt(Screen.DailyChallengeCompletion.ARG_CORRECT) ?: 0
                val total = backStackEntry.arguments?.getInt(Screen.DailyChallengeCompletion.ARG_TOTAL) ?: 0
                val stars = backStackEntry.arguments?.getInt(Screen.DailyChallengeCompletion.ARG_STARS) ?: 0

                DailyChallengeCompletionScreen(
                    score = score,
                    correct = correct,
                    total = total,
                    stars = stars,
                    onContinue = {
                        // Navigate back to DailyChallenge screen
                        navController.navigate(Screen.DailyChallenge.route) {
                            popUpTo(Screen.DailyChallenge.route) { inclusive = false }
                            launchSingleTop = true
                        }
                    },
                )
            }

            // ════════════════════════════════════════════════════════════════════════════════════
            // ──────────── Progress ──────────────
            // ════════════════════════════════════════════════════════════════════════════════════
            composable(
                route            = Screen.Progress.route,
                enterTransition  = { fadeIn(tween(220)) },
                exitTransition   = { fadeOut(tween(150)) },
                popEnterTransition  = { fadeIn(tween(220)) },
                popExitTransition   = { fadeOut(tween(150)) },
            ) {
                ProgressScreen(
                    onChapterClick = { chapterId ->
                        navController.navigate(Screen.ChapterDetail.createRoute(chapterId))
                    },
                )
            }

            // ════════════════════════════════════════════════════════════════════════════════════
            // ──────────── Profile ──────────────
            // ════════════════════════════════════════════════════════════════════════════════════
            composable(
                route            = Screen.Profile.route,
                enterTransition  = { fadeIn(tween(220)) },
                exitTransition   = { fadeOut(tween(150)) },
                popEnterTransition  = { fadeIn(tween(220)) },
                popExitTransition   = { fadeOut(tween(150)) },
            ) {
                ProfileScreen(
                    onBadgesClick = {
                        navController.navigate(Screen.Badges.route)
                    },
                    onParentDashboardClick = {
                        navController.navigate(Screen.ParentDashboard.route)
                    },
                    themeViewModel = themeViewModel,
                )
            }

            // ════════════════════════════════════════════════════════════════════════════════════
            // ──────────── Subject (from Home or Progress) ──────────────
            // ════════════════════════════════════════════════════════════════════════════════════
            composable(
                route     = Screen.Subject.route,
                arguments = listOf(
                    navArgument(Screen.Subject.ARG_SUBJECT_NAME) {
                        type = NavType.StringType
                    },
                ),
                enterTransition  = { slideInHorizontally(tween(300)) { it } + fadeIn(tween(300)) },
                exitTransition   = { slideOutHorizontally(tween(300)) { -it / 3 } + fadeOut(tween(150)) },
                popEnterTransition  = { slideInHorizontally(tween(300)) { -it / 3 } + fadeIn(tween(300)) },
                popExitTransition   = { slideOutHorizontally(tween(300)) { it } + fadeOut(tween(150)) },
            ) { backStackEntry ->
                val subjectName = backStackEntry.arguments?.getString(Screen.Subject.ARG_SUBJECT_NAME) ?: ""
                
                // ✅ FIX #6: Validate navigation arguments before using them
                if (subjectName.isEmpty()) {
                    com.nishaantech.mathwiz.util.Logger.error("NavGraph", "CRITICAL: Subject route missing subjectName argument")
                    navController.popBackStack()
                    return@composable
                }
                
                SubjectScreen(
                    subjectName = subjectName,
                    onChapterClick = { chapterId ->
                        navController.navigate(Screen.ChapterDetail.createRoute(chapterId))
                    },
                    onBack = {
                        navController.popBackStack()
                    },
                    onPracticeClick = { subject ->
                        navController.navigate(Screen.Practice.createRoute(subject))
                    },
                )
            }

            // ════════════════════════════════════════════════════════════════════════════════════
            // ──────────── Chapter Detail (from Subject or Progress) ──────────────
            // ════════════════════════════════════════════════════════════════════════════════════
            composable(
                route     = Screen.ChapterDetail.route,
                arguments = listOf(
                    navArgument(Screen.ChapterDetail.ARG_CHAPTER_ID) {
                        type = NavType.StringType
                    },
                ),
                enterTransition  = { slideInHorizontally(tween(300)) { it } + fadeIn(tween(300)) },
                exitTransition   = { slideOutHorizontally(tween(300)) { -it / 3 } + fadeOut(tween(150)) },
                popEnterTransition  = { slideInHorizontally(tween(300)) { -it / 3 } + fadeIn(tween(300)) },
                popExitTransition   = { slideOutHorizontally(tween(300)) { it } + fadeOut(tween(150)) },
            ) { backStackEntry ->
                val chapterId = backStackEntry.arguments?.getString(Screen.ChapterDetail.ARG_CHAPTER_ID) ?: ""
                
                // ✅ FIX #6: Validate navigation arguments before using them
                if (chapterId.isEmpty()) {
                    com.nishaantech.mathwiz.util.Logger.error("NavGraph", "CRITICAL: ChapterDetail route missing chapterId argument")
                    navController.popBackStack()
                    return@composable
                }
                
                ChapterDetailScreen(
                    chapterId = chapterId,
                    onBack = {
                        navController.popBackStack()
                    },
                    onSetClick = { setIndex ->
                        navController.navigate(
                            Screen.Quiz.createRoute(chapterId, setIndex)
                        )
                    },
                )
            }

            // ════════════════════════════════════════════════════════════════════════════════════
            // ──────────── Quiz (from Chapter Detail) ──────────────
            // ════════════════════════════════════════════════════════════════════════════════════
            composable(
                route     = Screen.Quiz.route,
                arguments = listOf(
                    navArgument(Screen.Quiz.ARG_CHAPTER_ID) {
                        type = NavType.StringType
                    },
                    navArgument(Screen.Quiz.ARG_SET_INDEX) {
                        type = NavType.IntType
                    },
                ),
                enterTransition  = { slideInVertically(tween(380)) { it / 4 } + fadeIn(tween(380)) },
                popExitTransition = { slideOutVertically(tween(280)) { it / 4 } + fadeOut(tween(200)) },
            ) { backStackEntry ->
                val chapterId = backStackEntry.arguments?.getString(Screen.Quiz.ARG_CHAPTER_ID) ?: ""
                val setIndex = backStackEntry.arguments?.getInt(Screen.Quiz.ARG_SET_INDEX) ?: 0
                
                // ✅ FIX #6: Validate navigation arguments before using them
                if (chapterId.isEmpty()) {
                    com.nishaantech.mathwiz.util.Logger.error("NavGraph", "CRITICAL: Quiz route missing chapterId argument")
                    navController.popBackStack()
                    return@composable
                }
                
                if (setIndex < 0) {
                    com.nishaantech.mathwiz.util.Logger.error("NavGraph", "CRITICAL: Quiz route invalid setIndex: $setIndex")
                    navController.popBackStack()
                    return@composable
                }
                
                // ✅ FIX: Collect playerState to get timedModeEnabled setting
                val playerState by playerViewModel.playerState.collectAsState()
                
                QuizScreen(
                    chapterId = chapterId,
                    setIndex = setIndex,
                    timedModeEnabled = playerState.timedModeEnabled,
                    onFinish = { score, correct, total, timedBonusXp, timedModeActive ->
                        navController.navigate(
                            Screen.Result.createRoute(
                                chapterId = chapterId,
                                setIndex = setIndex,
                                score = score,
                                correct = correct,
                                total = total,
                                timedBonusXp = timedBonusXp,
                                timedModeActive = timedModeActive,
                            )
                        ) {
                            popUpTo(Screen.Quiz.route) { inclusive = true }
                        }
                    },
                    onBack = {
                        navController.popBackStack()
                    },
                    quizRepository = quizRepository,
                )
            }

            // ════════════════════════════════════════════════════════════════════════════════════
            // ──────────── Result (from Quiz) ──────────────
            // ════════════════════════════════════════════════════════════════════════════════════
            composable(
                route     = Screen.Result.route,
                arguments = listOf(
                    navArgument(Screen.Result.ARG_CHAPTER_ID) {
                        type = NavType.StringType
                    },
                    navArgument(Screen.Result.ARG_SET_INDEX) {
                        type = NavType.IntType
                    },
                    navArgument(Screen.Result.ARG_SCORE) {
                        type = NavType.IntType
                    },
                    navArgument(Screen.Result.ARG_CORRECT) {
                        type = NavType.IntType
                    },
                    navArgument(Screen.Result.ARG_TOTAL) {
                        type = NavType.IntType
                    },
                    navArgument(Screen.Result.ARG_TIMED_BONUS_XP) {
                        type = NavType.IntType
                    },
                    navArgument(Screen.Result.ARG_TIMED_MODE_ACTIVE) {
                        type = NavType.BoolType
                    },
                ),
                enterTransition  = { slideInVertically(tween(380)) { it / 4 } + fadeIn(tween(380)) },
                popExitTransition = { slideOutVertically(tween(280)) { it / 4 } + fadeOut(tween(200)) },
            ) { backStackEntry ->
                val chapterId = backStackEntry.arguments?.getString(Screen.Result.ARG_CHAPTER_ID) ?: ""
                val setIndex = backStackEntry.arguments?.getInt(Screen.Result.ARG_SET_INDEX) ?: 0
                val score = backStackEntry.arguments?.getInt(Screen.Result.ARG_SCORE) ?: 0
                val correct = backStackEntry.arguments?.getInt(Screen.Result.ARG_CORRECT) ?: 0
                val total = backStackEntry.arguments?.getInt(Screen.Result.ARG_TOTAL) ?: 0
                val timedBonusXp = backStackEntry.arguments?.getInt(Screen.Result.ARG_TIMED_BONUS_XP) ?: 0
                val timedModeActive = backStackEntry.arguments?.getBoolean(Screen.Result.ARG_TIMED_MODE_ACTIVE) ?: false

                // ✅ FIX #6: Validate navigation arguments before using them
                if (chapterId.isEmpty()) {
                    com.nishaantech.mathwiz.util.Logger.error("NavGraph", "CRITICAL: Result route missing chapterId argument")
                    navController.popBackStack()
                    return@composable
                }
                
                if (total <= 0) {
                    com.nishaantech.mathwiz.util.Logger.error("NavGraph", "CRITICAL: Result route invalid total: $total")
                    navController.popBackStack()
                    return@composable
                }
                
                if (correct < 0 || correct > total) {
                    com.nishaantech.mathwiz.util.Logger.error("NavGraph", "CRITICAL: Result route invalid correct: $correct (total: $total)")
                    navController.popBackStack()
                    return@composable
                }

                ResultScreen(
                    score = score,
                    correct = correct,
                    total = total,
                    timedBonusXp = timedBonusXp,
                    timedModeActive = timedModeActive,
                    onReplay = {
                        navController.navigate(
                            Screen.Quiz.createRoute(chapterId, setIndex)
                        ) {
                            popUpTo(Screen.Result.route) { inclusive = true }
                        }
                    },
                    onBackToChapter = {
                        navController.navigate(Screen.ChapterDetail.createRoute(chapterId)) {
                            popUpTo(Screen.ChapterDetail.route) { inclusive = false }
                            launchSingleTop = true
                        }
                    },
                )
            }

            // ════════════════════════════════════════════════════════════════════════════════════
            // ──────────── Practice Mode (from Subject) ──────────────
            // ════════════════════════════════════════════════════════════════════════════════════
            composable(
                route     = Screen.Practice.route,
                arguments = listOf(
                    navArgument(Screen.Practice.ARG_SUBJECT_NAME) {
                        type = NavType.StringType
                    },
                ),
                enterTransition  = { slideInHorizontally(tween(300)) { it } + fadeIn(tween(300)) },
                exitTransition   = { slideOutHorizontally(tween(300)) { -it / 3 } + fadeOut(tween(150)) },
                popEnterTransition  = { slideInHorizontally(tween(300)) { -it / 3 } + fadeIn(tween(300)) },
                popExitTransition   = { slideOutHorizontally(tween(300)) { it } + fadeOut(tween(150)) },
            ) { backStackEntry ->
                val subjectName = backStackEntry.arguments?.getString(Screen.Practice.ARG_SUBJECT_NAME) ?: ""
                PracticeModeScreen(
                    subjectName = subjectName,
                    onBack = {
                        navController.popBackStack()
                    },
                )
            }

            // ════════════════════════════════════════════════════════════════════════════════════
            // ──────────── Badges (from Home or Profile) ──────────────
            // ════════════════════════════════════════════════════════════════════════════════════
            composable(
                route            = Screen.Badges.route,
                enterTransition  = { slideInHorizontally(tween(300)) { it } + fadeIn(tween(300)) },
                exitTransition   = { slideOutHorizontally(tween(300)) { -it / 3 } + fadeOut(tween(150)) },
                popEnterTransition  = { slideInHorizontally(tween(300)) { -it / 3 } + fadeIn(tween(300)) },
                popExitTransition   = { slideOutHorizontally(tween(300)) { it } + fadeOut(tween(150)) },
            ) {
                BadgesScreen()
            }

            // ════════════════════════════════════════════════════════════════════════════════════
            // ──────────── Parent Dashboard (from Profile) ──────────────
            // ════════════════════════════════════════════════════════════════════════════════════
            composable(
                route            = Screen.ParentDashboard.route,
                enterTransition  = { slideInHorizontally(tween(300)) { it } + fadeIn(tween(300)) },
                exitTransition   = { slideOutHorizontally(tween(300)) { -it / 3 } + fadeOut(tween(150)) },
                popEnterTransition  = { slideInHorizontally(tween(300)) { -it / 3 } + fadeIn(tween(300)) },
                popExitTransition   = { slideOutHorizontally(tween(300)) { it } + fadeOut(tween(150)) },
            ) {
                ParentDashboardScreen(
                    onBackClick = {
                        navController.popBackStack()
                    },
                )
            }

        }
    } // Scaffold
    } // CompositionLocalProvider
}
