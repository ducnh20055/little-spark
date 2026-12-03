package com.example.littlespark.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.littlespark.model.QuickQuizItem
import com.example.littlespark.repository.QuickQuizRepository
import com.example.littlespark.ui.components.KidsText
import com.example.littlespark.ui.components.KidsTopAppBar
import com.example.littlespark.ui.components.SoundFeedbackController
import com.example.littlespark.ui.theme.AppColors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun QuickQuizScreen(
    onBackClick: () -> Unit,
    onRewardEarned: (Int, Int) -> Unit,
    soundEnabled: () -> Boolean
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val soundController = remember(context) { SoundFeedbackController(context, soundEnabled) }

    var questions by remember { mutableStateOf<List<QuickQuizItem>>(emptyList()) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(true) }

    val repository = remember { QuickQuizRepository() }

    DisposableEffect(soundController) {
        onDispose {
            soundController.release()
        }
    }

    LaunchedEffect(Unit) {
        scope.launch {
            val loaded = withContext(Dispatchers.IO) { repository.getQuickQuizItems() }
            questions = loaded
            isLoading = false
        }
    }

    Scaffold(
        containerColor = AppColors.ScreenGrayBg,
        topBar = {
            KidsTopAppBar(
                title = "Đố vui nhanh 🧩",
                onBackClick = onBackClick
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
            } else if (questions.isEmpty()) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(text = "📭", fontSize = 48.sp)
                    KidsText(text = "Chưa có câu hỏi nào!", fontSize = 16.sp, color = AppColors.TextDark)
                    Button(onClick = onBackClick, colors = ButtonDefaults.buttonColors(containerColor = AppColors.CyanPrimary)) {
                        KidsText(text = "Quay lại", color = Color.White, fontSize = 14.sp)
                    }
                }
            } else if (isFinished) {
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
                        Text(text = "🏆", fontSize = 60.sp)
                        KidsText(
                            text = "Hoàn thành xuất sắc!",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = AppColors.TextDark
                        )
                        KidsText(
                            text = "Bé trả lời đúng $correctCount / ${questions.size} câu hỏi",
                            fontSize = 15.sp,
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
                                    text = "+${correctCount * 5} Sao & +${correctCount * 10} EXP",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFB45309)
                                )
                            }
                        }

                        Button(
                            onClick = {
                                val earnedStars = correctCount * 5
                                val earnedExp = correctCount * 10
                                onRewardEarned(earnedStars, earnedExp)
                                soundController.playCompleteLessonSound()
                                onBackClick()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(18.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AppColors.CyanPrimary)
                        ) {
                            KidsText(
                                text = "Nhận thưởng & Về trang chủ",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            } else {
                val q = questions.getOrNull(currentIndex) ?: questions.first()
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            KidsText(
                                text = "Câu ${currentIndex + 1} / ${questions.size}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = AppColors.CyanPrimary
                            )
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = Color(0xFFFFFBEB)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(text = "⭐", fontSize = 12.sp)
                                    KidsText(
                                        text = "$score điểm",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFD97706)
                                    )
                                }
                            }
                        }

                        LinearProgressIndicator(
                            progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(999.dp)),
                            color = AppColors.CyanPrimary,
                            trackColor = Color(0xFFE2E8F0)
                        )
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(6.dp, RoundedCornerShape(26.dp)),
                        shape = RoundedCornerShape(26.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(76.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFF1F5F9)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = q.emoji, fontSize = 40.sp)
                            }

                            KidsText(
                                text = q.prompt,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = AppColors.TextDark,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    val candyColors = listOf(
                        Color(0xFFFF8A65),
                        Color(0xFF42A5F5),
                        Color(0xFF26A69A),
                        Color(0xFFAB47BC)
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        q.options.forEachIndexed { idx, option ->
                            val buttonColor = candyColors[idx % candyColors.size]
                            val isSelected = selectedOption == option
                            val isCorrectAnswer = option == q.correctAnswer

                            val containerBg = when {
                                selectedOption == null -> buttonColor
                                isCorrectAnswer -> Color(0xFF2E7D32)
                                isSelected -> Color(0xFFC62828)
                                else -> buttonColor.copy(alpha = 0.5f)
                            }

                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .shadow(4.dp, RoundedCornerShape(18.dp))
                                    .clip(RoundedCornerShape(18.dp))
                                    .clickable(enabled = selectedOption == null) {
                                        selectedOption = option
                                        if (isCorrectAnswer) {
                                            soundController.playCorrectSound()
                                            score += 10
                                            correctCount += 1
                                        } else {
                                            soundController.playIncorrectSound()
                                        }
                                    },
                                shape = RoundedCornerShape(18.dp),
                                color = containerBg
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    KidsText(
                                        text = option,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                    if (selectedOption != null && isCorrectAnswer) {
                                        Text(text = "✅", fontSize = 18.sp)
                                    } else if (selectedOption == option) {
                                        Text(text = "❌", fontSize = 18.sp)
                                    }
                                }
                            }
                        }
                    }

                    if (selectedOption != null) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (q.explanationVi.isNotBlank()) {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFF8FAFC),
                                    border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                                ) {
                                    KidsText(
                                        text = "💡 ${q.explanationVi}",
                                        fontSize = 13.sp,
                                        color = AppColors.TextDark,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }

                            Button(
                                onClick = {
                                    selectedOption = null
                                    if (currentIndex + 1 < questions.size) {
                                        currentIndex += 1
                                    } else {
                                        isFinished = true
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = AppColors.CyanPrimary)
                            ) {
                                KidsText(
                                    text = if (currentIndex + 1 < questions.size) "Câu tiếp theo →" else "Xem kết quả 🏆",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    } else {
                        Spacer(modifier = heightConstraintForSpacing())
                    }
                }
            }
        }
    }
}

@Composable
private fun heightConstraintForSpacing(): Modifier = Modifier.height(50.dp)
