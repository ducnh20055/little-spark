package com.example.littlespark.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlespark.model.MathCategory
import com.example.littlespark.ui.components.KiddoBottomNavBar
import com.example.littlespark.ui.components.KidsText
import com.example.littlespark.ui.components.KidsTopAppBar
import com.example.littlespark.ui.theme.AppColors
import com.example.littlespark.ui.theme.LittleSparkTheme

@Composable
fun PreMathsTabContent(
    selectedIndex: Int = 1,
    onTabSelected: (Int) -> Unit = {},
    onCourseClick: (MathCategory) -> Unit
) {
    val categories = remember {
        listOf(
            MathCategory("Tables", AppColors.CardTables, "2 x 2 = 4", "🐘"),
            MathCategory("Numbers", AppColors.CardNumbers, "1  2  3  4", "🐹"),
            MathCategory("Addition", AppColors.CardAddition, "1 + 1 = 2", "🐯"),
            MathCategory("Subtraction", AppColors.CardSubtraction, "6 - 4 = 2", "🦌"),
            MathCategory("Multiplication", AppColors.CardMultiplication, "2 × 4 = 8", "🦘"),
            MathCategory("Division", AppColors.CardDivision, "6 ÷ 2 = 3", "🐧")
        )
    }

    val bannerBrush = Brush.linearGradient(
        colors = listOf(
            Color(0xFF00D2E6),
            Color(0xFF7E57C2),
            Color(0xFFFF8A65)
        )
    )

    val infiniteTransition = rememberInfiniteTransition(label = "pre_maths_anim")
    val badgeTilt by infiniteTransition.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1450, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pre_maths_badge_tilt"
    )

    Scaffold(
        containerColor = Color(0xFFFFFDF7),
        topBar = { KidsTopAppBar(title = "Pre Maths") },
        bottomBar = { KiddoBottomNavBar(selectedIndex = selectedIndex, onSelect = onTabSelected) }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(span = { GridItemSpan(2) }) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 10.dp,
                            shape = RoundedCornerShape(28.dp),
                            spotColor = AppColors.CyanPrimary.copy(alpha = 0.4f)
                        )
                        .clip(RoundedCornerShape(28.dp))
                        .background(bannerBrush)
                        .border(2.dp, Color.White.copy(alpha = 0.8f), RoundedCornerShape(28.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(22.dp)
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
                            .padding(horizontal = 18.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = Color(0xFFFFEB3B)
                            ) {
                                KidsText(
                                    text = "🧩 SÂN CHƠI CON SỐ",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = AppColors.TextDark,
                                    letterSpacing = 0.5.sp,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }

                            KidsText(
                                text = "Khám phá ${categories.size} chủ đề",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )

                            KidsText(
                                text = "Chọn một ô màu để bắt đầu luyện tập!",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White.copy(alpha = 0.95f)
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .rotate(badgeTilt)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color(0xFFFFEB3B))
                                .border(2.dp, Color.White, RoundedCornerShape(16.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "🔢", fontSize = 24.sp)
                        }
                    }
                }
            }

            itemsIndexed(categories) { index, category ->
                FunMath3DCard(
                    category = category,
                    accentIndex = index,
                    onClick = { onCourseClick(category) }
                )
            }
        }
    }
}

@Composable
private fun FunMath3DCard(
    category: MathCategory,
    accentIndex: Int,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.93f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "fun_math_card_scale"
    )
    val pressOffset by animateFloatAsState(
        targetValue = if (isPressed) 4f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "fun_math_card_offset"
    )

    val pillColors = remember {
        listOf(
            Color(0xFFFFF59D),
            Color(0xFF80DEEA),
            Color(0xFFFFCC80),
            Color(0xFFA5D6A7),
            Color(0xFFCE93D8),
            Color(0xFF90CAF9)
        )
    }
    val pillBg = pillColors[accentIndex % pillColors.size]

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(176.dp)
            .scale(scale)
    ) {
        // Đế 3D phía dưới tạo độ dày khối kẹo dẻo
        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = (if (isPressed) 1f else 5f).dp)
                .clip(RoundedCornerShape(24.dp))
                .background(category.bgColor.copy(alpha = 0.55f))
        )

        // Mặt thẻ chính
        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(y = pressOffset.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            category.bgColor,
                            category.bgColor.copy(alpha = 0.84f)
                        )
                    )
                )
                .border(2.dp, Color.White.copy(alpha = 0.85f), RoundedCornerShape(24.dp))
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick
                )
        ) {
            // Vệt sáng bóng kính ở mép trên
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(18.dp)
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.White.copy(alpha = 0.42f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.92f))
                        .border(2.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = category.badgeEmoji, fontSize = 28.sp)
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    KidsText(
                        text = category.title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        maxLines = 1
                    )

                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = pillBg
                    ) {
                        KidsText(
                            text = category.formulaPreview,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = AppColors.TextDark,
                            maxLines = 1,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Preview(name = "Pre Maths Tab Content", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun PreMathsTabContentPreview() {
    LittleSparkTheme {
        PreMathsTabContent(
            selectedIndex = 1,
            onTabSelected = {},
            onCourseClick = {}
        )
    }
}