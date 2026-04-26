package com.nishaantech.mathwiz.data.model

import kotlinx.serialization.Serializable

@Serializable
data class SetProgress(
    val bestScore: Int = 0,
    val done: Boolean = false,
    val improved: Boolean = false,
)
