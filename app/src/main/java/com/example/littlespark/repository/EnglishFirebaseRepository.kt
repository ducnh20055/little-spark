package com.example.littlespark.repository

import com.example.littlespark.model.EnglishMatchItem
import com.example.littlespark.model.EnglishProgressItem
import com.example.littlespark.model.EnglishQuizQuestionItem
import com.example.littlespark.model.EnglishTopicItem
import com.example.littlespark.model.EnglishWordCardItem
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class EnglishFirebaseRepository {

    private val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }

    suspend fun getTopics(): List<EnglishTopicItem> {
        return try {
            val snapshot = firestore.collection("english_topics")
                .whereEqualTo("isActive", true)
                .get()
                .await()
            val list = snapshot.toObjects(EnglishTopicItem::class.java)
            if (list.isNotEmpty()) list.sortedBy { it.sortOrder } else defaultTopics()
        } catch (_: Exception) {
            defaultTopics()
        }
    }

    suspend fun getWordCardsForTopic(topicId: String): List<EnglishWordCardItem> {
        return try {
            val snapshot = firestore.collection("english_word_cards")
                .whereEqualTo("topicId", topicId)
                .get()
                .await()
            val list = snapshot.toObjects(EnglishWordCardItem::class.java)
            if (list.isNotEmpty()) list.sortedBy { it.sortOrder } else defaultCardsForTopic(topicId)
        } catch (_: Exception) {
            defaultCardsForTopic(topicId)
        }
    }

    suspend fun getQuizQuestionsForTopic(topicId: String): List<EnglishQuizQuestionItem> {
        return try {
            val snapshot = firestore.collection("english_quiz_questions")
                .whereEqualTo("topicId", topicId)
                .get()
                .await()
            val list = snapshot.toObjects(EnglishQuizQuestionItem::class.java)
            if (list.isNotEmpty()) list.sortedBy { it.sortOrder } else defaultQuizForTopic(topicId)
        } catch (_: Exception) {
            defaultQuizForTopic(topicId)
        }
    }

    suspend fun saveEnglishProgress(progress: EnglishProgressItem) {
        if (progress.userId.isBlank() || progress.userId.startsWith("mock_")) return
        try {
            val docRef = firestore.collection("english_progress").document("${progress.userId}_${progress.topicId}")
            docRef.set(progress).await()
        } catch (_: Exception) {}
    }

    private fun defaultTopics(): List<EnglishTopicItem> = listOf(
        EnglishTopicItem("alphabet", "Alphabet", "A • B • C", "🔤", "#FF5C6BC0", 1),
        EnglishTopicItem("phonics", "Phonics", "Cat • Bat", "🗣️", "#FF26A69A", 2),
        EnglishTopicItem("animals", "Animals", "Dog • Cat", "🐶", "#FFFF8A65", 3),
        EnglishTopicItem("colors", "Colors", "Red • Blue", "🎨", "#FFAB47BC", 4),
        EnglishTopicItem("fruits", "Fruits", "Apple • Mango", "🍎", "#FF42A5F5", 5),
        EnglishTopicItem("greetings", "Greetings", "Hello • Bye", "👋", "#FFFFCA28", 6)
    )

    private fun defaultCardsForTopic(topicId: String): List<EnglishWordCardItem> = when (topicId.lowercase()) {
        "alphabet" -> listOf(
            EnglishWordCardItem("ew_a1", "alphabet", "Apple", "/ˈæp.əl/", "Quả táo", "A is for Apple.", "🍎", null, 1, 1),
            EnglishWordCardItem("ew_a2", "alphabet", "Ball", "/bɔːl/", "Quả bóng", "B is for Ball.", "⚽", null, 1, 2),
            EnglishWordCardItem("ew_a3", "alphabet", "Cat", "/kæt/", "Con mèo", "C is for Cat.", "🐱", null, 1, 3)
        )
        "animals" -> listOf(
            EnglishWordCardItem("ew_an1", "animals", "Dog", "/dɒɡ/", "Con chó", "The dog barks.", "🐶", null, 1, 1),
            EnglishWordCardItem("ew_an2", "animals", "Cat", "/kæt/", "Con mèo", "The cat purrs.", "🐱", null, 1, 2),
            EnglishWordCardItem("ew_an3", "animals", "Lion", "/ˈlaɪ.ən/", "Con sư tử", "The lion roars.", "🦁", null, 1, 3)
        )
        else -> listOf(
            EnglishWordCardItem("ew_c1", "colors", "Red", "/red/", "Màu đỏ", "The apple is red.", "🔴", null, 1, 1),
            EnglishWordCardItem("ew_c2", "colors", "Blue", "/bluː/", "Màu xanh dương", "The sky is blue.", "🔵", null, 1, 2),
            EnglishWordCardItem("ew_c3", "colors", "Yellow", "/ˈjel.əʊ/", "Màu vàng", "The sun is yellow.", "🟡", null, 1, 3)
        )
    }

    private fun defaultQuizForTopic(topicId: String): List<EnglishQuizQuestionItem> = when (topicId.lowercase()) {
        "alphabet" -> listOf(
            EnglishQuizQuestionItem("eq_a1", "alphabet", "Which letter is for Apple?", "🍎", listOf("A", "B", "C", "D"), "A", "A stands for Apple.", 1, 1),
            EnglishQuizQuestionItem("eq_a2", "alphabet", "Which letter comes after A?", "🔤", listOf("B", "C", "D", "E"), "B", "B comes right after A.", 1, 2)
        )
        "animals" -> listOf(
            EnglishQuizQuestionItem("eq_an1", "animals", "Which animal says 'Woof Woof'?", "🐶", listOf("Dog", "Cat", "Lion", "Monkey"), "Dog", "Dog barks woof woof.", 1, 1),
            EnglishQuizQuestionItem("eq_an2", "animals", "Who is the king of the jungle?", "🦁", listOf("Lion", "Dog", "Cat", "Rabbit"), "Lion", "Lion is the king.", 1, 2)
        )
        else -> listOf(
            EnglishQuizQuestionItem("eq_c1", "colors", "What color is a ripe apple?", "🍎", listOf("Red", "Blue", "Green", "Yellow"), "Red", "Red is the color of ripe apples.", 1, 1),
            EnglishQuizQuestionItem("eq_c2", "colors", "What color is the clear sky?", "🔵", listOf("Blue", "Red", "Yellow", "Purple"), "Blue", "The clear sky is blue.", 1, 2)
        )
    }
}
