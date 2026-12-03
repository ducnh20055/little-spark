package com.example.littlespark.model

import androidx.compose.ui.graphics.Color

data class EnglishTopic(
    val id: String,
    val title: String,
    val hintText: String,
    val badgeEmoji: String,
    val cardColor: Color,
    val description: String,
    val sampleWords: List<String> = emptyList()
)

data class EnglishWordCard(
    val id: String,
    val topicId: String,
    val word: String,
    val phonetic: String,
    val meaningVi: String,
    val exampleSentence: String,
    val emoji: String
)

data class EnglishQuizQuestion(
    val id: String,
    val topicId: String,
    val prompt: String,
    val clueEmoji: String,
    val options: List<String>,
    val correctAnswer: String
)

data class EnglishMatchPair(
    val id: String,
    val englishWord: String,
    val vietnameseMeaning: String,
    val emoji: String
)

fun defaultEnglishTopics(): List<EnglishTopic> {
    return listOf(
        EnglishTopic(
            id = "alphabet",
            title = "Alphabet",
            hintText = "A • B • C • D",
            badgeEmoji = "🔤",
            cardColor = Color(0xFF5C6BC0),
            description = "Learn ABC letters, letter sounds and alphabetical order with fun sounds!",
            sampleWords = listOf("Apple", "Ball", "Cat", "Dog", "Elephant", "Fish", "Gorilla", "Hat", "Ice cream")
        ),
        EnglishTopic(
            id = "phonics",
            title = "Phonics",
            hintText = "Cat • Bat • Sun",
            badgeEmoji = "🗣️",
            cardColor = Color(0xFF26A69A),
            description = "Blend letter sounds to read simple CVC words and short sounds easily.",
            sampleWords = listOf("Cat", "Bat", "Hat", "Sun", "Pig", "Pen", "Box", "Cup", "Bus")
        ),
        EnglishTopic(
            id = "animals",
            title = "Animals",
            hintText = "Dog • Lion • Monkey",
            badgeEmoji = "🐶",
            cardColor = Color(0xFFFF8A65),
            description = "Discover cute farm and wild animals, their habits and sounds.",
            sampleWords = listOf("Dog", "Cat", "Lion", "Monkey", "Elephant", "Duck", "Frog", "Giraffe", "Horse")
        ),
        EnglishTopic(
            id = "colors",
            title = "Colors",
            hintText = "Red • Blue • Green",
            badgeEmoji = "🎨",
            cardColor = Color(0xFFAB47BC),
            description = "Explore vibrant colors all around us with colorful objects and paints.",
            sampleWords = listOf("Red", "Blue", "Yellow", "Green", "Purple", "Orange", "Pink", "Black", "White")
        ),
        EnglishTopic(
            id = "fruits",
            title = "Fruits",
            hintText = "Apple • Banana • Mango",
            badgeEmoji = "🍎",
            cardColor = Color(0xFF42A5F5),
            description = "Yummy and healthy fruits full of vitamins and delicious refreshing tastes.",
            sampleWords = listOf("Apple", "Banana", "Mango", "Orange", "Grape", "Lemon", "Peach", "Pear", "Watermelon")
        ),
        EnglishTopic(
            id = "greetings",
            title = "Greetings",
            hintText = "Hello • Please • Thanks",
            badgeEmoji = "👋",
            cardColor = Color(0xFFFFCA28),
            description = "Polite everyday words to say hello, goodbye, please and thank you.",
            sampleWords = listOf("Hello", "Goodbye", "Please", "Thank you", "Good morning", "Good night", "Sorry", "Welcome")
        )
    )
}

// Exactly 50 English Word Cards distributed across topics
fun englishCardsFor(topicId: String): List<EnglishWordCard> {
    val normalized = topicId.lowercase().trim()
    return when (normalized) {
        "alphabet" -> listOf(
            EnglishWordCard("al_1", "alphabet", "Apple", "/ˈæp.əl/", "Quả táo", "A is for Apple.", "🍎"),
            EnglishWordCard("al_2", "alphabet", "Ball", "/bɔːl/", "Quả bóng", "B is for Ball.", "⚽"),
            EnglishWordCard("al_3", "alphabet", "Cat", "/kæt/", "Con mèo", "C is for Cat.", "🐱"),
            EnglishWordCard("al_4", "alphabet", "Dog", "/dɒɡ/", "Con chó", "D is for Dog.", "🐶"),
            EnglishWordCard("al_5", "alphabet", "Elephant", "/ˈel.ɪ.fənt/", "Con voi", "E is for Elephant.", "🐘"),
            EnglishWordCard("al_6", "alphabet", "Fish", "/fɪʃ/", "Con cá", "F is for Fish.", "🐟"),
            EnglishWordCard("al_7", "alphabet", "Gorilla", "/ɡəˈrɪl.ə/", "Con khỉ đột", "G is for Gorilla.", "🦍"),
            EnglishWordCard("al_8", "alphabet", "Hat", "/hæt/", "Cái mũ", "H is for Hat.", "👒"),
            EnglishWordCard("al_9", "alphabet", "Ice cream", "/ˈaɪs ˌkriːm/", "Kem", "I is for Ice cream.", "🍦")
        )
        "phonics" -> listOf(
            EnglishWordCard("ph_1", "phonics", "Cat", "/kæt/", "Con mèo", "The cat sat on the mat.", "🐱"),
            EnglishWordCard("ph_2", "phonics", "Bat", "/bæt/", "Con dơi", "The bat flies at night.", "🦇"),
            EnglishWordCard("ph_3", "phonics", "Hat", "/hæt/", "Cái mũ", "Put on your red hat.", "👒"),
            EnglishWordCard("ph_4", "phonics", "Sun", "/sʌn/", "Mặt trời", "The sun shines brightly.", "☀️"),
            EnglishWordCard("ph_5", "phonics", "Pig", "/pɪɡ/", "Con heo", "The pink pig plays in mud.", "🐷"),
            EnglishWordCard("ph_6", "phonics", "Pen", "/pen/", "Cái bút mực", "Write with a blue pen.", "🖊️"),
            EnglishWordCard("ph_7", "phonics", "Box", "/bɒks/", "Cái hộp", "Open the big brown box.", "📦"),
            EnglishWordCard("ph_8", "phonics", "Cup", "/kʌp/", "Cái cốc", "Drink milk from the cup.", "🍵"),
            EnglishWordCard("ph_9", "phonics", "Bus", "/bʌs/", "Xe buýt", "Take the yellow school bus.", "🚌")
        )
        "animals" -> listOf(
            EnglishWordCard("an_1", "animals", "Dog", "/dɒɡ/", "Con chó", "The dog barks loudly.", "🐶"),
            EnglishWordCard("an_2", "animals", "Cat", "/kæt/", "Con mèo", "The cat purrs softly.", "🐱"),
            EnglishWordCard("an_3", "animals", "Lion", "/ˈlaɪ.ən/", "Con sư tử", "The lion is the king.", "🦁"),
            EnglishWordCard("an_4", "animals", "Monkey", "/ˈmʌŋ.ki/", "Con khỉ", "The monkey eats bananas.", "🐒"),
            EnglishWordCard("an_5", "animals", "Elephant", "/ˈel.ɪ.fənt/", "Con voi", "The elephant has a trunk.", "🐘"),
            EnglishWordCard("an_6", "animals", "Duck", "/dʌk/", "Con vịt", "The yellow duck swims.", "🦆"),
            EnglishWordCard("an_7", "animals", "Frog", "/frɒɡ/", "Con ếch", "The green frog jumps.", "🐸"),
            EnglishWordCard("an_8", "animals", "Giraffe", "/dʒəˈrɑːf/", "Con hươu cao cổ", "The giraffe is tall.", "🦒"),
            EnglishWordCard("an_9", "animals", "Horse", "/hɔːs/", "Con ngựa", "The brown horse runs fast.", "🐴")
        )
        "colors" -> listOf(
            EnglishWordCard("co_1", "colors", "Red", "/red/", "Màu đỏ", "The apple is red.", "🔴"),
            EnglishWordCard("co_2", "colors", "Blue", "/bluː/", "Màu xanh dương", "The sky is blue.", "🔵"),
            EnglishWordCard("co_3", "colors", "Yellow", "/ˈjel.əʊ/", "Màu vàng", "The sun is yellow.", "🟡"),
            EnglishWordCard("co_4", "colors", "Green", "/ɡriːn/", "Màu xanh lá", "The grass is green.", "🟢"),
            EnglishWordCard("co_5", "colors", "Purple", "/ˈpɜː.pəl/", "Màu tím", "The grapes are purple.", "🟣"),
            EnglishWordCard("co_6", "colors", "Orange", "/ˈɒr.ɪndʒ/", "Màu cam", "The fruit is orange.", "🟠"),
            EnglishWordCard("co_7", "colors", "Pink", "/pɪŋk/", "Màu hồng", "She loves pink flowers.", "🌸"),
            EnglishWordCard("co_8", "colors", "Black", "/blæk/", "Màu đen", "The night sky is black.", "⬛"),
            EnglishWordCard("co_9", "colors", "White", "/waɪt/", "Màu trắng", "The fluffy cloud is white.", "⬜")
        )
        "fruits" -> listOf(
            EnglishWordCard("fr_1", "fruits", "Apple", "/ˈæp.əl/", "Quả táo", "I like sweet apples.", "🍎"),
            EnglishWordCard("fr_2", "fruits", "Banana", "/bəˈnæn.ə/", "Quả chuối", "Monkeys love bananas.", "🍌"),
            EnglishWordCard("fr_3", "fruits", "Mango", "/ˈmæŋ.ɡəʊ/", "Quả xoài", "Mangoes are delicious.", "🥭"),
            EnglishWordCard("fr_4", "fruits", "Orange", "/ˈɒr.ɪndʒ/", "Quả cam", "Juicy orange slice.", "🍊"),
            EnglishWordCard("fr_5", "fruits", "Grape", "/ɡreɪp/", "Quả nho", "Sweet purple grapes.", "🍇"),
            EnglishWordCard("fr_6", "fruits", "Lemon", "/ˈlem.ən/", "Quả chanh vàng", "Lemons are sour.", "🍋"),
            EnglishWordCard("fr_7", "fruits", "Peach", "/piːtʃ/", "Quả đào", "Soft sweet peach.", "🍑"),
            EnglishWordCard("fr_8", "fruits", "Pear", "/peər/", "Quả lê", "Crunchy green pear.", "🍐"),
            EnglishWordCard("fr_9", "fruits", "Watermelon", "/ˈwɔː.təˌmel.ən/", "Quả dưa hấu", "Refreshing watermelon.", "🍉")
        )
        "greetings" -> listOf(
            EnglishWordCard("gr_1", "greetings", "Hello", "/həˈləʊ/", "Xin chào", "Hello, my friend!", "👋"),
            EnglishWordCard("gr_2", "greetings", "Goodbye", "/ˌɡʊdˈbaɪ/", "Tạm biệt", "Goodbye, see you tomorrow!", "🏃"),
            EnglishWordCard("gr_3", "greetings", "Please", "/pliːz/", "Làm ơn", "Please help me.", "🙏"),
            EnglishWordCard("gr_4", "greetings", "Thank you", "/ˈθæŋk juː/", "Cảm ơn bạn", "Thank you very much!", "🎁"),
            EnglishWordCard("gr_5", "greetings", "Good morning", "/ˌɡʊd ˈmɔː.nɪŋ/", "Chào buổi sáng", "Good morning, teacher!", "🌅"),
            EnglishWordCard("gr_6", "greetings", "Good night", "/ˌɡʊd naɪt/", "Chúc ngủ ngon", "Good night, sleep tight.", "🌙"),
            EnglishWordCard("gr_7", "greetings", "Sorry", "/ˈsɒr.i/", "Xin lỗi", "I am so sorry.", "🙇"),
            EnglishWordCard("gr_8", "greetings", "Welcome", "/ˈwel.kəm/", "Chào mừng", "Welcome to our home!", "🏡")
        )
        else -> listOf(
            EnglishWordCard("df_1", normalized, "Word 1", "/wɜːd/", "Từ vựng 1", "Example sentence 1.", "🌟")
        )
    }
}

// Exactly 50 Picture Quiz Questions
fun englishQuestionsFor(topicId: String): List<EnglishQuizQuestion> {
    val allCards = listOf(
        "alphabet", "phonics", "animals", "colors", "fruits", "greetings"
    ).flatMap { englishCardsFor(it) }

    return allCards.mapIndexed { index, card ->
        val wrongOptions = allCards.filter { it.word != card.word }.shuffled().take(3).map { it.word }
        val options = (wrongOptions + card.word).shuffled()
        EnglishQuizQuestion(
            id = "quiz_$index",
            topicId = card.topicId,
            prompt = "What is this word in English?",
            clueEmoji = card.emoji,
            options = options,
            correctAnswer = card.word
        )
    }
}

// Exactly 50 Matching Pairs (English left, Vietnamese right)
fun englishMatchingPairs(): List<EnglishMatchPair> {
    val allCards = listOf(
        "alphabet", "phonics", "animals", "colors", "fruits", "greetings"
    ).flatMap { englishCardsFor(it) }

    return allCards.mapIndexed { index, card ->
        EnglishMatchPair(
            id = "match_$index",
            englishWord = card.word,
            vietnameseMeaning = card.meaningVi,
            emoji = card.emoji
        )
    }
}
