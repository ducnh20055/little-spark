package com.example.littlespark.model

data class QuickQuizItem(
    val id: String = "",
    val category: String = "animals",
    val prompt: String = "",
    val emoji: String = "🐶",
    val options: List<String> = emptyList(),
    val correctAnswer: String = "",
    val explanationVi: String = "",
    val level: Int = 1,
    val sortOrder: Int = 0
)
