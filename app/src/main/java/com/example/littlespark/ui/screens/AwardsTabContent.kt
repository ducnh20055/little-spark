package com.example.littlespark.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlespark.model.AwardBadgeItem
import com.example.littlespark.ui.components.KiddoBottomNavBar
import com.example.littlespark.ui.components.KidsText
import com.example.littlespark.ui.components.KidsTopAppBar
import com.example.littlespark.ui.theme.AppColors
import com.example.littlespark.ui.theme.LittleSparkTheme

@Composable
fun AwardsTabContent(
    selectedIndex: Int = 3,
    onTabSelected: (Int) -> Unit = {},
    badges: List<AwardBadgeItem> = listOf(
        AwardBadgeItem("badge_1", "🌟", "First Step", "Hoàn thành bài học đầu tiên", true, "1 bài học", Color(0xFFFFFBEB), Color(0xFFFEF08A), Color(0xFFD97706)),
        AwardBadgeItem("badge_2", "🔥", "7-Day Streak", "Học liên tục 7 ngày", false, "7 ngày streak", Color(0xFFFFF7ED), Color(0xFFFED7AA), Color(0xFFEA580C)),
        AwardBadgeItem("badge_3", "🧮", "Math Star", "Trả lời đúng 10 phép tính", true, "10 câu đúng", Color(0xFFECFEFF), Color(0xFFA5F3FC), Color(0xFF0891B2)),
        AwardBadgeItem("badge_4", "📚", "Bookworm", "Đạt tích lũy 50 EXP", false, "Đạt 50 EXP", Color(0xFFFAF5FF), Color(0xFFE9D5FF), Color(0xFF9333EA)),
        AwardBadgeItem("badge_5", "🔤", "Alphabet Pro", "Hoàn thành chủ đề Alphabet", false, "15 sao", Color(0xFFEFF6FF), Color(0xFFBFDBFE), Color(0xFF1D4ED8)),
        AwardBadgeItem("badge_6", "🗣️", "Phonics Master", "Chinh phục âm phonic", false, "20 sao", Color(0xFFF0FDF4), Color(0xFFBBF7D0), Color(0xFF15803D)),
        AwardBadgeItem("badge_7", "🐶", "Animal Friend", "Khám phá chủ đề Động vật", false, "25 sao", Color(0xFFFEF2F2), Color(0xFFFECDD3), Color(0xFFB91C1C)),
        AwardBadgeItem("badge_8", "🎨", "Color Artist", "Học thuộc màu sắc rực rỡ", false, "30 sao", Color(0xFFFDF4FF), Color(0xFFF5D0FE), Color(0xFFA21CAF)),
        AwardBadgeItem("badge_9", "🍎", "Fruit Lover", "Sưu tầm tên các loại trái cây", false, "35 sao", Color(0xFFFFF1F2), Color(0xFFFECDD3), Color(0xFFE11D48)),
        AwardBadgeItem("badge_10", "👋", "Polite Kid", "Học câu chào hỏi Greetings", false, "40 sao", Color(0xFFFEFCE8), Color(0xFFFEF08A), Color(0xFFCA8A04)),
        AwardBadgeItem("badge_11", "⭐", "Rising Star", "Đạt mốc 50 sao thưởng", false, "50 sao", Color(0xFFFFFBEB), Color(0xFFFEF08A), Color(0xFFB45309)),
        AwardBadgeItem("badge_12", "🌟", "Super Star", "Đạt mốc 100 sao thưởng", false, "100 sao", Color(0xFFFEFCE8), Color(0xFFFDE047), Color(0xFFA16207)),
        AwardBadgeItem("badge_13", "🚀", "Fast Learner", "Hoàn thành nhiều bài học", false, "Đạt 30 EXP", Color(0xFFF5F3FF), Color(0xFFDDD6FE), Color(0xFF6D28D9)),
        AwardBadgeItem("badge_14", "⏰", "Study Time", "Học tập chăm chỉ 1 giờ", false, "60 phút học", Color(0xFFECFDF5), Color(0xFFA7F3D0), Color(0xFF047857)),
        AwardBadgeItem("badge_15", "🏆", "Champion", "Đạt tích lũy 200 EXP", false, "Đạt 200 EXP", Color(0xFFFFFBEB), Color(0xFFFDE047), Color(0xFFCA8A04)),
        AwardBadgeItem("badge_16", "🔥", "14-Day Streak", "Chuỗi 14 ngày học liên tục", false, "14 ngày streak", Color(0xFFFFF7ED), Color(0xFFFFEDD5), Color(0xFFC2410C)),
        AwardBadgeItem("badge_17", "🎯", "Quiz Master", "Hoàn thành thử thách Đoán hình", false, "45 sao", Color(0xFFFDF2F8), Color(0xFFFBCFE8), Color(0xFFDB2777)),
        AwardBadgeItem("badge_18", "🧩", "Word Matcher", "Hoàn thành trò chơi Ghép chữ", false, "60 sao", Color(0xFFF0FDF4), Color(0xFFD1FAE5), Color(0xFF0D9488)),
        AwardBadgeItem("badge_19", "📖", "Story Reader", "Đọc xong truyện kể Tiếng Anh", false, "Đạt 80 EXP", Color(0xFFF8FAFC), Color(0xFFE2E8F0), Color(0xFF475569)),
        AwardBadgeItem("badge_20", "👑", "Spark King", "Vua thông thái toàn diện", false, "150 sao & 7d streak", Color(0xFFFFFAEB), Color(0xFFFEF08A), Color(0xFFB45309))
    ),
    selectedBadge: AwardBadgeItem? = null,
    onSelectBadge: (AwardBadgeItem?) -> Unit = {}
) {
    var dialogBadge by remember { mutableStateOf<AwardBadgeItem?>(null) }

    val bannerBrush = Brush.linearGradient(
        colors = listOf(
            Color(0xFFFFD54F),
            Color(0xFFFFA726),
            Color(0xFFFF7043)
        )
    )

    val infiniteTransition = rememberInfiniteTransition(label = "trophy_anim")
    val trophyTilt by infiniteTransition.animateFloat(
        initialValue = -7f,
        targetValue = 7f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "trophy_tilt"
    )

    val unlockedCount = badges.count { it.isUnlocked }

    if (dialogBadge != null) {
        val badge = dialogBadge!!
        AlertDialog(
            onDismissRequest = { dialogBadge = null },
            shape = RoundedCornerShape(26.dp),
            containerColor = Color.White,
            icon = {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(if (badge.isUnlocked) badge.bubbleBg else Color(0xFFF1F5F9)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = if (badge.isUnlocked) badge.emoji else "🔒", fontSize = 32.sp)
                }
            },
            title = {
                KidsText(
                    text = badge.title,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 20.sp,
                    color = if (badge.isUnlocked) badge.accentColor else AppColors.TextGray,
                    textAlign = TextAlign.Center
                )
            },
            text = {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    KidsText(
                        text = badge.description,
                        fontSize = 14.sp,
                        color = AppColors.TextDark,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (badge.isUnlocked) AppColors.StatusGreen.copy(alpha = 0.12f) else Color(0xFFF1F5F9)
                    ) {
                        KidsText(
                            text = if (badge.isUnlocked) "⭐ Đã mở khóa thành công!" else "🔒 Điều kiện: ${badge.condition}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (badge.isUnlocked) AppColors.StatusGreen else AppColors.TextGray,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { dialogBadge = null }) {
                    KidsText("Tuyệt vời", color = AppColors.CyanPrimary, fontWeight = FontWeight.ExtraBold)
                }
            }
        )
    }

    Scaffold(
        containerColor = AppColors.ScreenGrayBg,
        topBar = { KidsTopAppBar(title = "Awards") },
        bottomBar = { KiddoBottomNavBar(selectedIndex = selectedIndex, onSelect = onTabSelected) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Banner Tổng kết Huy hiệu
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 10.dp,
                        shape = RoundedCornerShape(28.dp),
                        spotColor = Color(0xFFFF8A65).copy(alpha = 0.45f)
                    )
                    .clip(RoundedCornerShape(28.dp))
                    .background(bannerBrush)
                    .border(2.dp, Color.White.copy(alpha = 0.7f), RoundedCornerShape(28.dp))
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = Color.White.copy(alpha = 0.28f)
                        ) {
                            KidsText(
                                text = "✨ KHO HUY HIỆU CỦA BÉ",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                letterSpacing = 0.6.sp,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }

                        KidsText(
                            text = "$unlockedCount / ${badges.size} Huy hiệu",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )

                        KidsText(
                            text = "Bấm vào huy hiệu để xem chi tiết!",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White.copy(alpha = 0.95f)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(68.dp)
                            .rotate(trophyTilt)
                            .clip(RoundedCornerShape(22.dp))
                            .background(Color.White.copy(alpha = 0.28f))
                            .border(1.5.dp, Color.White.copy(alpha = 0.7f), RoundedCornerShape(22.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "🏆", fontSize = 36.sp)
                    }
                }
            }

            AnimatedVisibility(
                visible = selectedBadge != null,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                val active = selectedBadge
                if (active != null) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = active.cardBg,
                        border = BorderStroke(2.dp, active.accentColor.copy(alpha = 0.45f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(CircleShape)
                                    .background(active.bubbleBg),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = if (active.isUnlocked) active.emoji else "🔒", fontSize = 24.sp)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                KidsText(
                                    text = active.title,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = active.accentColor
                                )
                                KidsText(
                                    text = active.description,
                                    fontSize = 12.sp,
                                    color = AppColors.TextDark
                                )
                            }
                            KidsText(
                                text = "Đóng",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = active.accentColor,
                                modifier = Modifier.clickable { onSelectBadge(null) }
                            )
                        }
                    }
                }
            }

            KidsText(
                text = "Bộ sưu tập huy hiệu",
                fontSize = 17.sp,
                fontWeight = FontWeight.ExtraBold,
                color = AppColors.TextDark
            )

            // Lưới huy hiệu 2 cột
            val rows = badges.chunked(2)
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                rows.forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        rowItems.forEach { badge ->
                            Box(modifier = Modifier.weight(1f)) {
                                BadgeItemCard(
                                    badge = badge,
                                    onClick = {
                                        onSelectBadge(badge)
                                        dialogBadge = badge
                                    }
                                )
                            }
                        }
                        if (rowItems.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun BadgeItemCard(
    badge: AwardBadgeItem,
    onClick: () -> Unit
) {
    val cardBackground = if (badge.isUnlocked) badge.cardBg else Color(0xFFF8FAFC)
    val borderColor = if (badge.isUnlocked) badge.accentColor.copy(alpha = 0.35f) else Color(0xFFE2E8F0)
    val shadowColor = if (badge.isUnlocked) badge.accentColor.copy(alpha = 0.25f) else Color.Black.copy(alpha = 0.05f)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = if (badge.isUnlocked) 6.dp else 2.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = shadowColor
            )
            .clip(RoundedCornerShape(24.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        color = cardBackground,
        border = BorderStroke(1.5.dp, borderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Wrapper Box để không bị cắt xén icon ổ khóa
            Box(
                modifier = Modifier.size(72.dp),
                contentAlignment = Alignment.Center
            ) {
                // Biểu tượng huy hiệu chính
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(if (badge.isUnlocked) badge.bubbleBg else Color(0xFFE2E8F0).copy(alpha = 0.6f))
                        .border(
                            2.dp,
                            if (badge.isUnlocked) badge.accentColor.copy(alpha = 0.4f) else Color(0xFFCBD5E1),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = badge.emoji,
                        fontSize = 30.sp,
                        modifier = Modifier.alpha(if (badge.isUnlocked) 1f else 0.4f)
                    )
                }

                // Huy hiệu ổ khóa nhỏ ở góc dưới bên phải (không bị cắt xén nhờ Wrapper Box)
                if (!badge.isUnlocked) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .offset(x = 0.dp, y = 0.dp)
                            .size(26.dp)
                            .shadow(2.dp, CircleShape)
                            .clip(CircleShape)
                            .background(Color(0xFF64748B))
                            .border(2.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "🔒", fontSize = 11.sp)
                    }
                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                KidsText(
                    text = badge.title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (badge.isUnlocked) AppColors.TextDark else AppColors.TextGray,
                    textAlign = TextAlign.Center
                )
                KidsText(
                    text = badge.description,
                    fontSize = 11.sp,
                    color = AppColors.TextGray,
                    textAlign = TextAlign.Center,
                    maxLines = 2
                )
            }

            // Nhãn trạng thái phía dưới thẻ
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = if (badge.isUnlocked) AppColors.StatusGreen.copy(alpha = 0.12f) else Color(0xFFE2E8F0)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = if (badge.isUnlocked) "⭐" else "🔒",
                        fontSize = 11.sp
                    )
                    KidsText(
                        text = if (badge.isUnlocked) "Đã mở khóa" else "Chưa mở",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (badge.isUnlocked) AppColors.StatusGreen else Color(0xFF64748B)
                    )
                }
            }
        }
    }
}

@Preview(name = "Awards Screen Preview", showBackground = true, widthDp = 360, heightDp = 850)
@Composable
fun AwardsTabContentPreview() {
    LittleSparkTheme {
        AwardsTabContent(
            selectedIndex = 3,
            onTabSelected = {},
            badges = listOf(
                AwardBadgeItem("badge_1", "🌟", "First Step", "Hoàn thành bài học đầu tiên", true, "1 bài học", Color(0xFFFFFBEB), Color(0xFFFEF08A), Color(0xFFD97706)),
                AwardBadgeItem("badge_2", "🔥", "7-Day Streak", "Học liên tục 7 ngày", false, "7 ngày streak", Color(0xFFFFF7ED), Color(0xFFFED7AA), Color(0xFFEA580C)),
                AwardBadgeItem("badge_3", "🧮", "Math Star", "Trả lời đúng 10 phép tính", true, "10 câu đúng", Color(0xFFECFEFF), Color(0xFFA5F3FC), Color(0xFF0891B2)),
                AwardBadgeItem("badge_4", "📚", "Bookworm", "Đạt tích lũy 50 EXP", false, "Đạt 50 EXP", Color(0xFFFAF5FF), Color(0xFFE9D5FF), Color(0xFF9333EA))
            ),
            selectedBadge = null,
            onSelectBadge = {}
        )
    }
}
