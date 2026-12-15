package com.example.data.local

data class ContentSeed(
    val type: String, // "HEADER", "TEXT", "EXAMPLE"
    val text: String
)

data class TopicSeed(
    val topicId: Int,
    val themeId: Int,
    val levId: Int,
    val title: String,
    val orderIndex: Int,
    val hasDailyWords: Boolean,
    val contents: List<ContentSeed>
)
