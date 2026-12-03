package com.example.littlespark.repository

import com.example.littlespark.model.*
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

object LittleSparkSeedData {

    suspend fun seedFirestoreData() {
        val firestore = FirebaseFirestore.getInstance()

        try {
            // Seed Pre-Maths Categories
            val mathCategories = listOf(
                MathCategoryItem("counting", "Counting", "Tập đếm 1 đến 10", "🐹", "#FF00D2E6", 1),
                MathCategoryItem("addition", "Addition", "Phép cộng phạm vi 10", "🐯", "#FFFF8A65", 2),
                MathCategoryItem("subtraction", "Subtraction", "Phép trừ phạm vi 10", "🦌", "#FFAB47BC", 3),
                MathCategoryItem("shapes", "Shapes", "Hình khối vui nhộn", "🦘", "#FF42A5F5", 4),
                MathCategoryItem("comparison", "Comparison", "So sánh Nhiều / Ít", "🐧", "#FFFFCA28", 5),
                MathCategoryItem("patterns", "Patterns", "Quy luật dãy số", "🐘", "#FF26A69A", 6)
            )
            for (cat in mathCategories) {
                firestore.collection("math_categories").document(cat.id).set(cat).await()
            }

            // Seed Pre-Maths Questions (18 questions)
            val mathQuestions = listOf(
                MathQuestionItem("mq1", "counting", "Có bao nhiêu quả táo trên cây?", "🍎🍎🍎", null, listOf("2", "3", "4", "5"), "3", "Đếm 1, 2, 3.", 1, 1),
                MathQuestionItem("mq2", "counting", "Đếm số con gấu con trong hình:", "🐻🐻", null, listOf("1", "2", "3", "4"), "2", "Có 2 chú gấu.", 1, 2),
                MathQuestionItem("mq3", "counting", "Có mấy ngôi sao lấp lánh?", "⭐🌟⭐🌟⭐", null, listOf("3", "4", "5", "6"), "5", "Đếm đủ 5 ngôi sao.", 1, 3),
                MathQuestionItem("mq4", "addition", "1 + 1 bằng bao nhiêu?", "🍎 + 🍎", "1 + 1 = ?", listOf("1", "2", "3", "4"), "2", "Gộp 1 và 1 thành 2.", 1, 1),
                MathQuestionItem("mq5", "addition", "2 + 3 bằng bao nhiêu?", "🎈🎈 + 🎈🎈🎈", "2 + 3 = ?", listOf("4", "5", "6", "7"), "5", "Đếm tổng số bóng.", 1, 2),
                MathQuestionItem("mq6", "addition", "4 + 2 bằng bao nhiêu?", "🐟🐟🐟🐟 + 🐟🐟", "4 + 2 = ?", listOf("5", "6", "7", "8"), "6", "4 cộng thêm 2.", 1, 3),
                MathQuestionItem("mq7", "subtraction", "5 - 2 bằng bao nhiêu?", "🍪🍪🍪🍪🍪 - 🍪🍪", "5 - 2 = ?", listOf("2", "3", "4", "5"), "3", "Bớt đi 2 cái bánh.", 1, 1),
                MathQuestionItem("mq8", "subtraction", "4 - 1 bằng bao nhiêu?", "🐥🐥🐥🐥 - 🐥", "4 - 1 = ?", listOf("2", "3", "4", "5"), "3", "Bớt đi 1 con vịt.", 1, 2),
                MathQuestionItem("mq9", "subtraction", "6 - 3 bằng bao nhiêu?", "🚗🚗🚗🚗🚗🚗 - 🚗🚗🚗", "6 - 3 = ?", listOf("2", "3", "4", "5"), "3", "Bớt đi 3 xe.", 1, 3),
                MathQuestionItem("mq10", "shapes", "Hình nào dưới đây là Hình Tròn?", "🔴", null, listOf("Hình Tròn", "Hình Vuông", "Hình Tam Giác", "Hình Chữ Nhật"), "Hình Tròn", "Hình tròn tròn xoe.", 1, 1),
                MathQuestionItem("mq11", "shapes", "Hình vuông có mấy góc vuông?", "🟩", null, listOf("2 góc", "3 góc", "4 góc", "5 góc"), "4 góc", "4 góc vuông bằng nhau.", 1, 2),
                MathQuestionItem("mq12", "shapes", "Hình tam giác có bao nhiêu cạnh?", "🔺", null, listOf("2 cạnh", "3 cạnh", "4 cạnh", "5 cạnh"), "3 cạnh", "Đếm 3 cạnh.", 1, 3),
                MathQuestionItem("mq13", "comparison", "Bên nào có nhiều quả dâu hơn?", "🍓🍓🍓 vs 🍓", null, listOf("Bên trái 3 quả", "Bên phải 1 quả", "Bằng nhau", "Không có quả nào"), "Bên trái 3 quả", "3 quả nhiều hơn 1 quả.", 1, 1),
                MathQuestionItem("mq14", "comparison", "Số nào lớn hơn số 3?", "3 vs 7", null, listOf("1", "2", "3", "7"), "7", "7 lớn hơn 3.", 1, 2),
                MathQuestionItem("mq15", "comparison", "Số nào nhỏ hơn số 5?", "5 vs 2", null, listOf("2", "5", "6", "8"), "2", "2 nhỏ hơn 5.", 1, 3),
                MathQuestionItem("mq16", "patterns", "Điền số tiếp theo: 1, 2, 3, ...?", "1 -> 2 -> 3 -> ?", null, listOf("4", "5", "6", "7"), "4", "Tăng thêm 1 đơn vị.", 1, 1),
                MathQuestionItem("mq17", "patterns", "Điền số tiếp theo: 2, 4, 6, ...?", "2 -> 4 -> 6 -> ?", null, listOf("7", "8", "9", "10"), "8", "Dãy số chẵn tăng 2.", 1, 2),
                MathQuestionItem("mq18", "patterns", "Điền số còn thiếu: 5, 4, 3, ...?", "5 -> 4 -> 3 -> ?", null, listOf("1", "2", "3", "0"), "2", "Đếm lùi bớt 1.", 1, 3)
            )
            for (q in mathQuestions) {
                firestore.collection("math_questions").document(q.id).set(q).await()
            }

            // Seed English Topics
            val englishTopics = listOf(
                EnglishTopicItem("alphabet", "Alphabet", "A • B • C", "🔤", "#FF5C6BC0", 1),
                EnglishTopicItem("phonics", "Phonics", "Cat • Bat", "🗣️", "#FF26A69A", 2),
                EnglishTopicItem("animals", "Animals", "Dog • Cat", "🐶", "#FFFF8A65", 3),
                EnglishTopicItem("colors", "Colors", "Red • Blue", "🎨", "#FFAB47BC", 4),
                EnglishTopicItem("fruits", "Fruits", "Apple • Mango", "🍎", "#FF42A5F5", 5),
                EnglishTopicItem("greetings", "Greetings", "Hello • Bye", "👋", "#FFFFCA28", 6)
            )
            for (top in englishTopics) {
                firestore.collection("english_topics").document(top.id).set(top).await()
            }

            // Seed English Word Cards (18 cards)
            val englishCards = listOf(
                EnglishWordCardItem("eq_c1", "alphabet", "Apple", "/ˈæp.əl/", "Quả táo", "A is for Apple.", "🍎", null, 1, 1),
                EnglishWordCardItem("eq_c2", "alphabet", "Ball", "/bɔːl/", "Quả bóng", "B is for Ball.", "⚽", null, 1, 2),
                EnglishWordCardItem("eq_c3", "alphabet", "Cat", "/kæt/", "Con mèo", "C is for Cat.", "🐱", null, 1, 3),
                EnglishWordCardItem("eq_c4", "phonics", "Cat", "/kæt/", "Con mèo", "The cat sat on mat.", "🐱", null, 1, 1),
                EnglishWordCardItem("eq_c5", "phonics", "Bat", "/bæt/", "Cây gậy", "Hit with a bat.", "🦇", null, 1, 2),
                EnglishWordCardItem("eq_c6", "phonics", "Sun", "/sʌn/", "Mặt trời", "The sun shines.", "☀️", null, 1, 3),
                EnglishWordCardItem("eq_c7", "animals", "Dog", "/dɒɡ/", "Con chó", "Dog barks loudly.", "🐶", null, 1, 1),
                EnglishWordCardItem("eq_c8", "animals", "Lion", "/ˈlaɪ.ən/", "Con sư tử", "Lion is the king.", "🦁", null, 1, 2),
                EnglishWordCardItem("eq_c9", "animals", "Monkey", "/ˈmʌŋ.ki/", "Con khỉ", "Monkey eats banana.", "🐒", null, 1, 3),
                EnglishWordCardItem("eq_c10", "colors", "Red", "/red/", "Màu đỏ", "Apple is red.", "🔴", null, 1, 1),
                EnglishWordCardItem("eq_c11", "colors", "Blue", "/bluː/", "Màu xanh dương", "Sky is blue.", "🔵", null, 1, 2),
                EnglishWordCardItem("eq_c12", "colors", "Yellow", "/ˈjel.əʊ/", "Màu vàng", "Sun is yellow.", "🟡", null, 1, 3),
                EnglishWordCardItem("eq_c13", "fruits", "Banana", "/bəˈnæn.ə/", "Quả chuối", "I love bananas.", "🍌", null, 1, 1),
                EnglishWordCardItem("eq_c14", "fruits", "Mango", "/ˈmæŋ.ɡəʊ/", "Quả xoài", "Sweet mango.", "🥭", null, 1, 2),
                EnglishWordCardItem("eq_c15", "fruits", "Grape", "/ɡreɪp/", "Quả nho", "Purple grapes.", "🍇", null, 1, 3),
                EnglishWordCardItem("eq_c16", "greetings", "Hello", "/həˈləʊ/", "Xin chào", "Hello my friend!", "👋", null, 1, 1),
                EnglishWordCardItem("eq_c17", "greetings", "Goodbye", "/ˌɡʊdˈbaɪ/", "Tạm biệt", "Goodbye teacher!", "🏃", null, 1, 2),
                EnglishWordCardItem("eq_c18", "greetings", "Thank you", "/ˈθæŋk juː/", "Cảm ơn", "Thank you so much!", "🎁", null, 1, 3)
            )
            for (card in englishCards) {
                firestore.collection("english_word_cards").document(card.id).set(card).await()
            }

            // Seed English Quiz Questions (15 questions)
            val englishQuizzes = listOf(
                EnglishQuizQuestionItem("eq_q1", "alphabet", "Which letter stands for Apple?", "🍎", listOf("A", "B", "C", "D"), "A", "A is for Apple.", 1, 1),
                EnglishQuizQuestionItem("eq_q2", "alphabet", "Which letter comes after A?", "🔤", listOf("B", "C", "D", "E"), "B", "B comes after A.", 1, 2),
                EnglishQuizQuestionItem("eq_q3", "phonics", "What rhymes with 'Cat'?", "🐱", listOf("Bat", "Dog", "Sun", "Pig"), "Bat", "Cat rhymes with Bat.", 1, 1),
                EnglishQuizQuestionItem("eq_q4", "phonics", "Which word starts with 'S' sound?", "☀️", listOf("Sun", "Cat", "Bat", "Pig"), "Sun", "Sun starts with S.", 1, 2),
                EnglishQuizQuestionItem("eq_q5", "animals", "Which animal says 'Woof Woof'?", "🐶", listOf("Dog", "Cat", "Lion", "Monkey"), "Dog", "Dog barks woof.", 1, 1),
                EnglishQuizQuestionItem("eq_q6", "animals", "Who is king of the jungle?", "🦁", listOf("Lion", "Dog", "Cat", "Rabbit"), "Lion", "Lion is king.", 1, 2),
                EnglishQuizQuestionItem("eq_q7", "animals", "Which animal loves bananas?", "🐒", listOf("Monkey", "Lion", "Dog", "Pig"), "Monkey", "Monkeys love bananas.", 1, 3),
                EnglishQuizQuestionItem("eq_q8", "colors", "What color is a ripe apple?", "🍎", listOf("Red", "Blue", "Green", "Yellow"), "Red", "Apple is red.", 1, 1),
                EnglishQuizQuestionItem("eq_q9", "colors", "What color is the clear sky?", "🔵", listOf("Blue", "Red", "Yellow", "Purple"), "Blue", "Sky is blue.", 1, 2),
                EnglishQuizQuestionItem("eq_q10", "colors", "What color are bananas?", "🍌", listOf("Yellow", "Red", "Blue", "Green"), "Yellow", "Bananas are yellow.", 1, 3),
                EnglishQuizQuestionItem("eq_q11", "fruits", "Which one is a yellow curved fruit?", "🍌", listOf("Banana", "Apple", "Mango", "Grape"), "Banana", "Banana is yellow.", 1, 1),
                EnglishQuizQuestionItem("eq_q12", "fruits", "Which fruit is sweet and orange?", "🍊", listOf("Orange", "Apple", "Grape", "Banana"), "Orange", "Orange fruit.", 1, 2),
                EnglishQuizQuestionItem("eq_q13", "greetings", "What do you say when meeting someone?", "👋", listOf("Hello", "Goodbye", "Please", "Thanks"), "Hello", "Say hello.", 1, 1),
                EnglishQuizQuestionItem("eq_q14", "greetings", "What do you say when leaving?", "🏃", listOf("Goodbye", "Hello", "Please", "Thanks"), "Goodbye", "Say goodbye.", 1, 2),
                EnglishQuizQuestionItem("eq_q15", "greetings", "What do you say when someone gives you a gift?", "🎁", listOf("Thank you", "Hello", "Goodbye", "Please"), "Thank you", "Say thank you.", 1, 3)
            )
            for (quiz in englishQuizzes) {
                firestore.collection("english_quiz_questions").document(quiz.id).set(quiz).await()
            }
        } catch (_: Exception) {}
    }
}
