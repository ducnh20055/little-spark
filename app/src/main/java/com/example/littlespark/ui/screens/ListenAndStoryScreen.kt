package com.example.littlespark.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlespark.model.KidsStoryItem
import com.example.littlespark.repository.KidsStoryRepository
import com.example.littlespark.ui.components.KidsText
import com.example.littlespark.ui.components.KidsTopAppBar
import com.example.littlespark.ui.components.SoundFeedbackController
import com.example.littlespark.ui.theme.AppColors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.*

@Composable
fun ListenAndStoryScreen(
    onBackClick: () -> Unit,
    onRewardEarned: (Int, Int) -> Unit,
    soundEnabled: () -> Boolean
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val soundController = remember(context) { SoundFeedbackController(context, soundEnabled) }

    var stories by remember { mutableStateOf<List<KidsStoryItem>>(emptyList()) }
    var selectedStory by remember { mutableStateOf<KidsStoryItem?>(null) }
    var currentPageIndex by remember { mutableIntStateOf(0) }
    var showVietnamese by remember { mutableStateOf(true) }
    var isLoading by remember { mutableStateOf(true) }
    var isStoryFinished by remember { mutableStateOf(false) }

    val repository = remember { KidsStoryRepository() }

    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    var isTtsInitialized by remember { mutableStateOf(false) }

    DisposableEffect(context) {
        val textToSpeech = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val res = tts?.setLanguage(Locale.US)
                if (res != TextToSpeech.LANG_MISSING_DATA && res != TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts?.setSpeechRate(0.75f)
                    isTtsInitialized = true
                }
            }
        }
        tts = textToSpeech
        onDispose {
            textToSpeech.stop()
            textToSpeech.shutdown()
            soundController.release()
        }
    }

    LaunchedEffect(Unit) {
        scope.launch {
            val loaded = withContext(Dispatchers.IO) { repository.getStories() }
            stories = loaded
            isLoading = false
        }
    }

    val currentStory = selectedStory

    Scaffold(
        containerColor = AppColors.ScreenGrayBg,
        topBar = {
            KidsTopAppBar(
                title = if (currentStory == null) "Nghe & Kể chuyện 🎧" else currentStory.title,
                onBackClick = {
                    if (currentStory != null) {
                        selectedStory = null
                        currentPageIndex = 0
                        isStoryFinished = false
                    } else {
                        onBackClick()
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            if (isLoading) {
                CircularProgressIndicator(color = AppColors.CyanPrimary)
            } else if (currentStory == null) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    KidsText(
                        text = "Chọn câu chuyện tiếng Anh:",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.TextDark
                    )

                    stories.forEach { story ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(4.dp, RoundedCornerShape(20.dp))
                                .clip(RoundedCornerShape(20.dp))
                                .clickable {
                                    selectedStory = story
                                    currentPageIndex = 0
                                    isStoryFinished = false
                                },
                            shape = RoundedCornerShape(20.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(52.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFF3E5F5)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = story.coverEmoji, fontSize = 26.sp)
                                }

                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    KidsText(
                                        text = story.title,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = AppColors.TextDark
                                    )
                                    KidsText(
                                        text = story.titleVi,
                                        fontSize = 13.sp,
                                        color = AppColors.TextGray
                                    )
                                    KidsText(
                                        text = "${story.pages.size} trang • 🌟 +10 Sao",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = AppColors.CyanPrimary
                                    )
                                }

                                Text(text = "▶️", fontSize = 20.sp)
                            }
                        }
                    }
                }
            } else if (isStoryFinished) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    color = Color.White,
                    shadowElevation = 8.dp,
                    border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(text = currentStory.coverEmoji, fontSize = 64.sp)
                        KidsText(
                            text = "Hoàn thành câu chuyện!",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = AppColors.TextDark
                        )
                        KidsText(
                            text = "Bé đã đọc xong '${currentStory.title}'",
                            fontSize = 14.sp,
                            color = AppColors.TextGray,
                            textAlign = TextAlign.Center
                        )

                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = Color(0xFFFFF8E1),
                            border = BorderStroke(1.dp, Color(0xFFFDE047))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(text = "⭐", fontSize = 20.sp)
                                KidsText(
                                    text = "+10 Sao & +20 EXP",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFB45309)
                                )
                            }
                        }

                        Button(
                            onClick = {
                                onRewardEarned(10, 20)
                                soundController.playCompleteLessonSound()
                                selectedStory = null
                                currentPageIndex = 0
                                isStoryFinished = false
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(18.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AppColors.CyanPrimary)
                        ) {
                            KidsText(
                                text = "Nhận thưởng & Về danh sách",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            } else {
                val page = currentStory.pages.getOrNull(currentPageIndex) ?: currentStory.pages.first()

                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        KidsText(
                            text = "Trang ${currentPageIndex + 1} / ${currentStory.pages.size}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = AppColors.CyanPrimary
                        )

                        Surface(
                            modifier = Modifier.clickable { showVietnamese = !showVietnamese },
                            shape = RoundedCornerShape(999.dp),
                            color = if (showVietnamese) Color(0xFFE0F7FA) else Color(0xFFF1F5F9)
                        ) {
                            KidsText(
                                text = if (showVietnamese) "Ẩn tiếng Việt" else "Hiện tiếng Việt",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (showVietnamese) AppColors.CyanPrimary else AppColors.TextGray,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .shadow(6.dp, RoundedCornerShape(26.dp)),
                        shape = RoundedCornerShape(26.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .verticalScroll(rememberScrollState())
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFF8FAFC)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = page.emoji, fontSize = 52.sp)
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                KidsText(
                                    text = page.englishText,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = AppColors.TextDark,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.weight(1f)
                                )

                                Surface(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .clickable {
                                            if (isTtsInitialized) {
                                                tts?.speak(page.englishText, TextToSpeech.QUEUE_FLUSH, null, null)
                                            }
                                        },
                                    color = AppColors.CyanPrimary
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(text = "🔊", fontSize = 18.sp)
                                    }
                                }
                            }

                            if (showVietnamese) {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFF1F5F9)
                                ) {
                                    KidsText(
                                        text = page.vietnameseText,
                                        fontSize = 14.sp,
                                        color = AppColors.TextGray,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }

                            if (page.vocabularyHint.isNotBlank()) {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFFFFBEB),
                                    border = BorderStroke(1.dp, Color(0xFFFDE047))
                                ) {
                                    KidsText(
                                        text = "📖 Từ vựng: ${page.vocabularyHint}",
                                        fontSize = 13.sp,
                                        color = Color(0xFFB45309),
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }

                            if (page.phonicsHint.isNotBlank()) {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFECFEFF),
                                    border = BorderStroke(1.dp, Color(0xFFA5F3FC))
                                ) {
                                    KidsText(
                                        text = "🗣️ ${page.phonicsHint}",
                                        fontSize = 13.sp,
                                        color = Color(0xFF0E7490),
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (currentPageIndex > 0) {
                            OutlinedButton(
                                onClick = { currentPageIndex -= 1 },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp),
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, AppColors.CyanPrimary)
                            ) {
                                KidsText(
                                    text = "← Trang trước",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = AppColors.CyanPrimary
                                )
                            }
                        }

                        Button(
                            onClick = {
                                if (currentPageIndex + 1 < currentStory.pages.size) {
                                    currentPageIndex += 1
                                } else {
                                    isStoryFinished = true
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AppColors.CyanPrimary)
                        ) {
                            KidsText(
                                text = if (currentPageIndex + 1 < currentStory.pages.size) "Trang sau →" else "Hoàn thành 🌟",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}
