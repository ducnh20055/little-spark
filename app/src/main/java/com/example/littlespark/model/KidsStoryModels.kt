package com.example.littlespark.model

data class StoryPage(
    val pageNumber: Int = 1,
    val englishText: String = "",
    val vietnameseText: String = "",
    val vocabularyHint: String = "",
    val phonicsHint: String = "",
    val emoji: String = "📖"
)

data class KidsStoryItem(
    val id: String = "",
    val title: String = "",
    val titleVi: String = "",
    val coverEmoji: String = "📚",
    val category: String = "Animals & Friends",
    val pages: List<StoryPage> = emptyList(),
    val sortOrder: Int = 0
)
