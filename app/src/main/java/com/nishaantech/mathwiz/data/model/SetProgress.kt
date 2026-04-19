package com.nishaantech.mathwiz.data.model

import kotlinx.serialization.Serializable

@Serializable
data class SetProgress(
    val bestScore: Int,   // 0–100
    val done: Boolean,
    val improved: Boolean = false,
)
