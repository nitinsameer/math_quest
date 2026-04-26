package com.nishaantech.mathwiz.data

import com.nishaantech.mathwiz.data.model.Chapter

/**
 * Thin facade kept for backward compatibility with ViewModels.
 * All data now comes from Room via [QuizRepository].
 */
object QuizDataSource {

    private var cachedChapters: List<Chapter>? = null

    /**
     * Returns cached chapters loaded by [QuizRepository].
     * Call [prime] once at app startup before using this.
     */
    fun getAllChapters(): List<Chapter> = cachedChapters ?: emptyList()

    /** Called from MathWizApp after the repository has seeded Room. */
    internal fun prime(chapters: List<Chapter>) {
        cachedChapters = chapters
    }
}
