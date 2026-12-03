package com.example.littlespark.model

data class MathCategoryItem(
    val id: String = "",
    val title: String = "",
    val subtitle: String = "",
    val badgeEmoji: String = "🧮",
    val cardColorHex: String = "#FF00D2E6",
    val sortOrder: Int = 0,
    val isActive: Boolean = true
)

data class MathLessonItem(
    val id: String = "",
    val categoryId: String = "",
    val title: String = "",
    val visualEmoji: String = "🔢",
    val conceptPrompt: String = "",
    val exampleExpression: String = "",
    val explanationVi: String = "",
    val level: Int = 1,
    val sortOrder: Int = 0
)

data class MathQuestionItem(
    val id: String = "",
    val categoryId: String = "",
    val prompt: String = "",
    val visualClue: String = "🍎",
    val expressionText: String? = null,
    val options: List<String> = emptyList(),
    val correctAnswer: String = "",
    val hintVi: String = "",
    val level: Int = 1,
    val sortOrder: Int = 0
)

data class MathProgressItem(
    val id: String = "",
    val userId: String = "",
    val categoryId: String = "",
    val bestScore: Int = 0,
    val starsEarned: Int = 0,
    val expEarned: Int = 0,
    val completedQuestions: Int = 0,
    val updatedAt: Long = System.currentTimeMillis()
)
