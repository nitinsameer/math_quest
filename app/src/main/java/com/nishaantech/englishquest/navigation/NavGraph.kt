package com.nishaantech.englishquest.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.nishaantech.englishquest.ui.gameplay.GameplayScreen
import com.nishaantech.englishquest.ui.home.HomeScreen
import com.nishaantech.englishquest.ui.levels.LevelScreen
import com.nishaantech.englishquest.ui.result.ResultScreen
import com.nishaantech.englishquest.ui.rewards.RewardsScreen
import com.nishaantech.englishquest.ui.settings.PrivacyPolicyScreen
import com.nishaantech.englishquest.ui.settings.SettingsScreen
import com.nishaantech.englishquest.ui.world.WorldScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onPlayClick = { navController.navigate(Screen.World.route) },
                onSettingsClick = { navController.navigate(Screen.Settings.route) },
                onRewardsClick = { navController.navigate(Screen.Rewards.route) }
            )
        }

        composable(Screen.Rewards.route) {
            RewardsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                onOpenPrivacyPolicy = { navController.navigate(Screen.PrivacyPolicy.route) }
            )
        }

        composable(Screen.PrivacyPolicy.route) {
            PrivacyPolicyScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.World.route) {
            WorldScreen(
                onWorldClick = { worldId -> navController.navigate(Screen.Levels.createRoute(worldId)) },
                onBack       = { navController.popBackStack() }
            )
        }

        composable(
            route     = Screen.Levels.route,
            arguments = listOf(navArgument("worldId") { type = NavType.StringType })
        ) { back ->
            val worldId = back.arguments?.getString("worldId") ?: return@composable
            LevelScreen(
                worldId      = worldId,
                onLevelClick = { levelIndex -> navController.navigate(Screen.Gameplay.createRoute(worldId, levelIndex)) },
                onBack       = { navController.popBackStack() }
            )
        }

        composable(
            route     = Screen.Gameplay.route,
            arguments = listOf(
                navArgument("worldId")    { type = NavType.StringType },
                navArgument("levelIndex") { type = NavType.IntType }
            )
        ) { back ->
            val worldId    = back.arguments?.getString("worldId")    ?: return@composable
            val levelIndex = back.arguments?.getInt("levelIndex")    ?: return@composable
            GameplayScreen(
                worldId    = worldId,
                levelIndex = levelIndex,
                onResult   = { stars ->
                    navController.navigate(Screen.Result.createRoute(worldId, levelIndex, stars)) {
                        popUpTo(Screen.Levels.createRoute(worldId))
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route     = Screen.Result.route,
            arguments = listOf(
                navArgument("worldId")    { type = NavType.StringType },
                navArgument("levelIndex") { type = NavType.IntType },
                navArgument("stars")      { type = NavType.IntType }
            )
        ) { back ->
            val worldId    = back.arguments?.getString("worldId")    ?: return@composable
            val levelIndex = back.arguments?.getInt("levelIndex")    ?: return@composable
            val stars      = back.arguments?.getInt("stars")         ?: return@composable
            ResultScreen(
                worldId    = worldId,
                levelIndex = levelIndex,
                stars      = stars,
                onNextLevel = { nextIndex ->
                    navController.navigate(Screen.Gameplay.createRoute(worldId, nextIndex)) {
                        popUpTo(Screen.Levels.createRoute(worldId))
                    }
                },
                onBackToMap = {
                    navController.popBackStack(Screen.Levels.createRoute(worldId), inclusive = false)
                },
                onHome = {
                    // popUpTo(0) clears the entire back stack regardless of its current state,
                    // then navigates to a fresh Home. Safer than popUpTo(Home) which silently
                    // no-ops if Home was already popped (e.g. deep-link scenarios).
                    navController.navigate(Screen.Home.route) {
                        popUpTo(0) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onRetry = {
                    navController.navigate(Screen.Gameplay.createRoute(worldId, levelIndex)) {
                        popUpTo(Screen.Levels.createRoute(worldId))
                    }
                }
            )
        }
    }
}
