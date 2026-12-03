package com.example.littlespark.repository

import com.example.littlespark.model.MathCategoryItem
import com.example.littlespark.model.MathLessonItem
import com.example.littlespark.model.MathProgressItem
import com.example.littlespark.model.MathQuestionItem
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class PreMathFirebaseRepository {

    private val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }

    suspend fun getCategories(): List<MathCategoryItem> {
        return try {
            val snapshot = firestore.collection("math_categories")
                .whereEqualTo("isActive", true)
                .get()
                .await()
            val list = snapshot.toObjects(MathCategoryItem::class.java)
            if (list.isNotEmpty()) list.sortedBy { it.sortOrder } else defaultMathCategories()
        } catch (_: Exception) {
            defaultMathCategories()
        }
    }

    suspend fun getQuestionsForCategory(categoryId: String): List<MathQuestionItem> {
        return try {
            val snapshot = firestore.collection("math_questions")
                .whereEqualTo("categoryId", categoryId)
                .get()
                .await()
            val list = snapshot.toObjects(MathQuestionItem::class.java)
            if (list.isNotEmpty()) list.sortedBy { it.sortOrder } else defaultQuestionsForCategory(categoryId)
        } catch (_: Exception) {
            defaultQuestionsForCategory(categoryId)
        }
    }

    suspend fun saveMathProgress(progress: MathProgressItem) {
        if (progress.userId.isBlank() || progress.userId.startsWith("mock_")) return
        try {
            val docRef = firestore.collection("math_progress").document("${progress.userId}_${progress.categoryId}")
            docRef.set(progress).await()
        } catch (_: Exception) {}
    }

    private fun defaultMathCategories(): List<MathCategoryItem> = listOf(
        MathCategoryItem("counting", "Counting", "Tập đếm 1 đến 10", "🐹", "#FF80DEEA", 1),
        MathCategoryItem("addition", "Addition", "Phép cộng phạm vi 10", "🐯", "#FFFF8A65", 2),
        MathCategoryItem("subtraction", "Subtraction", "Phép trừ phạm vi 10", "🦌", "#FFAB47BC", 3),
        MathCategoryItem("shapes", "Shapes", "Hình khối vui nhộn", "🦘", "#FF42A5F5", 4),
        MathCategoryItem("comparison", "Comparison", "So sánh Nhiều / Ít", "🐧", "#FFFFCA28", 5),
        MathCategoryItem("patterns", "Patterns", "Quy luật dãy số", "🐘", "#FF26A69A", 6)
    )

    private fun defaultQuestionsForCategory(categoryId: String): List<MathQuestionItem> = when (categoryId) {
        "counting" -> listOf(
            MathQuestionItem("mq_c1", "counting", "Có bao nhiêu quả táo trên cây?", "🍎🍎🍎", null, listOf("2", "3", "4", "5"), "3", "Đếm từng quả từ trái sang phải.", 1, 1),
            MathQuestionItem("mq_c2", "counting", "Đếm số con gấu con trong hình:", "🐻🐻", null, listOf("1", "2", "3", "4"), "2", "Có 2 chú gấu con.", 1, 2),
            MathQuestionItem("mq_c3", "counting", "Có mấy ngôi sao lấp lánh?", "⭐🌟⭐🌟⭐", null, listOf("3", "4", "5", "6"), "5", "Đếm đủ 5 ngôi sao.", 1, 3)
        )
        "addition" -> listOf(
            MathQuestionItem("mq_a1", "addition", "1 + 1 bằng bao nhiêu?", "🍎 + 🍎", "1 + 1 = ?", listOf("1", "2", "3", "4"), "2", "Gộp 1 quả táo với 1 quả táo.", 1, 1),
            MathQuestionItem("mq_a2", "addition", "2 + 3 bằng bao nhiêu?", "🎈🎈 + 🎈🎈🎈", "2 + 3 = ?", listOf("4", "5", "6", "7"), "5", "Đếm tổng số bong bóng.", 1, 2),
            MathQuestionItem("mq_a3", "addition", "4 + 2 bằng bao nhiêu?", "🐟🐟🐟🐟 + 🐟🐟", "4 + 2 = ?", listOf("5", "6", "7", "8"), "6", "Gộp 4 và 2.", 1, 3)
        )
        else -> listOf(
            MathQuestionItem("mq_s1", "subtraction", "5 - 2 bằng bao nhiêu?", "🍪🍪🍪🍪🍪 - 🍪🍪", "5 - 2 = ?", listOf("2", "3", "4", "5"), "3", "Bớt đi 2 bánh quy.", 1, 1),
            MathQuestionItem("mq_s2", "subtraction", "4 - 1 bằng bao nhiêu?", "🐥🐥🐥🐥 - 🐥", "4 - 1 = ?", listOf("2", "3", "4", "5"), "3", "Bớt đi 1 chú vịt.", 1, 2)
        )
    }
}
