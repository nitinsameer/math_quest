package com.nishaantech.mathwiz.navigation

import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class NavigationTest {

    @Test
    fun `Screen routes are defined correctly`() {
        // Assert
        assertNotNull(Screen.Home.route)
        assertNotNull(Screen.Onboarding.route)
        assertNotNull(Screen.ParentalConsent.route)
        assertNotNull(Screen.Profile.route)
        assertNotNull(Screen.Progress.route)
        assertNotNull(Screen.ChapterDetail.route)
        assertNotNull(Screen.Quiz.route)
        assertNotNull(Screen.DailyChallenge.route)
    }

    @Test
    fun `Home route is correct`() {
        // Assert
        assertEquals("home", Screen.Home.route)
    }

    @Test
    fun `Onboarding route is correct`() {
        // Assert
        assertEquals("onboarding", Screen.Onboarding.route)
    }

    @Test
    fun `ParentalConsent route is correct`() {
        // Assert
        assertEquals("parental_consent", Screen.ParentalConsent.route)
    }

    @Test
    fun `Profile route is correct`() {
        // Assert
        assertEquals("profile", Screen.Profile.route)
    }

    @Test
    fun `Progress route is correct`() {
        // Assert
        assertEquals("progress", Screen.Progress.route)
    }

    @Test
    fun `ChapterDetail route has parameter`() {
        // Assert
        assertTrue(Screen.ChapterDetail.route.contains("{"))
        assertTrue(Screen.ChapterDetail.route.contains("chapterId"))
    }

    @Test
    fun `Quiz route has parameters`() {
        // Assert
        assertTrue(Screen.Quiz.route.contains("{"))
        assertTrue(Screen.Quiz.route.contains("chapterId"))
        assertTrue(Screen.Quiz.route.contains("setIndex"))
    }

    @Test
    fun `DailyChallenge route is correct`() {
        // Assert
        assertEquals("daily_challenge", Screen.DailyChallenge.route)
    }

    @Test
    fun `Screen routes are unique`() {
        // Arrange
        val routes = listOf(
            Screen.Home.route,
            Screen.Onboarding.route,
            Screen.ParentalConsent.route,
            Screen.Profile.route,
            Screen.Progress.route,
            Screen.ChapterDetail.route,
            Screen.Quiz.route,
            Screen.DailyChallenge.route
        )

        // Assert - all routes should be unique
        assertEquals(routes.size, routes.distinct().size)
    }

    @Test
    fun `Navigation arguments are properly formatted`() {
        // Assert
        assertTrue(Screen.ChapterDetail.route.matches(Regex(".*\\{chapterId\\}.*")))
        assertTrue(Screen.Quiz.route.matches(Regex(".*\\{chapterId\\}.*")))
        assertTrue(Screen.Quiz.route.matches(Regex(".*\\{setIndex\\}.*")))
    }

    @Test
    fun `Screen routes don't have spaces`() {
        // Arrange
        val routes = listOf(
            Screen.Home.route,
            Screen.Onboarding.route,
            Screen.ParentalConsent.route,
            Screen.Profile.route,
            Screen.Progress.route,
            Screen.ChapterDetail.route,
            Screen.Quiz.route,
            Screen.DailyChallenge.route
        )

        // Assert
        routes.forEach { route ->
            assertTrue(!route.contains(" "), "Route '$route' contains spaces")
        }
    }

    @Test
    fun `Screen routes use lowercase`() {
        // Arrange
        val routes = listOf(
            Screen.Home.route,
            Screen.Onboarding.route,
            Screen.ParentalConsent.route,
            Screen.Profile.route,
            Screen.Progress.route,
            Screen.ChapterDetail.route,
            Screen.Quiz.route,
            Screen.DailyChallenge.route
        )

        // Assert
        routes.forEach { route ->
            val routeWithoutParams = route.replace(Regex("\\{.*?\\}"), "")
            assertTrue(routeWithoutParams == routeWithoutParams.lowercase(), "Route '$route' contains uppercase")
        }
    }

    @Test
    fun `Navigation graph is properly structured`() {
        // Assert - verify all screens are accessible
        assertNotNull(Screen.Home)
        assertNotNull(Screen.Onboarding)
        assertNotNull(Screen.ParentalConsent)
        assertNotNull(Screen.Profile)
        assertNotNull(Screen.Progress)
        assertNotNull(Screen.ChapterDetail)
        assertNotNull(Screen.Quiz)
        assertNotNull(Screen.DailyChallenge)
    }

    @Test
    fun `Deep linking routes are valid`() {
        // Assert
        assertTrue(Screen.ChapterDetail.route.startsWith("chapter_detail"))
        assertTrue(Screen.Quiz.route.startsWith("quiz"))
    }

    @Test
    fun `Navigation parameters are consistent`() {
        // Assert
        assertTrue(Screen.ChapterDetail.route.contains("chapterId"))
        assertTrue(Screen.Quiz.route.contains("chapterId"))
        assertTrue(Screen.Quiz.route.contains("setIndex"))
    }

    @Test
    fun `Screen routes follow naming convention`() {
        // Assert
        assertTrue(Screen.Home.route.matches(Regex("[a-z_]+")))
        assertTrue(Screen.Onboarding.route.matches(Regex("[a-z_]+")))
        assertTrue(Screen.ParentalConsent.route.matches(Regex("[a-z_]+")))
        assertTrue(Screen.Profile.route.matches(Regex("[a-z_]+")))
        assertTrue(Screen.Progress.route.matches(Regex("[a-z_]+")))
        assertTrue(Screen.DailyChallenge.route.matches(Regex("[a-z_]+")))
    }

    @Test
    fun `Navigation routes are not empty`() {
        // Assert
        assertTrue(Screen.Home.route.isNotEmpty())
        assertTrue(Screen.Onboarding.route.isNotEmpty())
        assertTrue(Screen.ParentalConsent.route.isNotEmpty())
        assertTrue(Screen.Profile.route.isNotEmpty())
        assertTrue(Screen.Progress.route.isNotEmpty())
        assertTrue(Screen.ChapterDetail.route.isNotEmpty())
        assertTrue(Screen.Quiz.route.isNotEmpty())
        assertTrue(Screen.DailyChallenge.route.isNotEmpty())
    }
}
