package com.example.littlespark.ui.screens

import android.speech.tts.TextToSpeech
import java.util.Locale
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlespark.model.EnglishTopic
import com.example.littlespark.model.EnglishWordCard
import com.example.littlespark.model.EnglishQuizQuestion
import com.example.littlespark.model.EnglishMatchPair
import com.example.littlespark.model.defaultEnglishTopics
import com.example.littlespark.model.englishCardsFor
import com.example.littlespark.model.englishQuestionsFor
import com.example.littlespark.model.englishMatchingPairs
import com.example.littlespark.ui.components.KiddoBottomNavBar
import com.example.littlespark.ui.components.KidsText
import com.example.littlespark.ui.components.KidsTopAppBar
import com.example.littlespark.ui.components.SoundFeedbackController
import com.example.littlespark.ui.theme.AppColors
import com.example.littlespark.ui.theme.LittleSparkTheme

// Standalone navigation state for English tab modes
sealed class EnglishSubScreen {
    object Hub : EnglishSubScreen()
    object TopicsList : EnglishSubScreen()
    data class TopicDetail(val topic: EnglishTopic) : EnglishSubScreen()
    object Flashcards : EnglishSubScreen()
    object PictureQuiz : EnglishSubScreen()
    object WordMatch : EnglishSubScreen()
}

@Composable
fun EnglishTabContent(
    selectedIndex: Int = 2,
    onTabSelected: (Int) -> Unit = {},
    onRewardEarned: (Int, Int) -> Unit = { _, _ -> }
) {
    var currentSubScreen by remember { mutableStateOf<EnglishSubScreen>(EnglishSubScreen.Hub) }
    val context = LocalContext.current
    val soundController = remember(context) {
        SoundFeedbackController(
            context = context,
            soundEnabled = { true }
        )
    }

    DisposableEffect(soundController) {
        onDispose {
            soundController.release()
        }
    }

    // Completely independent flows for each mode
    when (val screen = currentSubScreen) {
        is EnglishSubScreen.Hub -> {
            EnglishMainHubScreen(
                selectedIndex = selectedIndex,
                onTabSelected = onTabSelected,
                onNavigate = { sub -> currentSubScreen = sub }
            )
        }
        is EnglishSubScreen.TopicsList -> {
            EnglishTopicsHubScreen(
                onBack = { currentSubScreen = EnglishSubScreen.Hub },
                onSelectTopic = { topic -> currentSubScreen = EnglishSubScreen.TopicDetail(topic) }
            )
        }
        is EnglishSubScreen.TopicDetail -> {
            EnglishLessonDetailScreen(
                topic = screen.topic,
                onBackClick = { currentSubScreen = EnglishSubScreen.TopicsList },
                soundEnabled = true
            )
        }
        is EnglishSubScreen.Flashcards -> {
            EnglishFlashcardsPracticeScreen(
                onBack = { currentSubScreen = EnglishSubScreen.Hub },
                soundController = soundController
            )
        }
        is EnglishSubScreen.PictureQuiz -> {
            EnglishPictureQuizPracticeScreen(
                onBack = { currentSubScreen = EnglishSubScreen.Hub },
                soundController = soundController,
                onRewardEarned = onRewardEarned
            )
        }
        is EnglishSubScreen.WordMatch -> {
            EnglishWordMatchPracticeScreen(
                onBack = { currentSubScreen = EnglishSubScreen.Hub },
                soundController = soundController,
                onRewardEarned = onRewardEarned
            )
        }
    }
}

@Composable
fun EnglishMainHubScreen(
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    onNavigate: (EnglishSubScreen) -> Unit
) {
    val bannerBrush = Brush.linearGradient(
        colors = listOf(
            Color(0xFFFF3D57),
            Color(0xFFFF8A65),
            Color(0xFFFFD54F)
        )
    )

    val infiniteTransition = rememberInfiniteTransition(label = "english_hub_anim")
    val badgeTilt by infiniteTransition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1350, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "english_badge_tilt"
    )

    Scaffold(
        containerColor = AppColors.ScreenGrayBg,
        topBar = { KidsTopAppBar(title = "English") },
        bottomBar = { KiddoBottomNavBar(selectedIndex = selectedIndex, onSelect = onTabSelected) }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Banner: FUN ENGLISH WORLD with Color Palette Icon (🎨)
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 10.dp,
                            shape = RoundedCornerShape(28.dp),
                            spotColor = Color(0xFFFF3D57).copy(alpha = 0.35f)
                        )
                        .clip(RoundedCornerShape(28.dp))
                        .background(bannerBrush)
                        .border(2.dp, Color.White.copy(alpha = 0.85f), RoundedCornerShape(28.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(24.dp)
                            .align(Alignment.TopCenter)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.White.copy(alpha = 0.45f),
                                        Color.Transparent
                                    )
                                )
                            )
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = Color.White
                            ) {
                                KidsText(
                                    text = "🎨 FUN ENGLISH WORLD",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFFD32F2F),
                                    letterSpacing = 0.5.sp,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                )
                            }
                            KidsText(
                                text = "Học Tiếng Anh Vui Nhộn",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )
                            KidsText(
                                text = "Hơn 50 từ vựng, chủ đề tương tác, lật thẻ & trò chơi ghép chữ!",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.White.copy(alpha = 0.92f),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.25f),
                            modifier = Modifier
                                .size(68.dp)
                                .rotate(badgeTilt)
                                .border(2.dp, Color.White, CircleShape),
                            shadowElevation = 4.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                KidsText(text = "🇬🇧", fontSize = 34.sp)
                            }
                        }
                    }
                }
            }

            // Mode 1: Khám phá Chủ đề (Topics) - Interactive Lessons & Subject Boards
            item {
                English3DTactileCard(
                    title = "Khám phá Chủ đề (Topics)",
                    subtitle = "Bài học chủ đề tương tác, âm đầu, nhóm từ & mini-quiz",
                    emoji = "📚",
                    gradientColors = listOf(Color(0xFF5C6BC0), Color(0xFF3F51B5)),
                    lipColor = Color(0xFF283593),
                    onClick = { onNavigate(EnglishSubScreen.TopicsList) }
                )
            }

            // Mode 2: Lật thẻ từ vựng (Flashcards) - 50 Vocabulary Flashcards
            item {
                English3DTactileCard(
                    title = "Lật thẻ từ vựng (Flashcards)",
                    subtitle = "Kho 50 thẻ từ vựng 3D, phiên âm & câu ví dụ",
                    emoji = "🃏",
                    gradientColors = listOf(Color(0xFF26A69A), Color(0xFF00897B)),
                    lipColor = Color(0xFF004D40),
                    onClick = { onNavigate(EnglishSubScreen.Flashcards) }
                )
            }

            // Mode 3: Đoán hình vui nhộn (Picture Quiz) - 50 Questions Bank
            item {
                English3DTactileCard(
                    title = "Đoán hình vui nhộn (Picture Quiz)",
                    subtitle = "Thử tài 50 câu hỏi đoán hình tích lũy sao thưởng",
                    emoji = "🎯",
                    gradientColors = listOf(Color(0xFFFF7043), Color(0xFFF4511E)),
                    lipColor = Color(0xFFBF360C),
                    onClick = { onNavigate(EnglishSubScreen.PictureQuiz) }
                )
            }

            // Mode 4: Ghép chữ / Matching - 50 English-Vietnamese Pairs
            item {
                English3DTactileCard(
                    title = "Ghép chữ & Tìm từ (Word Match)",
                    subtitle = "Trò chơi Matching nối từ tiếng Anh với nghĩa tiếng Việt",
                    emoji = "🔠",
                    gradientColors = listOf(Color(0xFFAB47BC), Color(0xFF8E24AA)),
                    lipColor = Color(0xFF4A148C),
                    onClick = { onNavigate(EnglishSubScreen.WordMatch) }
                )
            }
        }
    }
}

@Composable
fun English3DTactileCard(
    title: String,
    subtitle: String,
    emoji: String,
    gradientColors: List<Color>,
    lipColor: Color,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val topOffset by animateDpAsState(
        targetValue = if (isPressed) 6.dp else 0.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "card_press_offset"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(115.dp)
            .padding(bottom = 6.dp)
    ) {
        // Bottom lip / 3D shadow layer
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 6.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(lipColor)
        )

        // Top interactive surface layer
        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = topOffset)
                .shadow(
                    elevation = if (isPressed) 2.dp else 6.dp,
                    shape = RoundedCornerShape(22.dp),
                    spotColor = gradientColors.first().copy(alpha = 0.4f)
                )
                .clip(RoundedCornerShape(22.dp))
                .background(Brush.linearGradient(gradientColors))
                .border(BorderStroke(2.dp, Color.White.copy(alpha = 0.8f)), RoundedCornerShape(22.dp))
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick
                )
                .padding(horizontal = 20.dp, vertical = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.25f),
                        modifier = Modifier
                            .size(58.dp)
                            .border(2.dp, Color.White, CircleShape),
                        shadowElevation = 2.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            KidsText(text = emoji, fontSize = 28.sp)
                        }
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        KidsText(
                            text = title,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        KidsText(
                            text = subtitle,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White.copy(alpha = 0.9f),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = Color.White,
                    modifier = Modifier.size(36.dp),
                    shadowElevation = 2.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        KidsText(text = "▶", fontSize = 14.sp, color = gradientColors.first())
                    }
                }
            }
        }
    }
}

// ==========================================
// MODE 1: TOPICS HUB & INTERACTIVE LESSONS
// ==========================================

@Composable
fun EnglishTopicsHubScreen(
    onBack: () -> Unit,
    onSelectTopic: (EnglishTopic) -> Unit
) {
    val topics = remember { defaultEnglishTopics() }

    Scaffold(
        containerColor = AppColors.ScreenGrayBg,
        topBar = {
            KidsTopAppBar(
                title = "English Topics",
                onBackClick = onBack
            )
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(topics) { topic ->
                EnglishTopicGridCard(topic = topic, onClick = { onSelectTopic(topic) })
            }
        }
    }
}

@Composable
fun EnglishTopicGridCard(
    topic: EnglishTopic,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val topOffset by animateDpAsState(
        targetValue = if (isPressed) 4.dp else 0.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "topic_card_offset"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(175.dp)
            .padding(bottom = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 4.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(topic.cardColor.copy(alpha = 0.6f))
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = topOffset)
                .shadow(elevation = if (isPressed) 1.dp else 4.dp, shape = RoundedCornerShape(22.dp))
                .clip(RoundedCornerShape(22.dp))
                .background(topic.cardColor)
                .border(BorderStroke(2.dp, Color.White.copy(alpha = 0.8f)), RoundedCornerShape(22.dp))
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick
                )
                .padding(16.dp),
            contentAlignment = Alignment.TopStart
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
                    Surface(
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.25f),
                        modifier = Modifier.size(46.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            KidsText(text = topic.badgeEmoji, fontSize = 24.sp)
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = Color.White.copy(alpha = 0.3f)
                    ) {
                        KidsText(
                            text = topic.hintText,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    KidsText(
                        text = topic.title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    KidsText(
                        text = topic.description,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.9f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

// Interactive Topic Lesson View with TextToSpeech Pronunciation (No success/fail sound effects)
@Composable
fun EnglishTopicDetailScreen(
    topic: EnglishTopic,
    onBack: () -> Unit,
    soundController: SoundFeedbackController
) {
    val topicCards = remember(topic.id) { englishCardsFor(topic.id) }
    val context = LocalContext.current
    var isTtsReady by remember { mutableStateOf(false) }
    val tts = remember(context) {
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

    DisposableEffect(tts) {
        onDispose {
            try {
                tts.stop()
                tts.shutdown()
            } catch (_: Exception) {}
        }
    }

    val speakEnglishWord: (String) -> Unit = { word ->
        if (isTtsReady) {
            try {
                tts.stop()
                tts.speak(word, TextToSpeech.QUEUE_FLUSH, null, null)
            } catch (_: Exception) {}
        }
    }

    Scaffold(
        containerColor = AppColors.ScreenGrayBg,
        topBar = {
            KidsTopAppBar(
                title = "Bài học: ${topic.title}",
                onBackClick = onBack
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 40.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Topic Header Card
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = topic.cardColor,
                    shadowElevation = 6.dp,
                    border = BorderStroke(2.dp, Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = Color.White.copy(alpha = 0.3f),
                                modifier = Modifier.size(50.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    KidsText(text = topic.badgeEmoji, fontSize = 28.sp)
                                }
                            }
                            Column {
                                KidsText(text = topic.title, fontSize = 20.sp, fontWeight = FontWeight.Black, color = Color.White)
                                KidsText(text = "Chủ đề tương tác • ${topicCards.size} từ vựng", fontSize = 12.sp, color = Color.White.copy(alpha = 0.9f))
                            }
                        }
                        KidsText(
                            text = topic.description,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White
                        )
                    }
                }
            }

            // Section Title for Subject Board items
            item {
                KidsText(
                    text = "📋 Danh sách từ vựng trong chủ đề (Bấm để nghe phát âm):",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.TextDark
                )
            }

            // Interactive list of topic vocabulary items with TextToSpeech pronunciation (No success/fail sound effects)
            items(topicCards) { card ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                    border = BorderStroke(2.dp, topic.cardColor.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                speakEnglishWord(card.word)
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = topic.cardColor.copy(alpha = 0.15f),
                                modifier = Modifier.size(50.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    KidsText(text = card.emoji, fontSize = 26.sp)
                                }
                            }
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                KidsText(text = card.word, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = topic.cardColor)
                                KidsText(text = "${card.phonetic} • ${card.meaningVi}", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = Color.Gray)
                                KidsText(text = card.exampleSentence, fontSize = 12.sp, fontWeight = FontWeight.Normal, color = AppColors.TextDark, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }

                        Surface(
                            shape = CircleShape,
                            color = topic.cardColor,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                KidsText(text = "🔊", fontSize = 14.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// MODE 2: FLASHCARDS PRACTICE SCREEN (50 Cards - No success/fail sound effects)
// ==========================================

@Composable
fun EnglishFlashcardsPracticeScreen(
    onBack: () -> Unit,
    soundController: SoundFeedbackController
) {
    val allCards = remember { englishCardsFor("alphabet") + englishCardsFor("phonics") + englishCardsFor("animals") + englishCardsFor("colors") + englishCardsFor("fruits") + englishCardsFor("greetings") }
    var currentIndex by remember { mutableStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }
    val card = allCards[currentIndex]

    val context = LocalContext.current
    var isTtsReady by remember { mutableStateOf(false) }
    val tts = remember(context) {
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

    DisposableEffect(tts) {
        onDispose {
            try {
                tts.stop()
                tts.shutdown()
            } catch (_: Exception) {}
        }
    }

    val speakEnglishWord: (String) -> Unit = { word ->
        if (isTtsReady) {
            try {
                tts.stop()
                tts.speak(word, TextToSpeech.QUEUE_FLUSH, null, null)
            } catch (_: Exception) {}
        }
    }

    Scaffold(
        containerColor = AppColors.ScreenGrayBg,
        topBar = {
            KidsTopAppBar(
                title = "Flashcards 3D (50 Từ)",
                onBackClick = onBack
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                KidsText(
                    text = "Thẻ từ vựng ${currentIndex + 1} / ${allCards.size}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF00897B)
                )

                Surface(
                    shape = CircleShape,
                    color = Color(0xFF26A69A),
                    modifier = Modifier
                        .size(44.dp)
                        .clickable { speakEnglishWord(card.word) },
                    shadowElevation = 4.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = "🔊", fontSize = 20.sp)
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))

            // Interactive Flashcard 3D (No success/fail sound effects)
            Card(
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = if (isFlipped) Color(0xFFE0F2F1) else Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                border = BorderStroke(4.dp, Color(0xFF26A69A)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
                    .clickable {
                        speakEnglishWord(card.word)
                        isFlipped = !isFlipped
                    }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (!isFlipped) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            KidsText(text = card.emoji, fontSize = 80.sp)
                            Spacer(modifier = Modifier.height(16.dp))
                            KidsText(text = card.word, fontSize = 36.sp, fontWeight = FontWeight.Black, color = Color(0xFF00695C))
                            KidsText(text = card.phonetic, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.Gray)
                            Spacer(modifier = Modifier.height(12.dp))
                            KidsText(text = "(Chạm để lật xem nghĩa & nghe đọc)", fontSize = 12.sp, color = Color(0xFF00897B))
                        }
                    } else {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            KidsText(text = "🇻🇳 Nghĩa tiếng Việt", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF00796B))
                            Spacer(modifier = Modifier.height(8.dp))
                            KidsText(text = card.meaningVi, fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color(0xFF004D40))
                            Spacer(modifier = Modifier.height(16.dp))
                            KidsText(text = card.exampleSentence, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = AppColors.TextDark, textAlign = TextAlign.Center)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {
                        isFlipped = false
                        if (currentIndex > 0) currentIndex-- else currentIndex = allCards.size - 1
                        speakEnglishWord(allCards[currentIndex].word)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF26A69A)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    KidsText(text = "⬅ Thẻ trước", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }

                Button(
                    onClick = {
                        isFlipped = false
                        if (currentIndex < allCards.size - 1) currentIndex++ else currentIndex = 0
                        speakEnglishWord(allCards[currentIndex].word)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF26A69A)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    KidsText(text = "Thẻ tiếp ➡", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

// ==========================================
// MODE 3: PICTURE QUIZ PRACTICE SCREEN (50 Questions - Keeps success/fail sound effects & updates rewards)
// ==========================================

@Composable
fun EnglishPictureQuizPracticeScreen(
    onBack: () -> Unit,
    soundController: SoundFeedbackController,
    onRewardEarned: (Int, Int) -> Unit
) {
    val questions = remember { englishQuestionsFor("general") }
    var qIndex by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var score by remember { mutableStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }

    val currentQ = questions.getOrNull(qIndex)

    LaunchedEffect(isFinished) {
        if (isFinished) {
            onRewardEarned(15, 30)
        }
    }

    val context = LocalContext.current
    var isTtsReady by remember { mutableStateOf(false) }
    val tts = remember(context) {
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

    DisposableEffect(tts) {
        onDispose {
            try {
                tts.stop()
                tts.shutdown()
            } catch (_: Exception) {}
        }
    }

    val speakEnglishWord: (String) -> Unit = { word ->
        if (isTtsReady) {
            try {
                tts.stop()
                tts.speak(word, TextToSpeech.QUEUE_FLUSH, null, null)
            } catch (_: Exception) {}
        }
    }

    Scaffold(
        containerColor = AppColors.ScreenGrayBg,
        topBar = {
            KidsTopAppBar(
                title = "Picture Quiz (50 Câu)",
                onBackClick = onBack
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (isFinished) {
                Card(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        KidsText(text = "🏆", fontSize = 64.sp)
                        KidsText(text = "Xuất sắc tuyệt vời!", fontSize = 24.sp, fontWeight = FontWeight.Black, color = Color(0xFFEF6C00))
                        KidsText(text = "Điểm số của bạn: $score / ${questions.size}", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Button(
                            onClick = {
                                qIndex = 0
                                score = 0
                                selectedOption = null
                                isFinished = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF7043)),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            KidsText(text = "Chơi lại", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            } else if (currentQ != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    KidsText(
                        text = "Câu hỏi ${qIndex + 1} / ${questions.size}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFEF6C00)
                    )

                    Surface(
                        shape = CircleShape,
                        color = Color(0xFFFF7043),
                        modifier = Modifier
                            .size(40.dp)
                            .clickable { speakEnglishWord(currentQ.correctAnswer) },
                        shadowElevation = 3.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(text = "🔊", fontSize = 18.sp)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    border = BorderStroke(3.dp, Color(0xFFFF7043)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        KidsText(text = currentQ.clueEmoji, fontSize = 68.sp)
                        KidsText(
                            text = currentQ.prompt,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = AppColors.TextDark,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                currentQ.options.forEach { option ->
                    val isSelected = selectedOption == option
                    val buttonColor = if (isSelected) {
                        if (option == currentQ.correctAnswer) Color(0xFF4CAF50) else Color(0xFFE53935)
                    } else {
                        Color(0xFFFF7043)
                    }

                    Button(
                        onClick = {
                            if (selectedOption == null) {
                                selectedOption = option
                                if (option == currentQ.correctAnswer) {
                                    soundController.playCorrectSound()
                                    speakEnglishWord(option)
                                    score++
                                } else {
                                    soundController.playIncorrectSound()
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        KidsText(text = option, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (selectedOption != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = {
                            selectedOption = null
                            if (qIndex < questions.size - 1) {
                                qIndex++
                            } else {
                                isFinished = true
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        KidsText(text = "Câu tiếp theo ➡", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }
    }
}

// ==========================================
// MODE 4: WORD MATCH / MATCHING GAME (50 Pairs Bank - Keeps success/fail sound effects & updates rewards)
// ==========================================

@Composable
fun EnglishWordMatchPracticeScreen(
    onBack: () -> Unit,
    soundController: SoundFeedbackController,
    onRewardEarned: (Int, Int) -> Unit
) {
    val allPairs = remember { englishMatchingPairs() }
    var currentRoundIndex by remember { mutableStateOf(0) }
    val pageSize = 5
    val totalRounds = (allPairs.size + pageSize - 1) / pageSize

    var score by remember { mutableStateOf(0) }
    var isRoundFinished by remember { mutableStateOf(false) }
    var isOverallFinished by remember { mutableStateOf(false) }

    LaunchedEffect(isOverallFinished) {
        if (isOverallFinished) {
            onRewardEarned(25, 50)
        }
    }

    val context = LocalContext.current
    var isTtsReady by remember { mutableStateOf(false) }
    val tts = remember(context) {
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

    DisposableEffect(tts) {
        onDispose {
            try {
                tts.stop()
                tts.shutdown()
            } catch (_: Exception) {}
        }
    }

    val speakEnglishWord: (String) -> Unit = { word ->
        if (isTtsReady) {
            try {
                tts.stop()
                tts.speak(word, TextToSpeech.QUEUE_FLUSH, null, null)
            } catch (_: Exception) {}
        }
    }

    // Current round pairs (e.g. 5 pairs)
    val roundPairs = remember(currentRoundIndex) {
        val start = currentRoundIndex * pageSize
        val end = minOf(start + pageSize, allPairs.size)
        allPairs.subList(start, end)
    }

    var leftOptions = remember(currentRoundIndex) { roundPairs.map { it.englishWord }.shuffled() }
    var rightOptions = remember(currentRoundIndex) { roundPairs.map { it.vietnameseMeaning }.shuffled() }

    var selectedEnglish by remember { mutableStateOf<String?>(null) }
    var selectedVietnamese by remember { mutableStateOf<String?>(null) }
    var matchedPairs = remember(currentRoundIndex) { mutableStateOf(setOf<String>()) }

    Scaffold(
        containerColor = AppColors.ScreenGrayBg,
        topBar = {
            KidsTopAppBar(
                title = "Word Match (50 Cặp)",
                onBackClick = onBack
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (isOverallFinished) {
                Card(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        KidsText(text = "🌟", fontSize = 64.sp)
                        KidsText(text = "Hoàn thành xuất sắc 50 cặp từ!", fontSize = 20.sp, fontWeight = FontWeight.Black, color = Color(0xFF8E24AA))
                        KidsText(text = "Tổng số cặp ghép đúng: $score / ${allPairs.size}", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Button(
                            onClick = {
                                currentRoundIndex = 0
                                score = 0
                                isOverallFinished = false
                                isRoundFinished = false
                                selectedEnglish = null
                                selectedVietnamese = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFAB47BC)),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            KidsText(text = "Chơi lại từ đầu", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            } else {
                KidsText(
                    text = "Vòng ${currentRoundIndex + 1} / $totalRounds (Ghép nối Tiếng Anh & Tiếng Việt)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF8E24AA)
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Matching Columns: Left = English, Right = Vietnamese
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left Column: English Words with TTS Pronunciation
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        verticalArrangement = Arrangement.SpaceEvenly
                    ) {
                        KidsText(
                            text = "🇬🇧 Tiếng Anh",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF6A1B9A),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                        leftOptions.forEach { engWord ->
                            val isMatched = matchedPairs.value.contains(engWord)
                            val isSelected = selectedEnglish == engWord
                            val bgCol = when {
                                isMatched -> Color(0xFF4CAF50)
                                isSelected -> Color(0xFFFF9800)
                                else -> Color(0xFFAB47BC)
                            }

                            Button(
                                onClick = {
                                    if (!isMatched) {
                                        speakEnglishWord(engWord)
                                        selectedEnglish = engWord
                                        // Check if Vietnamese is also selected
                                        if (selectedVietnamese != null) {
                                            val correctVi = roundPairs.find { it.englishWord == engWord }?.vietnameseMeaning
                                            if (correctVi == selectedVietnamese) {
                                                soundController.playCorrectSound()
                                                matchedPairs.value = matchedPairs.value + engWord
                                                score++
                                                selectedEnglish = null
                                                selectedVietnamese = null
                                                if (matchedPairs.value.size == roundPairs.size) {
                                                    isRoundFinished = true
                                                }
                                            } else {
                                                soundController.playIncorrectSound()
                                                selectedEnglish = null
                                                selectedVietnamese = null
                                            }
                                        }
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = bgCol),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                            ) {
                                KidsText(
                                    text = if (isMatched) "✔ $engWord" else engWord,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }

                    // Right Column: Vietnamese Meanings
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        verticalArrangement = Arrangement.SpaceEvenly
                    ) {
                        KidsText(
                            text = "🇻🇳 Nghĩa Tiếng Việt",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF6A1B9A),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                        rightOptions.forEach { viMeaning ->
                            val matchingPair = roundPairs.find { it.vietnameseMeaning == viMeaning }
                            val isMatched = matchingPair != null && matchedPairs.value.contains(matchingPair.englishWord)
                            val isSelected = selectedVietnamese == viMeaning
                            val bgCol = when {
                                isMatched -> Color(0xFF4CAF50)
                                isSelected -> Color(0xFFFF9800)
                                else -> Color(0xFF7E57C2)
                            }

                            Button(
                                onClick = {
                                    if (!isMatched) {
                                        selectedVietnamese = viMeaning
                                        // Check if English is also selected
                                        if (selectedEnglish != null) {
                                            val correctVi = roundPairs.find { it.englishWord == selectedEnglish }?.vietnameseMeaning
                                            if (correctVi == selectedVietnamese) {
                                                soundController.playCorrectSound()
                                                matchedPairs.value = matchedPairs.value + selectedEnglish!!
                                                score++
                                                selectedEnglish = null
                                                selectedVietnamese = null
                                                if (matchedPairs.value.size == roundPairs.size) {
                                                    isRoundFinished = true
                                                }
                                            } else {
                                                soundController.playIncorrectSound()
                                                selectedEnglish = null
                                                selectedVietnamese = null
                                            }
                                        }
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = bgCol),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                            ) {
                                KidsText(
                                    text = if (isMatched) "✔ $viMeaning" else viMeaning,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (isRoundFinished) {
                    Button(
                        onClick = {
                            isRoundFinished = false
                            if (currentRoundIndex < totalRounds - 1) {
                                currentRoundIndex++
                            } else {
                                isOverallFinished = true
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        KidsText(
                            text = if (currentRoundIndex < totalRounds - 1) "Vòng tiếp theo ➡" else "Hoàn thành vòng cuối 🎉",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

// ==========================================
// PREVIEWS
// ==========================================

@Preview(showBackground = true)
@Composable
fun EnglishTabContentPreview() {
    LittleSparkTheme {
        EnglishTabContent()
    }
}
