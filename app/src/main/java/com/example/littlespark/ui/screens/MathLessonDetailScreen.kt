package com.example.littlespark.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlespark.model.MathCategory
import com.example.littlespark.model.MathQuestion
import com.example.littlespark.model.sampleQuestionsFor
import com.example.littlespark.ui.components.KidsText
import com.example.littlespark.ui.components.KidsTopAppBar
import com.example.littlespark.ui.components.SoundFeedbackController
import com.example.littlespark.ui.theme.AppColors
import com.example.littlespark.ui.theme.LittleSparkTheme

@Composable
fun MathLessonDetailScreen(
    category: MathCategory,
    onBackClick: () -> Unit,
    soundEnabled: Boolean = true,
    questions: List<MathQuestion> = remember(category) { sampleQuestionsFor(category) },
    currentIndex: Int = 0,
    selectedOption: String? = null,
    score: Int = 0,
    isFinished: Boolean = false,
    onSelectOption: (String) -> Unit = {},
    onNextQuestion: () -> Unit = {}
) {
    val context = LocalContext.current
    val currentSoundEnabled by rememberUpdatedState(soundEnabled)

    val soundController = remember(context) {
        SoundFeedbackController(
            context = context,
            soundEnabled = { currentSoundEnabled }
        )
    }

    DisposableEffect(soundController) {
        onDispose {
            soundController.release()
        }
    }

    val question = questions.getOrNull(currentIndex) ?: questions.first()
    val formattedPrompt = remember(question.prompt) {
        question.prompt.replace(Regex("\\s*bằng mấy\\??$", RegexOption.IGNORE_CASE), " = ?")
    }
    val isChecked = selectedOption != null
    val isCorrect = selectedOption == question.correctAnswer
    val progressFraction = ((currentIndex + 1).toFloat() / questions.size.coerceAtLeast(1)).coerceIn(0f, 1f)

    val optionLetters = remember { listOf("A", "B", "C", "D") }
    val optionBubbleColors = remember {
        listOf(
            Color(0xFFFFF59D),
            Color(0xFF80DEEA),
            Color(0xFFFFCC80),
            Color(0xFFCE93D8)
        )
    }

    val bannerBrush = Brush.linearGradient(
        colors = listOf(
            category.bgColor,
            Color(0xFF26C6DA),
            Color(0xFF7E57C2)
        )
    )

    val infiniteTransition = rememberInfiniteTransition(label = "math_sparkle_anim")
    val starAngle by infiniteTransition.animateFloat(
        initialValue = -12f,
        targetValue = 12f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "math_star_angle"
    )
    val floatOffset by infiniteTransition.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "math_badge_float"
    )

    Scaffold(
        containerColor = Color(0xFFFFFDF7),
        topBar = {
            KidsTopAppBar(title = category.title, onBackClick = onBackClick)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            if (isFinished) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    color = Color.White,
                    shadowElevation = 8.dp,
                    border = BorderStroke(2.dp, AppColors.CyanPrimary)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(text = "🎉", fontSize = 48.sp)
                        KidsText(
                            text = "Hoàn thành xuất sắc!",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = AppColors.TextDark,
                            textAlign = TextAlign.Center
                        )
                        KidsText(
                            text = "Bé đã đạt được tổng $score điểm và nhận sao thưởng vui nhộn.",
                            fontSize = 13.sp,
                            color = AppColors.TextGray,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        FunNext3DButton(
                            label = "Quay lại trang chủ ⭐",
                            onClick = {
                                onBackClick()
                            }
                        )
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 10.dp,
                            shape = RoundedCornerShape(28.dp),
                            spotColor = category.bgColor.copy(alpha = 0.45f)
                        )
                        .clip(RoundedCornerShape(28.dp))
                        .background(bannerBrush)
                        .border(2.dp, Color.White.copy(alpha = 0.8f), RoundedCornerShape(28.dp))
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

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = Color.White
                            ) {
                                KidsText(
                                    text = "Câu ${currentIndex + 1} / ${questions.size}",
                                    color = AppColors.TextDark,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = Color(0xFFFFEB3B)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(text = "⭐", fontSize = 12.sp)
                                    KidsText(
                                        text = "$score điểm",
                                        color = AppColors.TextDark,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.offset(y = floatOffset.dp)
                            ) {
                                BannerSymbolBubble(symbol = "+", bg = Color(0xFFFFF59D))
                                BannerSymbolBubble(symbol = "−", bg = Color(0xFF80DEEA))
                                BannerSymbolBubble(symbol = "×", bg = Color(0xFFFFCC80))
                                BannerSymbolBubble(symbol = "÷", bg = Color(0xFFCE93D8))
                            }

                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .rotate(starAngle)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(Color(0xFFFFEB3B))
                                    .border(2.dp, Color.White, RoundedCornerShape(16.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "✨", fontSize = 24.sp)
                            }
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.3f))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(progressFraction)
                                    .fillMaxHeight()
                                    .clip(CircleShape)
                                    .background(Color(0xFFFFEB3B))
                            )
                        }
                    }
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 6.dp,
                            shape = RoundedCornerShape(26.dp),
                            spotColor = Color(0xFF0F172A).copy(alpha = 0.08f)
                        ),
                    shape = RoundedCornerShape(26.dp),
                    color = Color.White,
                    border = BorderStroke(2.dp, Color(0xFFE0F7FA))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        KidsText(
                            text = formattedPrompt,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = AppColors.TextDark,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                val rows = question.options.chunked(2)
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    rows.forEachIndexed { rowIdx, rowOptions ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            rowOptions.forEachIndexed { colIdx, opt ->
                                val flatIdx = rowIdx * 2 + colIdx
                                val letter = optionLetters.getOrElse(flatIdx) { "•" }
                                val bubbleColor = optionBubbleColors[flatIdx % optionBubbleColors.size]

                                val isSelected = selectedOption == opt
                                val isRightOption = isChecked && opt == question.correctAnswer
                                val isWrongSelected = isChecked && isSelected && !isCorrect

                                val cardBg = when {
                                    isRightOption -> Color(0xFFDCFCE7)
                                    isWrongSelected -> Color(0xFFFEE2E2)
                                    isSelected -> Color(0xFFE0F7FA)
                                    else -> Color.White
                                }
                                val borderColor = when {
                                    isRightOption -> AppColors.StatusGreen
                                    isWrongSelected -> AppColors.StatusRed
                                    !isChecked && isSelected -> AppColors.CyanPrimary
                                    else -> bubbleColor
                                }
                                val bottomLipColor = when {
                                    isRightOption -> Color(0xFF16A34A)
                                    isWrongSelected -> Color(0xFFDC2626)
                                    !isChecked && isSelected -> Color(0xFF00838F)
                                    else -> Color(0xFFCBD5E1)
                                }

                                FunAnswer3DTile(
                                    letter = letter,
                                    bubbleColor = bubbleColor,
                                    optionText = opt,
                                    enabled = !isChecked,
                                    isSelected = isSelected,
                                    cardBg = cardBg,
                                    borderColor = borderColor,
                                    bottomLipColor = bottomLipColor,
                                    modifier = Modifier.weight(1f),
                                    onClick = {
                                        onSelectOption(opt)
                                        if (opt == question.correctAnswer) {
                                            soundController.playCorrectSound()
                                        } else {
                                            soundController.playIncorrectSound()
                                        }
                                    }
                                )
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
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(22.dp),
                            color = if (isCorrect) Color(0xFFDCFCE7) else Color(0xFFFFF3E0),
                            border = BorderStroke(
                                2.dp,
                                if (isCorrect) AppColors.StatusGreen else Color(0xFFFFB74D)
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = if (isCorrect) "🥳 " else "🐣 ",
                                    fontSize = 20.sp
                                )
                                KidsText(
                                    text = if (isCorrect) {
                                        "Hoan hô! Chính xác +10 điểm"
                                    } else {
                                        "Suýt trúng rồi! Đáp án là ${question.correctAnswer}"
                                    },
                                    color = if (isCorrect) AppColors.StatusGreen else Color(0xFFE65100),
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 14.sp,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        FunNext3DButton(
                            label = if (currentIndex < questions.lastIndex) "Câu tiếp theo 🚀" else "Hoàn thành bài học 🎉",
                            onClick = {
                                onNextQuestion()
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun BannerSymbolBubble(
    symbol: String,
    bg: Color
) {
    Box(
        modifier = Modifier
            .size(38.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .border(1.5.dp, Color.White, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        KidsText(
            text = symbol,
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            color = AppColors.TextDark
        )
    }
}

@Composable
private fun FunAnswer3DTile(
    letter: String,
    bubbleColor: Color,
    optionText: String,
    enabled: Boolean,
    isSelected: Boolean,
    cardBg: Color,
    borderColor: Color,
    bottomLipColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.93f else if (isSelected) 1.03f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "fun_answer_scale"
    )
    val pressOffset by animateFloatAsState(
        targetValue = if (isPressed && enabled) 4f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "fun_answer_offset"
    )

    Box(
        modifier = modifier
            .height(74.dp)
            .scale(scale),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = (if (isPressed && enabled) 1f else 4.5f).dp)
                .clip(RoundedCornerShape(20.dp))
                .background(bottomLipColor)
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = pressOffset.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(cardBg)
                .border(2.dp, borderColor, RoundedCornerShape(20.dp))
                .clickable(
                    enabled = enabled,
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick
                )
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(bubbleColor),
                    contentAlignment = Alignment.Center
                ) {
                    KidsText(
                        text = letter,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AppColors.TextDark
                    )
                }

                KidsText(
                    text = optionText,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AppColors.TextDark
                )
            }
        }
    }
}

@Composable
private fun FunNext3DButton(
    label: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFFF7043)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
    ) {
        KidsText(
            text = label,
            fontSize = 16.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White
        )
    }
}

@Preview(name = "Math Lesson Detail Screen", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun MathLessonDetailScreenPreview() {
    LittleSparkTheme {
        MathLessonDetailScreen(
            category = MathCategory("Addition", AppColors.CardAddition, "1 + 1 = 2", "🐯"),
            onBackClick = {}
        )
    }
}