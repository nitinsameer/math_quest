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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import com.nishaantech.mathwiz.ui.PlayerViewModel
import com.nishaantech.mathwiz.ui.badges.BadgesScreen
import com.nishaantech.mathwiz.ui.chapterdetail.ChapterDetailScreen
import com.nishaantech.mathwiz.ui.dailychallenge.DailyChallengeQuizScreen
import com.nishaantech.mathwiz.ui.dailychallenge.DailyChallengeScreen
import com.nishaantech.mathwiz.ui.home.HomeScreen
import com.nishaantech.mathwiz.ui.onboarding.OnboardingScreen
import com.nishaantech.mathwiz.ui.onboarding.ParentalConsentScreen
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
    startDestination: String = Screen.Onboarding.route,
    modifier: Modifier = Modifier,
    playerViewModel: PlayerViewModel = viewModel(
        factory = PlayerViewModel.factory(LocalContext.current.applicationContext as MathWizApp),
    ),
    themeViewModel: com.nishaantech.mathwiz.ui.theme.ThemeViewModel,
) {

    val currentEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentEntry?.destination?.route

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
                        if (route != currentRoute) {
                            navController.navigate(route) {
                                popUpTo(Screen.Home.route) {
                                    saveState = true
                                    inclusive = false
                                }
                                launchSingleTop = true
                                restoreState = true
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

            // ── Parental Consent ──────────────────────────────────────────────
            composable(
                route           = Screen.ParentalConsent.route,
                enterTransition = { fadeIn(tween(400)) },
                exitTransition  = { fadeOut(tween(300)) },
            ) {
                ParentalConsentScreen(
                    onConsentGiven = {
                        navController.navigate(Screen.Onboarding.route) {
                            popUpTo(Screen.ParentalConsent.route) { inclusive = true }
                        }
                    },
                )
            }

            // ── Onboarding (Feature Slides + Name Entry) ─────────────────────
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

            // ── Home ──────────────────────────────────────────────────────────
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
                    onBadgesClick = { navController.navigate(Screen.Badges.route) },
                )
            }

            // ── Daily Challenge ───────────────────────────────────────────────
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
                )
            }

            // ── Daily Challenge Quiz ──────────────────────────────────────────
            composable(
                route     = Screen.DailyChallengeQuiz.route,
                arguments = listOf(
                    navArgument(Screen.DailyChallengeQuiz.ARG_CHALLENGE_ID) {
                        type = NavType.StringType
                    },
                ),
                enterTransition  = { slideInVertically(tween(380)) { it / 4 } + fadeIn(tween(380)) },
                popExitTransition = { slideOutVertically(tween(280)) { it / 4 } + fadeOut(tween(200)) },
            ) {
                DailyChallengeQuizScreen(
                    onFinish = { _, _, _ ->
                        // Return to Daily Challenge tab, clearing the quiz from back stack
                        navController.navigate(Screen.DailyChallenge.route) {
                            popUpTo(Screen.DailyChallengeQuiz.route) { inclusive = true }
                        }
                    },
                    onBack = { navController.popBackStack() },
                )
            }

            // ── Subject ───────────────────────────────────────────────────────
            composable(
                route     = Screen.Subject.route,
                arguments = listOf(
                    navArgument(Screen.Subject.ARG_SUBJECT_NAME) {
                        type = NavType.StringType
                    },
                ),
            ) { backStackEntry ->
                val subjectName = backStackEntry.arguments
                    ?.getString(Screen.Subject.ARG_SUBJECT_NAME)
                    ?: return@composable
                SubjectScreen(
                    subjectName = subjectName,
                    onChapterClick = { chapterId ->
                        navController.navigate(Screen.ChapterDetail.createRoute(chapterId))
                    },
                    onBack = { navController.popBackStack() },
                    onPracticeClick = { subject ->
                        navController.navigate(Screen.Practice.createRoute(subject))
                    },
                )
            }

            // ── ChapterDetail ─────────────────────────────────────────────────
            composable(
                route     = Screen.ChapterDetail.route,
                arguments = listOf(
                    navArgument(Screen.ChapterDetail.ARG_CHAPTER_ID) {
                        type = NavType.StringType
                    },
                ),
            ) { backStackEntry ->
                val chapterId = backStackEntry.arguments
                    ?.getString(Screen.ChapterDetail.ARG_CHAPTER_ID)
                    ?: return@composable

                ChapterDetailScreen(
                    chapterId = chapterId,
                    onBack = { navController.popBackStack() },
                    onSetClick = { setIndex ->
                        navController.navigate(Screen.Quiz.createRoute(chapterId, setIndex))
                    },
                )
            }

            // ── Quiz ──────────────────────────────────────────────────────────
            composable(
                route     = Screen.Quiz.route,
                arguments = listOf(
                    navArgument(Screen.Quiz.ARG_CHAPTER_ID) { type = NavType.StringType },
                    navArgument(Screen.Quiz.ARG_SET_INDEX)  { type = NavType.IntType },
                ),
            ) { backStackEntry ->
                val chapterId = backStackEntry.arguments
                    ?.getString(Screen.Quiz.ARG_CHAPTER_ID)
                    ?: return@composable
                val setIndex = backStackEntry.arguments
                    ?.getInt(Screen.Quiz.ARG_SET_INDEX)
                    ?: return@composable

                QuizScreen(
                    chapterId        = chapterId,
                    setIndex         = setIndex,
                    timedModeEnabled = playerViewModel.playerState.value.timedModeEnabled,
                    onFinish         = { score, correct, total, timedBonusXp, timedModeActive ->
                        navController.navigate(
                            Screen.Result.createRoute(chapterId, setIndex, score, correct, total, timedBonusXp, timedModeActive)
                        ) {
                            popUpTo(Screen.Quiz.route) { inclusive = true }
                        }
                    },
                    onBack = { navController.popBackStack() },
                )
            }

            // ── Result ────────────────────────────────────────────────────────
            composable(
                route          = Screen.Result.route,
                enterTransition  = { slideInVertically(tween(380)) { it / 4 } + fadeIn(tween(380)) },
                popExitTransition = { slideOutVertically(tween(280)) { it / 4 } + fadeOut(tween(200)) },
                arguments = listOf(
                    navArgument(Screen.Result.ARG_CHAPTER_ID)        { type = NavType.StringType },
                    navArgument(Screen.Result.ARG_SET_INDEX)          { type = NavType.IntType },
                    navArgument(Screen.Result.ARG_SCORE)              { type = NavType.IntType },
                    navArgument(Screen.Result.ARG_CORRECT)            { type = NavType.IntType },
                    navArgument(Screen.Result.ARG_TOTAL)              { type = NavType.IntType },
                    navArgument(Screen.Result.ARG_TIMED_BONUS_XP)    { type = NavType.IntType },
                    navArgument(Screen.Result.ARG_TIMED_MODE_ACTIVE)  { type = NavType.BoolType },
                ),
            ) { backStackEntry ->
                val args            = backStackEntry.arguments ?: return@composable
                val chapterId       = args.getString(Screen.Result.ARG_CHAPTER_ID) ?: return@composable
                val setIndex        = args.getInt(Screen.Result.ARG_SET_INDEX)
                val score           = args.getInt(Screen.Result.ARG_SCORE)
                val correct         = args.getInt(Screen.Result.ARG_CORRECT)
                val total           = args.getInt(Screen.Result.ARG_TOTAL)
                val timedBonusXp    = args.getInt(Screen.Result.ARG_TIMED_BONUS_XP)
                val timedModeActive = args.getBoolean(Screen.Result.ARG_TIMED_MODE_ACTIVE)

                ResultScreen(
                    score           = score,
                    correct         = correct,
                    total           = total,
                    timedBonusXp    = timedBonusXp,
                    timedModeActive = timedModeActive,
                    onReplay        = {
                        navController.navigate(Screen.Quiz.createRoute(chapterId, setIndex)) {
                            popUpTo(Screen.Result.route) { inclusive = true }
                        }
                    },
                    onBackToChapter = {
                        navController.popBackStack(Screen.ChapterDetail.route, inclusive = false)
                    },
                )
            }

            // ── Progress ──────────────────────────────────────────────────────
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

            // ── Profile ───────────────────────────────────────────────────────
            composable(
                route            = Screen.Profile.route,
                enterTransition  = { fadeIn(tween(220)) },
                exitTransition   = { fadeOut(tween(150)) },
                popEnterTransition  = { fadeIn(tween(220)) },
                popExitTransition   = { fadeOut(tween(150)) },
            ) {
                ProfileScreen(
                    onBadgesClick = { navController.navigate(Screen.Badges.route) },
                    themeViewModel = themeViewModel,
                )
            }

            // ── Badges ────────────────────────────────────────────────────────
            composable(Screen.Badges.route) {
                BadgesScreen()
            }

            // ── Practice ──────────────────────────────────────────────────────
            composable(
                route     = Screen.Practice.route,
                arguments = listOf(
                    navArgument(Screen.Practice.ARG_SUBJECT_NAME) { type = NavType.StringType },
                ),
            ) { backStackEntry ->
                val subjectName = backStackEntry.arguments
                    ?.getString(Screen.Practice.ARG_SUBJECT_NAME)
                    ?: return@composable
                PracticeModeScreen(
                    subjectName = subjectName,
                    onBack      = { navController.popBackStack() },
                )
            }
        }
    } // Scaffold
    } // CompositionLocalProvider
}
