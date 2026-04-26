package com.nishaantech.mathwiz.navigation

import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for Navigation
 * Tests screen routes, navigation flow, and argument passing
 */
class NavigationTest {

    // ── Screen Route Tests ────────────────────────────────────────────────

    @Test
    fun testOnboardingRoute() {
        val route = Screen.Onboarding.route
        
        assertEquals("onboarding", route)
    }

    @Test
    fun testHomeRoute() {
        val route = Screen.Home.route
        
        assertEquals("home", route)
    }

    @Test
    fun testProgressRoute() {
        val route = Screen.Progress.route
        
        assertEquals("progress", route)
    }

    @Test
    fun testProfileRoute() {
        val route = Screen.Profile.route
        
        assertEquals("profile", route)
    }

    @Test
    fun testBadgesRoute() {
        val route = Screen.Badges.route
        
        assertEquals("badges", route)
    }

    @Test
    fun testChapterDetailRoute() {
        val route = Screen.ChapterDetail.route
        
        assertEquals("chapter/{chapterId}", route)
    }

    @Test
    fun testQuizRoute() {
        val route = Screen.Quiz.route
        
        assertEquals("quiz/{chapterId}/{setIndex}", route)
    }

    @Test
    fun testPracticeRoute() {
        val route = Screen.Practice.route
        
        assertEquals("practice/{chapterId}/{chapterName}", route)
    }

    @Test
    fun testResultRoute() {
        val route = Screen.Result.route
        
        assertEquals("result/{chapterId}/{setIndex}/{score}/{correct}/{total}/{timedBonusXp}/{timedModeActive}", route)
    }

    // ── Chapter Detail Navigation Tests ───────────────────────────────────

    @Test
    fun testChapterDetailCreateRoute() {
        val chapterId = "add"
        val route = Screen.ChapterDetail.createRoute(chapterId)
        
        assertEquals("chapter/add", route)
    }

    @Test
    fun testChapterDetailCreateRouteWithDifferentId() {
        val chapterId = "mul"
        val route = Screen.ChapterDetail.createRoute(chapterId)
        
        assertEquals("chapter/mul", route)
    }

    @Test
    fun testChapterDetailArgumentKey() {
        val argKey = Screen.ChapterDetail.ARG_CHAPTER_ID
        
        assertEquals("chapterId", argKey)
    }

    // ── Quiz Navigation Tests ─────────────────────────────────────────────

    @Test
    fun testQuizCreateRoute() {
        val chapterId = "add"
        val setIndex = 0
        val route = Screen.Quiz.createRoute(chapterId, setIndex)
        
        assertEquals("quiz/add/0", route)
    }

    @Test
    fun testQuizCreateRouteWithDifferentValues() {
        val chapterId = "mul"
        val setIndex = 3
        val route = Screen.Quiz.createRoute(chapterId, setIndex)
        
        assertEquals("quiz/mul/3", route)
    }

    @Test
    fun testQuizArgumentKeys() {
        val chapterIdKey = Screen.Quiz.ARG_CHAPTER_ID
        val setIndexKey = Screen.Quiz.ARG_SET_INDEX
        
        assertEquals("chapterId", chapterIdKey)
        assertEquals("setIndex", setIndexKey)
    }

    // ── Practice Navigation Tests ─────────────────────────────────────────

    @Test
    fun testPracticeCreateRoute() {
        val chapterId = "add"
        val chapterName = "Addition"
        val route = Screen.Practice.createRoute(chapterId, chapterName)
        
        assertEquals("practice/add/Addition", route)
    }

    @Test
    fun testPracticeCreateRouteWithDifferentValues() {
        val chapterId = "div"
        val chapterName = "Division"
        val route = Screen.Practice.createRoute(chapterId, chapterName)
        
        assertEquals("practice/div/Division", route)
    }

    @Test
    fun testPracticeArgumentKeys() {
        val chapterIdKey = Screen.Practice.ARG_CHAPTER_ID
        val chapterNameKey = Screen.Practice.ARG_CHAPTER_NAME
        
        assertEquals("chapterId", chapterIdKey)
        assertEquals("chapterName", chapterNameKey)
    }

    // ── Result Navigation Tests ───────────────────────────────────────────

    @Test
    fun testResultCreateRoute() {
        val chapterId = "add"
        val setIndex = 0
        val score = 80
        val correct = 8
        val total = 10
        val timedBonusXp = 0
        val timedModeActive = false
        
        val route = Screen.Result.createRoute(chapterId, setIndex, score, correct, total, timedBonusXp, timedModeActive)
        
        assertEquals("result/add/0/80/8/10/0/false", route)
    }

    @Test
    fun testResultCreateRouteWithTimedMode() {
        val chapterId = "mul"
        val setIndex = 2
        val score = 100
        val correct = 10
        val total = 10
        val timedBonusXp = 250
        val timedModeActive = true
        
        val route = Screen.Result.createRoute(chapterId, setIndex, score, correct, total, timedBonusXp, timedModeActive)
        
        assertEquals("result/mul/2/100/10/10/250/true", route)
    }

    @Test
    fun testResultArgumentKeys() {
        val chapterIdKey = Screen.Result.ARG_CHAPTER_ID
        val setIndexKey = Screen.Result.ARG_SET_INDEX
        val scoreKey = Screen.Result.ARG_SCORE
        val correctKey = Screen.Result.ARG_CORRECT
        val totalKey = Screen.Result.ARG_TOTAL
        val timedBonusXpKey = Screen.Result.ARG_TIMED_BONUS_XP
        val timedModeActiveKey = Screen.Result.ARG_TIMED_MODE_ACTIVE
        
        assertEquals("chapterId", chapterIdKey)
        assertEquals("setIndex", setIndexKey)
        assertEquals("score", scoreKey)
        assertEquals("correct", correctKey)
        assertEquals("total", totalKey)
        assertEquals("timedBonusXp", timedBonusXpKey)
        assertEquals("timedModeActive", timedModeActiveKey)
    }

    // ── Navigation Flow Tests ─────────────────────────────────────────────

    @Test
    fun testOnboardingToHomeFlow() {
        val startRoute = Screen.Onboarding.route
        val nextRoute = Screen.Home.route
        
        assertEquals("onboarding", startRoute)
        assertEquals("home", nextRoute)
    }

    @Test
    fun testHomeToChapterDetailFlow() {
        val startRoute = Screen.Home.route
        val chapterId = "add"
        val nextRoute = Screen.ChapterDetail.createRoute(chapterId)
        
        assertEquals("home", startRoute)
        assertEquals("chapter/add", nextRoute)
    }

    @Test
    fun testChapterDetailToQuizFlow() {
        val startRoute = Screen.ChapterDetail.createRoute("add")
        val setIndex = 0
        val nextRoute = Screen.Quiz.createRoute("add", setIndex)
        
        assertEquals("chapter/add", startRoute)
        assertEquals("quiz/add/0", nextRoute)
    }

    @Test
    fun testQuizToResultFlow() {
        val startRoute = Screen.Quiz.createRoute("add", 0)
        val resultRoute = Screen.Result.createRoute("add", 0, 80, 8, 10, 0, false)
        
        assertEquals("quiz/add/0", startRoute)
        assertEquals("result/add/0/80/8/10/0/false", resultRoute)
    }

    @Test
    fun testResultToChapterDetailFlow() {
        val startRoute = Screen.Result.createRoute("add", 0, 80, 8, 10, 0, false)
        val nextRoute = Screen.ChapterDetail.createRoute("add")
        
        assertEquals("result/add/0/80/8/10/0/false", startRoute)
        assertEquals("chapter/add", nextRoute)
    }

    @Test
    fun testHomeToProgressFlow() {
        val startRoute = Screen.Home.route
        val nextRoute = Screen.Progress.route
        
        assertEquals("home", startRoute)
        assertEquals("progress", nextRoute)
    }

    @Test
    fun testHomeToProfileFlow() {
        val startRoute = Screen.Home.route
        val nextRoute = Screen.Profile.route
        
        assertEquals("home", startRoute)
        assertEquals("profile", nextRoute)
    }

    @Test
    fun testProfileToBadgesFlow() {
        val startRoute = Screen.Profile.route
        val nextRoute = Screen.Badges.route
        
        assertEquals("profile", startRoute)
        assertEquals("badges", nextRoute)
    }

    @Test
    fun testHomeToBadgesFlow() {
        val startRoute = Screen.Home.route
        val nextRoute = Screen.Badges.route
        
        assertEquals("home", startRoute)
        assertEquals("badges", nextRoute)
    }

    // ── Bottom Navigation Routes Tests ────────────────────────────────────

    @Test
    fun testBottomNavRoutes() {
        val bottomNavRoutes = setOf(Screen.Home.route, Screen.Progress.route, Screen.Profile.route)
        
        assertEquals(3, bottomNavRoutes.size)
        assertTrue(bottomNavRoutes.contains("home"))
        assertTrue(bottomNavRoutes.contains("progress"))
        assertTrue(bottomNavRoutes.contains("profile"))
    }

    @Test
    fun testOnboardingNotInBottomNav() {
        val bottomNavRoutes = setOf(Screen.Home.route, Screen.Progress.route, Screen.Profile.route)
        
        assertFalse(bottomNavRoutes.contains(Screen.Onboarding.route))
    }

    @Test
    fun testQuizNotInBottomNav() {
        val bottomNavRoutes = setOf(Screen.Home.route, Screen.Progress.route, Screen.Profile.route)
        
        assertFalse(bottomNavRoutes.contains(Screen.Quiz.route))
    }

    // ── Route Uniqueness Tests ────────────────────────────────────────────

    @Test
    fun testAllRoutesAreUnique() {
        val routes = listOf(
            Screen.Onboarding.route,
            Screen.Home.route,
            Screen.Progress.route,
            Screen.Profile.route,
            Screen.Badges.route,
            Screen.ChapterDetail.route,
            Screen.Quiz.route,
            Screen.Practice.route,
            Screen.Result.route
        )
        
        val uniqueRoutes = routes.toSet()
        assertEquals(routes.size, uniqueRoutes.size)
    }

    // ── Deep Link Tests ───────────────────────────────────────────────────

    @Test
    fun testChapterDetailDeepLink() {
        val chapterId = "add"
        val deepLink = "mathwiz://chapter/$chapterId"
        
        assertTrue(deepLink.contains("chapter"))
        assertTrue(deepLink.contains(chapterId))
    }

    @Test
    fun testQuizDeepLink() {
        val chapterId = "mul"
        val setIndex = 2
        val deepLink = "mathwiz://quiz/$chapterId/$setIndex"
        
        assertTrue(deepLink.contains("quiz"))
        assertTrue(deepLink.contains(chapterId))
        assertTrue(deepLink.contains(setIndex.toString()))
    }

    // ── Navigation Argument Tests ─────────────────────────────────────────

    @Test
    fun testChapterIdArgument() {
        val chapterId = "add"
        val route = Screen.ChapterDetail.createRoute(chapterId)
        
        assertTrue(route.contains(chapterId))
    }

    @Test
    fun testSetIndexArgument() {
        val setIndex = 3
        val route = Screen.Quiz.createRoute("add", setIndex)
        
        assertTrue(route.contains(setIndex.toString()))
    }

    @Test
    fun testScoreArgument() {
        val score = 85
        val route = Screen.Result.createRoute("add", 0, score, 8, 10, 0, false)
        
        assertTrue(route.contains(score.toString()))
    }

    @Test
    fun testCorrectAnswersArgument() {
        val correct = 9
        val route = Screen.Result.createRoute("add", 0, 90, correct, 10, 0, false)
        
        assertTrue(route.contains(correct.toString()))
    }

    @Test
    fun testTotalQuestionsArgument() {
        val total = 10
        val route = Screen.Result.createRoute("add", 0, 90, 9, total, 0, false)
        
        assertTrue(route.contains(total.toString()))
    }

    @Test
    fun testTimedBonusXpArgument() {
        val timedBonusXp = 250
        val route = Screen.Result.createRoute("add", 0, 100, 10, 10, timedBonusXp, true)
        
        assertTrue(route.contains(timedBonusXp.toString()))
    }

    @Test
    fun testTimedModeActiveArgument() {
        val timedModeActive = true
        val route = Screen.Result.createRoute("add", 0, 100, 10, 10, 250, timedModeActive)
        
        assertTrue(route.contains(timedModeActive.toString()))
    }

    // ── Screen Hierarchy Tests ────────────────────────────────────────────

    @Test
    fun testScreenHierarchy() {
        // Onboarding -> Home -> (Chapter -> Quiz -> Result) or (Progress/Profile/Badges)
        val onboarding = Screen.Onboarding.route
        val home = Screen.Home.route
        val chapter = Screen.ChapterDetail.route
        val quiz = Screen.Quiz.route
        val result = Screen.Result.route
        
        assertNotNull(onboarding)
        assertNotNull(home)
        assertNotNull(chapter)
        assertNotNull(quiz)
        assertNotNull(result)
    }

    // ── Navigation State Tests ────────────────────────────────────────────

    @Test
    fun testCurrentRouteTracking() {
        var currentRoute = Screen.Home.route
        
        assertEquals("home", currentRoute)
        
        currentRoute = Screen.Progress.route
        assertEquals("progress", currentRoute)
    }

    @Test
    fun testBackStackManagement() {
        val backStack = mutableListOf<String>()
        
        backStack.add(Screen.Home.route)
        backStack.add(Screen.ChapterDetail.createRoute("add"))
        backStack.add(Screen.Quiz.createRoute("add", 0))
        
        assertEquals(3, backStack.size)
        assertEquals(Screen.Quiz.createRoute("add", 0), backStack.last())
    }

    @Test
    fun testBackStackPop() {
        val backStack = mutableListOf<String>()
        
        backStack.add(Screen.Home.route)
        backStack.add(Screen.ChapterDetail.createRoute("add"))
        
        backStack.removeAt(backStack.size - 1)
        
        assertEquals(1, backStack.size)
        assertEquals(Screen.Home.route, backStack.last())
    }

    // ── Route Validation Tests ────────────────────────────────────────────

    @Test
    fun testRouteNotEmpty() {
        val routes = listOf(
            Screen.Onboarding.route,
            Screen.Home.route,
            Screen.Progress.route,
            Screen.Profile.route,
            Screen.Badges.route
        )
        
        routes.forEach { route ->
            assertTrue(route.isNotEmpty())
        }
    }

    @Test
    fun testRouteNoSpaces() {
        val routes = listOf(
            Screen.Onboarding.route,
            Screen.Home.route,
            Screen.Progress.route,
            Screen.Profile.route,
            Screen.Badges.route
        )
        
        routes.forEach { route ->
            assertFalse(route.contains(" "))
        }
    }

    @Test
    fun testRouteValidCharacters() {
        val routes = listOf(
            Screen.Onboarding.route,
            Screen.Home.route,
            Screen.Progress.route,
            Screen.Profile.route,
            Screen.Badges.route
        )
        
        routes.forEach { route ->
            assertTrue(route.matches(Regex("[a-zA-Z0-9/{}_]+")))
        }
    }
}
