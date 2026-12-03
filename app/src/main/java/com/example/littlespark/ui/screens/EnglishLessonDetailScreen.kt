package com.example.littlespark.ui.screens

import android.speech.tts.TextToSpeech
import java.util.Locale
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlespark.model.EnglishQuizQuestion
import com.example.littlespark.model.EnglishTopic
import com.example.littlespark.model.EnglishWordCard
import com.example.littlespark.model.defaultEnglishTopics
import com.example.littlespark.model.englishCardsFor
import com.example.littlespark.model.englishQuestionsFor
import com.example.littlespark.ui.components.KidsText
import com.example.littlespark.ui.components.KidsTopAppBar
import com.example.littlespark.ui.theme.LittleSparkTheme

private data class WordCardPalette(
    val topColor: Color,
    val bottomColor: Color,
    val lipColor: Color,
    val pillColor: Color,
    val shadowColor: Color
)

private fun paletteForWordCard(index: Int, word: String): WordCardPalette {
    val normalized = word.trim().lowercase()
    return when {
        normalized.contains("red") || normalized.contains("apple") -> WordCardPalette(
            topColor = Color(0xFFFF3D57),
            bottomColor = Color(0xFFFF7846),
            lipColor = Color(0xFFB71C2E),
            pillColor = Color(0xFFFFD54F),
            shadowColor = Color(0xFFFF3D57).copy(alpha = 0.45f)
        )
        normalized.contains("blue") || normalized.contains("bird") || normalized.contains("fish") -> WordCardPalette(
            topColor = Color(0xFF1E88E5),
            bottomColor = Color(0xFF00BCD4),
            lipColor = Color(0xFF0D47A1),
            pillColor = Color(0xFFFFEB3B),
            shadowColor = Color(0xFF1E88E5).copy(alpha = 0.45f)
        )
        normalized.contains("yellow") || normalized.contains("banana") || normalized.contains("hello") -> WordCardPalette(
            topColor = Color(0xFFFFB300),
            bottomColor = Color(0xFFFF7043),
            lipColor = Color(0xFFE65100),
            pillColor = Color(0xFF69F0AE),
            shadowColor = Color(0xFFFFA000).copy(alpha = 0.45f)
        )
        normalized.contains("green") || normalized.contains("cat") || normalized.contains("mango") -> WordCardPalette(
            topColor = Color(0xFF00C853),
            bottomColor = Color(0xFF1DE9B6),
            lipColor = Color(0xFF00695C),
            pillColor = Color(0xFFFFF176),
            shadowColor = Color(0xFF00C853).copy(alpha = 0.45f)
        )
        normalized.contains("dog") || normalized.contains("orange") || normalized.contains("bat") -> WordCardPalette(
            topColor = Color(0xFFFF6D00),
            bottomColor = Color(0xFFFF4081),
            lipColor = Color(0xFFBF360C),
            pillColor = Color(0xFF80D8FF),
            shadowColor = Color(0xFFFF6D00).copy(alpha = 0.45f)
        )
        else -> {
            val cycle = listOf(
                WordCardPalette(
                    topColor = Color(0xFFFF3D57),
                    bottomColor = Color(0xFFFF7846),
                    lipColor = Color(0xFFB71C2E),
                    pillColor = Color(0xFFFFD54F),
                    shadowColor = Color(0xFFFF3D57).copy(alpha = 0.45f)
                ),
                WordCardPalette(
                    topColor = Color(0xFF2979FF),
                    bottomColor = Color(0xFF00E5FF),
                    lipColor = Color(0xFF1565C0),
                    pillColor = Color(0xFFFFEA00),
                    shadowColor = Color(0xFF2979FF).copy(alpha = 0.45f)
                ),
                WordCardPalette(
                    topColor = Color(0xFF00C853),
                    bottomColor = Color(0xFF64DD17),
                    lipColor = Color(0xFF1B5E20),
                    pillColor = Color(0xFFFFF59D),
                    shadowColor = Color(0xFF00C853).copy(alpha = 0.45f)
                ),
                WordCardPalette(
                    topColor = Color(0xFFD500F9),
                    bottomColor = Color(0xFFFF4081),
                    lipColor = Color(0xFF6A1B9A),
                    pillColor = Color(0xFFFFEA00),
                    shadowColor = Color(0xFFD500F9).copy(alpha = 0.45f)
                ),
                WordCardPalette(
                    topColor = Color(0xFFFF6D00),
                    bottomColor = Color(0xFFFFAB00),
                    lipColor = Color(0xFFBF360C),
                    pillColor = Color(0xFF84FFFF),
                    shadowColor = Color(0xFFFF6D00).copy(alpha = 0.45f)
                )
            )
            cycle[index % cycle.size]
        }
    }
}

private object Candy3DPalette {
    val PureWhite = Color(0xFFFFFFFF)

    val BlueFace = Color(0xFF00B0FF)
    val BlueLip = Color(0xFF0077C2)

    val PinkFace = Color(0xFFFF4081)
    val PinkLip = Color(0xFFC60055)

    val OrangeFace = Color(0xFFFF6D00)
    val OrangeLip = Color(0xFFC43E00)

    val YellowFace = Color(0xFFFFD600)
    val YellowLip = Color(0xFFF57F17)

    val GreenFace = Color(0xFF00E676)
    val GreenLip = Color(0xFF00A152)

    val RedFace = Color(0xFFFF1744)
    val RedLip = Color(0xFFB20024)
}

@Composable
fun EnglishLessonDetailScreen(
    topic: EnglishTopic,
    onBackClick: () -> Unit,
    soundEnabled: Boolean = true,
    cards: List<EnglishWordCard> = remember(topic) { englishCardsFor(topic.id) },
    questions: List<EnglishQuizQuestion> = remember(topic) { englishQuestionsFor(topic.id) }
) {
    val context = LocalContext.current
    val isInspection = LocalInspectionMode.current
    val currentSoundEnabled by rememberUpdatedState(soundEnabled)

    // TextToSpeech setup (Safe for Compose Preview)
    var isTtsReady by remember { mutableStateOf(false) }
    val tts = remember(context, isInspection) {
        if (isInspection) {
            null
        } else {
            var instance: TextToSpeech? = null
            instance = TextToSpeech(context) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    val res = instance?.setLanguage(Locale.US)
                    if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                        instance?.setLanguage(Locale.ENGLISH)
                    }
                    instance?.setSpeechRate(0.85f)
                    isTtsReady = true
                }
            }
            instance
        }
    }

    DisposableEffect(tts) {
        onDispose {
            try {
                tts?.stop()
                tts?.shutdown()
            } catch (_: Exception) {}
        }
    }

    val speakEnglishWord: (String) -> Unit = { word ->
        if (isTtsReady && currentSoundEnabled && tts != null) {
            try {
                tts.stop()
                tts.speak(word, TextToSpeech.QUEUE_FLUSH, null, null)
            } catch (_: Exception) {}
        }
    }

    val effectiveCards = remember(topic, cards) {
        cards.ifEmpty { englishCardsFor(topic.id) }.ifEmpty {
            listOf(
                EnglishWordCard(
                    id = "c_fb",
                    topicId = topic.id,
                    word = topic.title,
                    phonetic = "/wɜːd/",
                    meaningVi = topic.description,
                    exampleSentence = "This is ${topic.title}.",
                    emoji = topic.badgeEmoji
                )
            )
        }
    }

    val effectiveQuestions = remember(topic, questions) {
        questions.ifEmpty { englishQuestionsFor(topic.id) }.ifEmpty {
            listOf(
                EnglishQuizQuestion(
                    id = "q_fb",
                    topicId = topic.id,
                    prompt = "What represents ${topic.title}?",
                    clueEmoji = topic.badgeEmoji,
                    options = listOf("Option A", "Option B", "Option C", "Option D"),
                    correctAnswer = "Option A"
                )
            )
        }
    }

    // Navigation mode: false = Learn Cards, true = Quiz Game
    var inQuizMode by remember { mutableStateOf(false) }

    // Learn Cards state
    var cardIndex by remember(topic) { mutableIntStateOf(0) }
    val currentCard = effectiveCards.getOrNull(cardIndex) ?: effectiveCards.first()
    val cardPalette = remember(cardIndex, currentCard.word) {
        paletteForWordCard(cardIndex, currentCard.word)
    }

    // Quiz state
    var quizIndex by remember(topic) { mutableIntStateOf(0) }
    var selectedOption by remember(topic) { mutableStateOf<String?>(null) }
    var score by remember(topic) { mutableIntStateOf(0) }
    var isFinished by remember(topic) { mutableStateOf(false) }

    val currentQuestion = effectiveQuestions.getOrNull(quizIndex) ?: effectiveQuestions.first()
    val isChecked = selectedOption != null
    val isCorrect = selectedOption == currentQuestion.correctAnswer
    val progressFraction = ((quizIndex + 1).toFloat() / effectiveQuestions.size).coerceIn(0f, 1f)

    val optionLetters = remember { listOf("A", "B", "C", "D") }
    val optionPalette = remember {
        listOf(
            Triple(Color(0xFF2979FF), Color(0xFF1565C0), Color(0xFF00B0FF)),
            Triple(Color(0xFFFF4081), Color(0xFFC51162), Color(0xFFFF79B0)),
            Triple(Color(0xFFFF6D00), Color(0xFFBF360C), Color(0xFFFFAB00)),
            Triple(Color(0xFFAA00FF), Color(0xFF6A1B9A), Color(0xFFE040FB))
        )
    }

    val infiniteTransition = rememberInfiniteTransition(label = "candy_3d_motion")
    val emojiBob by infiniteTransition.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "candy_emoji_bob"
    )
    val badgeTilt by infiniteTransition.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "candy_badge_tilt"
    )

    Scaffold(
        containerColor = Candy3DPalette.PureWhite,
        topBar = {
            KidsTopAppBar(
                title = topic.title,
                onBackClick = {
                    if (inQuizMode) {
                        inQuizMode = false
                    } else {
                        onBackClick()
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Candy3DPalette.PureWhite)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (!inQuizMode) {
                // --- CHẾ ĐỘ HỌC THẺ 3D MÀU THEO TỪ ---
                Tactile3DColoredCard(
                    gradientBrush = Brush.verticalGradient(
                        colors = listOf(cardPalette.topColor, cardPalette.bottomColor)
                    ),
                    lipColor = cardPalette.lipColor,
                    cornerRadius = 32.dp,
                    lipHeight = 8.dp,
                    shadowColor = cardPalette.shadowColor,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(380.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = cardPalette.pillColor,
                                border = BorderStroke(2.dp, Candy3DPalette.PureWhite)
                            ) {
                                KidsText(
                                    text = "⭐ THẺ ${cardIndex + 1} / ${effectiveCards.size}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF0F172A),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }

                            // Speaker Button for TTS Pronunciation
                            Surface(
                                shape = CircleShape,
                                color = Candy3DPalette.PureWhite,
                                modifier = Modifier
                                    .size(44.dp)
                                    .clickable { speakEnglishWord(currentCard.word) },
                                shadowElevation = 4.dp,
                                border = BorderStroke(2.dp, cardPalette.lipColor)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(text = "🔊", fontSize = 20.sp)
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .size(74.dp)
                                    .offset(y = emojiBob.dp)
                                    .rotate(badgeTilt)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .offset(y = 4.dp)
                                        .clip(RoundedCornerShape(24.dp))
                                        .background(cardPalette.lipColor)
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(RoundedCornerShape(24.dp))
                                        .background(Candy3DPalette.PureWhite.copy(alpha = 0.25f))
                                        .border(2.5.dp, Candy3DPalette.PureWhite, RoundedCornerShape(24.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = currentCard.emoji, fontSize = 42.sp)
                                }
                            }
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            EmbossedWhiteText(
                                text = currentCard.word,
                                fontSize = 36.sp,
                                shadowColor = cardPalette.lipColor
                            )

                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(cardPalette.lipColor.copy(alpha = 0.55f))
                                    .border(1.5.dp, Candy3DPalette.PureWhite.copy(alpha = 0.8f), RoundedCornerShape(999.dp))
                                    .padding(horizontal = 16.dp, vertical = 6.dp)
                            ) {
                                EmbossedWhiteText(
                                    text = currentCard.phonetic,
                                    fontSize = 14.sp,
                                    shadowColor = cardPalette.lipColor
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(22.dp))
                                .background(cardPalette.lipColor.copy(alpha = 0.45f))
                                .border(2.dp, Candy3DPalette.PureWhite.copy(alpha = 0.75f), RoundedCornerShape(22.dp))
                                .padding(16.dp)
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                EmbossedWhiteText(
                                    text = "🇻🇳 ${currentCard.meaningVi}",
                                    fontSize = 16.sp,
                                    shadowColor = cardPalette.lipColor
                                )
                                EmbossedWhiteText(
                                    text = "💬 \"${currentCard.exampleSentence}\"",
                                    fontSize = 13.sp,
                                    shadowColor = cardPalette.lipColor
                                )
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Candy3DButton(
                            label = "⬅️ Trước",
                            faceColor = Candy3DPalette.YellowFace,
                            lipColor = Candy3DPalette.YellowLip,
                            textShadowColor = Candy3DPalette.YellowLip,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                if (cardIndex > 0) cardIndex--
                                else cardIndex = effectiveCards.size - 1
                                speakEnglishWord(effectiveCards[cardIndex].word)
                            }
                        )

                        Candy3DButton(
                            label = "Tiếp ➡️",
                            faceColor = Candy3DPalette.BlueFace,
                            lipColor = Candy3DPalette.BlueLip,
                            textShadowColor = Candy3DPalette.BlueLip,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                if (cardIndex < effectiveCards.size - 1) cardIndex++
                                else cardIndex = 0
                                speakEnglishWord(effectiveCards[cardIndex].word)
                            }
                        )
                    }

                    Candy3DButton(
                        label = "🎯 Làm Quiz Ngay!",
                        faceColor = Candy3DPalette.PinkFace,
                        lipColor = Candy3DPalette.PinkLip,
                        textShadowColor = Candy3DPalette.PinkLip,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            inQuizMode = true
                            quizIndex = 0
                            selectedOption = null
                            score = 0
                            isFinished = false
                        }
                    )
                }
            } else {
                // --- CHẾ ĐỘ QUIZ 3D ĐẦY ĐỦ ---
                if (isFinished) {
                    Tactile3DColoredCard(
                        gradientBrush = Brush.verticalGradient(
                            colors = listOf(Candy3DPalette.PinkFace, Candy3DPalette.OrangeFace)
                        ),
                        lipColor = Candy3DPalette.PinkLip,
                        cornerRadius = 32.dp,
                        lipHeight = 8.dp,
                        shadowColor = Candy3DPalette.PinkFace.copy(alpha = 0.45f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(340.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(86.dp)
                                    .offset(y = emojiBob.dp)
                                    .rotate(badgeTilt)
                                    .clip(CircleShape)
                                    .background(Candy3DPalette.YellowFace)
                                    .border(3.dp, Candy3DPalette.PureWhite, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "🏆", fontSize = 46.sp)
                            }

                            EmbossedWhiteText(
                                text = "Vô Địch Tiếng Anh!",
                                fontSize = 25.sp,
                                shadowColor = Candy3DPalette.PinkLip
                            )

                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = Candy3DPalette.YellowFace,
                                border = BorderStroke(2.dp, Candy3DPalette.PureWhite)
                            ) {
                                KidsText(
                                    text = "⭐ Điểm của bé: $score",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF0F172A),
                                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 6.dp)
                                )
                            }

                            EmbossedWhiteText(
                                text = "Chúc mừng bé hoàn thành ${topic.title}!",
                                fontSize = 14.sp,
                                shadowColor = Candy3DPalette.PinkLip
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Candy3DButton(
                            label = "📖 Học lại từ",
                            faceColor = Candy3DPalette.YellowFace,
                            lipColor = Candy3DPalette.YellowLip,
                            textShadowColor = Candy3DPalette.YellowLip,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                inQuizMode = false
                            }
                        )

                        Candy3DButton(
                            label = "🔄 Chơi Lại",
                            faceColor = Candy3DPalette.BlueFace,
                            lipColor = Candy3DPalette.BlueLip,
                            textShadowColor = Candy3DPalette.BlueLip,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                quizIndex = 0
                                selectedOption = null
                                score = 0
                                isFinished = false
                            }
                        )
                    }
                } else {
                    // Header progress & score card
                    Tactile3DColoredCard(
                        gradientBrush = Brush.horizontalGradient(
                            colors = listOf(Candy3DPalette.BlueFace, Candy3DPalette.PinkFace)
                        ),
                        lipColor = Candy3DPalette.BlueLip,
                        cornerRadius = 24.dp,
                        lipHeight = 6.dp,
                        shadowColor = Candy3DPalette.BlueFace.copy(alpha = 0.35f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                EmbossedWhiteText(
                                    text = "Câu ${quizIndex + 1} / ${effectiveQuestions.size}",
                                    fontSize = 13.sp,
                                    shadowColor = Candy3DPalette.BlueLip
                                )

                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = Candy3DPalette.YellowFace,
                                    border = BorderStroke(1.5.dp, Candy3DPalette.PureWhite)
                                ) {
                                    KidsText(
                                        text = "⭐ $score điểm",
                                        color = Color(0xFF0F172A),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(12.dp)
                                    .clip(CircleShape)
                                    .background(Candy3DPalette.PureWhite.copy(alpha = 0.35f))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(progressFraction)
                                        .fillMaxHeight()
                                        .clip(CircleShape)
                                        .background(Candy3DPalette.YellowFace)
                                )
                            }
                        }
                    }

                    // Question Card
                    Tactile3DColoredCard(
                        gradientBrush = Brush.verticalGradient(
                            colors = listOf(Candy3DPalette.PinkFace, Candy3DPalette.OrangeFace)
                        ),
                        lipColor = Candy3DPalette.PinkLip,
                        cornerRadius = 28.dp,
                        lipHeight = 7.dp,
                        shadowColor = Candy3DPalette.PinkFace.copy(alpha = 0.35f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp, vertical = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = Candy3DPalette.YellowFace,
                                border = BorderStroke(1.5.dp, Candy3DPalette.PureWhite)
                            ) {
                                KidsText(
                                    text = "🌈 ${topic.title.uppercase()}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF0F172A),
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 4.dp)
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .size(68.dp)
                                    .offset(y = emojiBob.dp)
                                    .rotate(badgeTilt)
                                    .clip(CircleShape)
                                    .background(Candy3DPalette.PureWhite.copy(alpha = 0.25f))
                                    .border(2.dp, Candy3DPalette.PureWhite, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = currentQuestion.clueEmoji, fontSize = 38.sp)
                            }

                            EmbossedWhiteText(
                                text = currentQuestion.prompt,
                                fontSize = 19.sp,
                                shadowColor = Candy3DPalette.PinkLip
                            )
                        }
                    }

                    // 4 Options Grid (2x2)
                    val options = currentQuestion.options
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        for (i in options.indices step 2) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                val opt1 = options[i]
                                val letter1 = optionLetters.getOrElse(i) { "A" }
                                val (main1, lip1, grad1) = optionPalette.getOrElse(i) {
                                    Triple(Candy3DPalette.BlueFace, Candy3DPalette.BlueLip, Color(0xFF00E5FF))
                                }

                                EnglishQuizOptionCard(
                                    letter = letter1,
                                    faceColor = main1,
                                    gradientEndColor = grad1,
                                    lipColor = lip1,
                                    optionText = opt1,
                                    enabled = !isChecked,
                                    isSelected = selectedOption == opt1,
                                    isCorrectAnswer = isChecked && opt1 == currentQuestion.correctAnswer,
                                    isWrongSelection = isChecked && selectedOption == opt1 && opt1 != currentQuestion.correctAnswer,
                                    modifier = Modifier.weight(1f),
                                    onClick = {
                                        selectedOption = opt1
                                        if (opt1 == currentQuestion.correctAnswer) {
                                            score += 10
                                        }
                                    }
                                )

                                if (i + 1 < options.size) {
                                    val opt2 = options[i + 1]
                                    val letter2 = optionLetters.getOrElse(i + 1) { "B" }
                                    val (main2, lip2, grad2) = optionPalette.getOrElse(i + 1) {
                                        Triple(Candy3DPalette.PinkFace, Candy3DPalette.PinkLip, Color(0xFFFF80AB))
                                    }

                                    EnglishQuizOptionCard(
                                        letter = letter2,
                                        faceColor = main2,
                                        gradientEndColor = grad2,
                                        lipColor = lip2,
                                        optionText = opt2,
                                        enabled = !isChecked,
                                        isSelected = selectedOption == opt2,
                                        isCorrectAnswer = isChecked && opt2 == currentQuestion.correctAnswer,
                                        isWrongSelection = isChecked && selectedOption == opt2 && opt2 != currentQuestion.correctAnswer,
                                        modifier = Modifier.weight(1f),
                                        onClick = {
                                            selectedOption = opt2
                                            if (opt2 == currentQuestion.correctAnswer) {
                                                score += 10
                                            }
                                        }
                                    )
                                } else {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }

                    AnimatedVisibility(
                        visible = isChecked,
                        enter = expandVertically() + fadeIn(),
                        exit = shrinkVertically() + fadeOut()
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Tactile3DColoredCard(
                                gradientBrush = Brush.horizontalGradient(
                                    colors = if (isCorrect) {
                                        listOf(Candy3DPalette.GreenFace, Color(0xFF00BFA5))
                                    } else {
                                        listOf(Candy3DPalette.RedFace, Candy3DPalette.OrangeFace)
                                    }
                                ),
                                lipColor = if (isCorrect) Candy3DPalette.GreenLip else Candy3DPalette.RedLip,
                                cornerRadius = 22.dp,
                                lipHeight = 5.dp,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Text(
                                        text = if (isCorrect) "🥳" else "😜",
                                        fontSize = 28.sp
                                    )
                                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        EmbossedWhiteText(
                                            text = if (isCorrect) "Đỉnh chóp! +10 điểm" else "Sai mất tiêu rồi!",
                                            fontSize = 15.sp,
                                            shadowColor = if (isCorrect) Candy3DPalette.GreenLip else Candy3DPalette.RedLip,
                                            textAlign = TextAlign.Start
                                        )
                                        EmbossedWhiteText(
                                            text = if (isCorrect) "Bé siêu quá!" else "Đáp án đúng: ${currentQuestion.correctAnswer}",
                                            fontSize = 12.sp,
                                            shadowColor = if (isCorrect) Candy3DPalette.GreenLip else Candy3DPalette.RedLip,
                                            textAlign = TextAlign.Start
                                        )
                                    }
                                }
                            }

                            Candy3DButton(
                                label = if (quizIndex < effectiveQuestions.size - 1) "Câu tiếp theo 🚀" else "Nhận Cúp 🏆",
                                faceColor = Candy3DPalette.OrangeFace,
                                lipColor = Candy3DPalette.OrangeLip,
                                textShadowColor = Candy3DPalette.OrangeLip,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = {
                                    selectedOption = null
                                    if (quizIndex < effectiveQuestions.size - 1) {
                                        quizIndex++
                                    } else {
                                        isFinished = true
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmbossedWhiteText(
    text: String,
    fontSize: TextUnit,
    shadowColor: Color,
    textColor: Color = Candy3DPalette.PureWhite,
    textAlign: TextAlign = TextAlign.Center
) {
    Box(contentAlignment = Alignment.Center) {
        if (shadowColor != Color.Transparent) {
            KidsText(
                text = text,
                fontSize = fontSize,
                fontWeight = FontWeight.ExtraBold,
                color = shadowColor,
                textAlign = textAlign,
                maxLines = 2,
                modifier = Modifier.offset(y = 2.5.dp)
            )
        }
        KidsText(
            text = text,
            fontSize = fontSize,
            fontWeight = FontWeight.ExtraBold,
            color = textColor,
            textAlign = textAlign,
            maxLines = 2
        )
    }
}

@Composable
private fun Tactile3DColoredCard(
    gradientBrush: Brush,
    lipColor: Color,
    cornerRadius: Dp,
    lipHeight: Dp,
    modifier: Modifier = Modifier,
    shadowColor: Color = Color.Black.copy(alpha = 0.25f),
    content: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    Box(
        modifier = modifier
            .shadow(
                elevation = 10.dp,
                shape = shape,
                spotColor = shadowColor
            )
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(y = lipHeight)
                .clip(shape)
                .background(lipColor)
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(shape)
                .background(gradientBrush)
                .border(2.5.dp, Candy3DPalette.PureWhite, shape)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(20.dp)
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Candy3DPalette.PureWhite.copy(alpha = 0.35f),
                                Color.Transparent
                            )
                        )
                    )
            )
            content()
        }
    }
}

@Composable
private fun Candy3DButton(
    label: String,
    faceColor: Color,
    lipColor: Color,
    textShadowColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.94f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "candy_btn_scale"
    )
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed) 5.dp else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "candy_btn_offset"
    )
    val shape = RoundedCornerShape(20.dp)

    Box(
        modifier = modifier
            .height(56.dp)
            .scale(scale),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = 5.dp)
                .clip(shape)
                .background(lipColor)
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = pressOffset)
                .clip(shape)
                .background(faceColor)
                .border(2.dp, Candy3DPalette.PureWhite, shape)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick
                )
                .padding(horizontal = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            EmbossedWhiteText(
                text = label,
                fontSize = 14.sp,
                shadowColor = textShadowColor
            )
        }
    }
}

@Composable
fun EnglishQuizOptionCard(
    letter: String,
    faceColor: Color,
    gradientEndColor: Color,
    lipColor: Color,
    optionText: String,
    enabled: Boolean,
    isSelected: Boolean,
    isCorrectAnswer: Boolean,
    isWrongSelection: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.93f else if (isSelected) 1.03f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "quiz_opt_scale"
    )
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && enabled) 5.dp else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "quiz_opt_offset"
    )

    val activeStart = when {
        isCorrectAnswer -> Candy3DPalette.GreenFace
        isWrongSelection -> Candy3DPalette.RedFace
        else -> faceColor
    }
    val activeEnd = when {
        isCorrectAnswer -> Color(0xFF00BFA5)
        isWrongSelection -> Candy3DPalette.OrangeFace
        else -> gradientEndColor
    }
    val activeLip = when {
        isCorrectAnswer -> Candy3DPalette.GreenLip
        isWrongSelection -> Candy3DPalette.RedLip
        else -> lipColor
    }

    val shape = RoundedCornerShape(24.dp)

    Box(
        modifier = modifier
            .height(94.dp)
            .scale(scale)
            .shadow(
                elevation = 8.dp,
                shape = shape,
                spotColor = activeStart.copy(alpha = 0.45f)
            )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = 5.5.dp)
                .clip(shape)
                .background(activeLip)
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = pressOffset)
                .clip(shape)
                .background(
                    Brush.linearGradient(
                        colors = listOf(activeStart, activeEnd)
                    )
                )
                .border(2.dp, Candy3DPalette.PureWhite, shape)
                .clickable(
                    enabled = enabled,
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick
                )
                .padding(12.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(Candy3DPalette.PureWhite)
                            .border(1.5.dp, activeLip, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        KidsText(
                            text = letter,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = activeLip
                        )
                    }

                    if (isCorrectAnswer) {
                        Text(text = "✅", fontSize = 17.sp)
                    } else if (isWrongSelection) {
                        Text(text = "❌", fontSize = 17.sp)
                    }
                }

                EmbossedWhiteText(
                    text = optionText,
                    fontSize = 16.sp,
                    shadowColor = activeLip,
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}

@Preview(name = "Candy 3D English Lesson", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun EnglishLessonDetailScreenPreview() {
    LittleSparkTheme {
        EnglishLessonDetailScreen(
            topic = defaultEnglishTopics().first(),
            onBackClick = {}
        )
    }
}
