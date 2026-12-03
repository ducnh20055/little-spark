package com.example.littlespark.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlespark.model.MathCategory
import com.example.littlespark.ui.components.KiddoBottomNavBar
import com.example.littlespark.ui.components.KidsText
import com.example.littlespark.ui.components.KidsTopAppBar
import com.example.littlespark.ui.components.MathCategoryCard
import com.example.littlespark.ui.theme.AppColors
import com.example.littlespark.ui.theme.KidsFontFamily
import com.example.littlespark.ui.theme.LittleSparkTheme

@Composable
fun HomeOverviewTab(
    selectedIndex: Int = 0,
    onTabSelected: (Int) -> Unit = {},
    starCount: Int = 0,
    streakDays: Int = 0,
    weeklyStudyTime: String = "0hr 0 min",
    onOpenPreMaths: () -> Unit,
    onOpenAwards: () -> Unit,
    onOpenQuickQuiz: () -> Unit,
    onOpenListenAndStory: () -> Unit,
    onSelectCategory: (MathCategory) -> Unit
) {
    val featured = remember {
        listOf(
            MathCategory("Addition", AppColors.CardAddition, "1 + 1 = 2", "🐯"),
            MathCategory("Numbers", AppColors.CardNumbers, "1  2  3  4", "🐹")
        )
    }

    var localStars by remember(starCount) { mutableIntStateOf(starCount) }
    var questCompleted by remember { mutableStateOf(false) }
    var activeNotice by remember { mutableStateOf<String?>(null) }

    val heroGradient = Brush.horizontalGradient(
        colors = listOf(AppColors.CyanPrimary, Color(0xFF26A69A))
    )

    Scaffold(
        containerColor = AppColors.ScreenGrayBg,
        topBar = { KidsTopAppBar(title = "Home") },
        bottomBar = { KiddoBottomNavBar(selectedIndex = selectedIndex, onSelect = onTabSelected) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Header lời chào + huy hiệu sao & chuỗi ngày
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    KidsText(
                        text = "Chào mừng",
                        fontSize = 21.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AppColors.TextDark
                    )
                    KidsText(
                        text = "Hôm nay bạn muốn học gì?",
                        fontSize = 12.sp,
                        color = AppColors.TextGray
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = Color(0xFFFFF8E1),
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = "⭐", fontSize = 14.sp)
                            Text(
                                text = "$localStars",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.ExtraBold,
                                fontFamily = KidsFontFamily,
                                color = AppColors.TextDark,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = Color(0xFFFFF3E0),
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = "🔥", fontSize = 14.sp)
                            Text(
                                text = "$streakDays ngày",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = KidsFontFamily,
                                color = AppColors.TextDark,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                }
            }

            // 2. Banner tổng quan tuần (Không còn dòng bấm chuyển hướng biểu đồ)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(24.dp),
                        spotColor = AppColors.CyanPrimary.copy(alpha = 0.35f)
                    )
                    .clip(RoundedCornerShape(24.dp))
                    .background(heroGradient)
                    .border(1.dp, Color.White.copy(alpha = 0.35f), RoundedCornerShape(24.dp))
                    .padding(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        KidsText(
                            text = "TUẦN NÀY ĐÃ HỌC",
                            color = Color.White.copy(alpha = 0.9f),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.6.sp
                        )
                        KidsText(
                            text = weeklyStudyTime,
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "⏱️", fontSize = 28.sp)
                    }
                }
            }

            // 3. Lưới chức năng nhanh 2x2
            KidsText(
                text = "Góc vui học nhanh",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.TextDark
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    HomeQuickTile(
                        emoji = "🧩",
                        title = "Đố vui nhanh",
                        subtitle = "3 câu hỏi vui",
                        badgeBg = Color(0xFFE0F7FA),
                        modifier = Modifier.weight(1f),
                        onClick = { onOpenQuickQuiz() }
                    )
                    HomeQuickTile(
                        emoji = "🎧",
                        title = "Nghe & Kể chuyện",
                        subtitle = "Phát âm tiếng Anh",
                        badgeBg = Color(0xFFF3E5F5),
                        modifier = Modifier.weight(1f),
                        onClick = { onOpenListenAndStory() }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    HomeQuickTile(
                        emoji = "🎨",
                        title = "Hình & Màu sắc",
                        subtitle = "Nhận biết trực quan",
                        badgeBg = Color(0xFFFFF3E0),
                        modifier = Modifier.weight(1f),
                        onClick = { onOpenPreMaths() }
                    )
                    HomeQuickTile(
                        emoji = "🏆",
                        title = "Kho sao thưởng",
                        subtitle = "Sưu tập huy hiệu",
                        badgeBg = Color(0xFFE8F5E9),
                        modifier = Modifier.weight(1f),
                        onClick = { onOpenAwards() }
                    )
                }
            }

            if (activeNotice != null) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = AppColors.CyanPrimary.copy(alpha = 0.12f)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        KidsText(
                            text = activeNotice!!,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = AppColors.TextDark,
                            modifier = Modifier.weight(1f)
                        )
                        KidsText(
                            text = "Đóng",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = AppColors.CyanPrimary,
                            modifier = Modifier.clickable { activeNotice = null }
                        )
                    }
                }
            }

            // 4. Nhiệm vụ 5 phút trong ngày (Bấm Làm ngay chuyển tới Pre-Maths)
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = Color.White,
                shadowElevation = 3.dp,
                border = BorderStroke(1.dp, Color(0xFFF1F5F9))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenPreMaths() }
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFFFFF8E1)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "⚡", fontSize = 22.sp)
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        KidsText(
                            text = "Nhiệm vụ 5 phút: Phép cộng",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = AppColors.TextDark
                        )
                        KidsText(
                            text = "Luyện tập phép cộng để nhận sao",
                            fontSize = 12.sp,
                            color = AppColors.TextGray
                        )
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(AppColors.CyanPrimary.copy(alpha = 0.14f))
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        KidsText(
                            text = "Làm ngay",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = AppColors.CyanPrimary
                        )
                    }
                }
            }

            // 5. Bài học nổi bật
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                KidsText(
                    text = "Bài học nổi bật",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.TextDark
                )
                KidsText(
                    text = "Tất cả",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.CyanPrimary,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onOpenPreMaths() }
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                featured.forEach { item ->
                    Box(modifier = Modifier.weight(1f)) {
                        MathCategoryCard(category = item, onClick = { onSelectCategory(item) })
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun HomeQuickTile(
    emoji: String,
    title: String,
    subtitle: String,
    badgeBg: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(22.dp),
        color = Color.White,
        shadowElevation = 3.dp,
        border = BorderStroke(1.dp, Color(0xFFF1F5F9))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(badgeBg),
                contentAlignment = Alignment.Center
            ) {
                Text(text = emoji, fontSize = 19.sp)
            }
            KidsText(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.TextDark
            )
            KidsText(
                text = subtitle,
                fontSize = 11.sp,
                color = AppColors.TextGray
            )
        }
    }
}

@Preview(name = "Home Overview Tab", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun HomeOverviewTabPreview() {
    LittleSparkTheme {
        HomeOverviewTab(
            selectedIndex = 0,
            onTabSelected = {},
            onOpenPreMaths = {},
            onOpenAwards = {},
            onOpenQuickQuiz = {},
            onOpenListenAndStory = {},
            onSelectCategory = {}
        )
    }
}
