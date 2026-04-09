package com.nishaantech.englishquest.ui.common

import androidx.compose.ui.unit.dp

/**
 * Central place for UI tuning constants (sizes + animation timings).
 * Keeps screens consistent and makes balancing easier.
 */
object UiConstants {

    object Buttons {
        val PrimaryHeight = 66.dp
        val RunnerActionHeight = 68.dp
    }

    object Anim {
        const val TileColorMs = 280
        const val CardColorMs = 300
        const val ShortFadeMs = 300
        const val FeedbackAutoAdvanceMs = 900L
    }

    object WordRunner {
        const val WordDurationMs = 2_500L
    }
}

