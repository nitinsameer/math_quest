package com.nishaantech.englishquest.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Settings : Screen("settings")
    data object PrivacyPolicy : Screen("privacy_policy")
    data object Rewards : Screen("rewards")
    data object World : Screen("world")
    data object Levels : Screen("levels/{worldId}") {
        fun createRoute(worldId: String) = "levels/$worldId"
    }
    data object Gameplay : Screen("gameplay/{worldId}/{levelIndex}") {
        fun createRoute(worldId: String, levelIndex: Int) = "gameplay/$worldId/$levelIndex"
    }
    data object Result : Screen("result/{worldId}/{levelIndex}/{stars}") {
        fun createRoute(worldId: String, levelIndex: Int, stars: Int) =
            "result/$worldId/$levelIndex/$stars"
    }
}
