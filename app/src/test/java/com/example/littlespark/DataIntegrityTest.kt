package com.example.littlespark

import com.example.littlespark.model.*
import com.example.littlespark.ui.screens.defaultAccountAvatars
import org.junit.Assert.*
import org.junit.Test

class DataIntegrityTest {

    @Test
    fun testEnglishVocabularySizeAndCompleteness() {
        val topics = defaultEnglishTopics()
        assertTrue("Topics list should not be empty", topics.isNotEmpty())

        val allCards = topics.flatMap { englishCardsFor(it.id) }
        assertTrue("English vocabulary cards must be at least 50, found: ${allCards.size}", allCards.size >= 50)

        // Verify each card has valid content
        allCards.forEach { card ->
            assertFalse("Word should not be blank", card.word.isBlank())
            assertFalse("Meaning should not be blank", card.meaningVi.isBlank())
            assertFalse("Emoji should not be blank", card.emoji.isBlank())
            // Check no math symbols in English content
            val combined = (card.word + card.meaningVi + card.exampleSentence).lowercase()
            assertFalse("English content should not contain math symbols", combined.contains("+") || combined.contains("×") || combined.contains("÷"))
        }
    }

    @Test
    fun testEnglishPictureQuizQuestionsSize() {
        val questions = englishQuestionsFor("general")
        assertTrue("Picture quiz questions must be at least 50, found: ${questions.size}", questions.size >= 50)

        questions.forEach { q ->
            assertEquals("Each question must have 4 options", 4, q.options.size)
            assertTrue("Correct answer must be one of the options", q.options.contains(q.correctAnswer))
            assertFalse("Prompt should not be blank", q.prompt.isBlank())
        }
    }

    @Test
    fun testEnglishMatchingPairsSizeAndStructure() {
        val pairs = englishMatchingPairs()
        assertTrue("Matching pairs must be at least 50, found: ${pairs.size}", pairs.size >= 50)

        pairs.forEach { pair ->
            assertFalse("English word in match pair must not be blank", pair.englishWord.isBlank())
            assertFalse("Vietnamese meaning in match pair must not be blank", pair.vietnameseMeaning.isBlank())
            assertFalse("Emoji in match pair must not be blank", pair.emoji.isBlank())
        }
    }

    @Test
    fun testDefaultAccountAvatarsCountAndUniqueness() {
        val avatars = defaultAccountAvatars()
        assertEquals("There must be exactly 20 default avatars", 20, avatars.size)

        val uniqueIds = avatars.map { it.id }.toSet()
        assertEquals("All avatar IDs must be unique", avatars.size, uniqueIds.size)

        avatars.forEach { av ->
            assertFalse("Avatar label must not be blank", av.label.isBlank())
            assertFalse("Avatar emoji must not be blank", av.emoji.isBlank())
            // Ensure no human face emojis (like 👦, 👧, 👨, 👩, etc.)
            val emoji = av.emoji
            assertFalse("Avatar should not be human face", emoji.contains("👦") || emoji.contains("👧") || emoji.contains("👨") || emoji.contains("👩"))
        }
    }

    @Test
    fun testPreMathsQuestionsIntegrity() {
        val categories = listOf(
            MathCategory("Tables", androidx.compose.ui.graphics.Color.Red, "2x2", "🐘"),
            MathCategory("Numbers", androidx.compose.ui.graphics.Color.Blue, "1 2 3", "🐹"),
            MathCategory("Addition", androidx.compose.ui.graphics.Color.Green, "1+1=2", "🐯"),
            MathCategory("Subtraction", androidx.compose.ui.graphics.Color.Yellow, "6-4=2", "🦌"),
            MathCategory("Multiplication", androidx.compose.ui.graphics.Color.Cyan, "2x4=8", "🦘"),
            MathCategory("Division", androidx.compose.ui.graphics.Color.Magenta, "6/2=3", "🐧")
        )

        categories.forEach { cat ->
            val questions = sampleQuestionsFor(cat)
            assertTrue("Math category ${cat.title} should have questions", questions.isNotEmpty())
            questions.forEach { q ->
                assertEquals("Math question options count should be 4", 4, q.options.size)
                assertTrue("Math correct answer must be in options", q.options.contains(q.correctAnswer))
            }
        }
    }
}
