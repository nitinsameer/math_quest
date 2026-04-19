package com.nishaantech.mathwiz.data.model

data class Badge(
    val id: String,
    val icon: String,
    val name: String,
    val desc: String,
    val colorHex: Long,
    val bgHex: Long,
    val check: (PlayerState) -> Boolean,
)
