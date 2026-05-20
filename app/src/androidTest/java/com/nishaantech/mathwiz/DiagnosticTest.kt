package com.nishaantech.mathwiz

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class DiagnosticTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun diagnosticScreenContent() {
        composeTestRule.waitForIdle()
        Thread.sleep(3000)

        // Try to find various screen identifiers
        val identifiersToCheck = listOf(
            "BrightMinds",
            "Home",
            "HOME",
            "Daily Challenge",
            "DAILY",
            "Progress",
            "PROGRESS",
            "Profile",
            "PROFILE",
            "Hello",
            "Welcome",
            "Start",
            "Next",
            "I Agree",
            "Onboarding"
        )

        println("\n=== SCREEN CONTENT DIAGNOSTIC ===")
        for (identifier in identifiersToCheck) {
            try {
                composeTestRule.onNodeWithText(identifier).assertExists()
                println("✓ FOUND: $identifier")
            } catch (e: Exception) {
                println("✗ NOT FOUND: $identifier")
            }
        }

        // Try to find all text nodes
        println("\n=== ALL TEXT NODES ===")
        try {
            val allNodes = composeTestRule.onAllNodesWithText("")
            val nodes = allNodes.fetchSemanticsNodes()
            println("Total nodes found: ${nodes.size}")
            nodes.take(20).forEach { node ->
                println("Node: ${node.config}")
            }
        } catch (e: Exception) {
            println("Could not fetch all nodes: ${e.message}")
        }
    }
}

