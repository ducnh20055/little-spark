package com.example.littlespark.model

data class EnglishTopicItem(
    val id: String = "",
    val title: String = "",
    val hintText: String = "",
    val badgeEmoji: String = "🇬🇧",
    val cardColorHex: String = "#FF5C6BC0",
    val sortOrder: Int = 0,
    val isActive: Boolean = true
)

data class EnglishWordCardItem(
    val id: String = "",
    val topicId: String = "",
    val word: String = "",
    val phonetic: String = "",
    val meaningVi: String = "",
    val exampleSentence: String = "",
    val emoji: String = "🍎",
    val audioPath: String? = null,
    val level: Int = 1,
    val sortOrder: Int = 0
)

data class EnglishQuizQuestionItem(
    val id: String = "",
    val topicId: String = "",
    val prompt: String = "",
    val clueEmoji: String = "🍎",
    val options: List<String> = emptyList(),
    val correctAnswer: String = "",
    val explanationVi: String? = null,
    val level: Int = 1,
    val sortOrder: Int = 0
)

data class EnglishMatchItem(
    val id: String = "",
    val topicId: String = "",
    val clueText: String = "",
    val clueEmoji: String = "",
    val targetWord: String = "",
    val distractorWords: List<String> = emptyList()
)

data class EnglishProgressItem(
    val id: String = "",
    val userId: String = "",
    val topicId: String = "",
    val bestScore: Int = 0,
    val starsEarned: Int = 0,
    val expEarned: Int = 0,
    val completedCards: Int = 0,
    val updatedAt: Long = System.currentTimeMillis()
)
