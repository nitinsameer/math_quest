package com.nishaantech.mathwiz.navigation

sealed class Screen(val route: String) {

    object Onboarding : Screen("onboarding")
    object Home       : Screen("home")
    object Progress   : Screen("progress")
    object Profile    : Screen("profile")
    object Badges     : Screen("badges")

    object ChapterDetail : Screen("chapter/{chapterId}") {
        const val ARG_CHAPTER_ID = "chapterId"
        fun createRoute(chapterId: String) = "chapter/$chapterId"
    }

    object Subject : Screen("subject/{subjectName}") {
        const val ARG_SUBJECT_NAME = "subjectName"
        fun createRoute(subjectName: String) = "subject/${subjectName.replace("/", "|")}"
    }

    object Quiz : Screen("quiz/{chapterId}/{setIndex}") {
        const val ARG_CHAPTER_ID = "chapterId"
        const val ARG_SET_INDEX  = "setIndex"
        fun createRoute(chapterId: String, setIndex: Int) = "quiz/$chapterId/$setIndex"
    }

    object Practice : Screen("practice/{subjectName}") {
        const val ARG_SUBJECT_NAME = "subjectName"
        fun createRoute(subjectName: String) = "practice/${subjectName.replace("/", "|")}"
    }

    object Result : Screen("result/{chapterId}/{setIndex}/{score}/{correct}/{total}/{timedBonusXp}/{timedModeActive}") {
        const val ARG_CHAPTER_ID        = "chapterId"
        const val ARG_SET_INDEX         = "setIndex"
        const val ARG_SCORE             = "score"
        const val ARG_CORRECT           = "correct"
        const val ARG_TOTAL             = "total"
        const val ARG_TIMED_BONUS_XP    = "timedBonusXp"
        const val ARG_TIMED_MODE_ACTIVE = "timedModeActive"
        fun createRoute(
            chapterId: String,
            setIndex: Int,
            score: Int,
            correct: Int,
            total: Int,
            timedBonusXp: Int = 0,
            timedModeActive: Boolean = false,
        ) = "result/$chapterId/$setIndex/$score/$correct/$total/$timedBonusXp/$timedModeActive"
    }
}
