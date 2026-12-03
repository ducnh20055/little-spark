package com.example.littlespark.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlespark.ui.components.KiddoBottomNavBar
import com.example.littlespark.ui.components.KidsText
import com.example.littlespark.ui.components.KidsTopAppBar
import com.example.littlespark.ui.theme.AppColors
import com.example.littlespark.ui.theme.LittleSparkTheme

data class AccountAvatarOption(
    val id: String,
    val label: String,
    val emoji: String,
    val containerColor: Color,
    val borderColor: Color
)

fun defaultAccountAvatars(): List<AccountAvatarOption> {
    return listOf(
        AccountAvatarOption("av_1", "Gấu con", "🐻", Color(0xFFFFF3E0), Color(0xFFF57C00)),
        AccountAvatarOption("av_2", "Thỏ trắng", "🐰", Color(0xFFF3E8FF), Color(0xFF9333EA)),
        AccountAvatarOption("av_3", "Mèo vàng", "🐱", Color(0xFFFEF08A), Color(0xFFCA8A04)),
        AccountAvatarOption("av_4", "Cún vui vẻ", "🐶", Color(0xFFFEE2E2), Color(0xFFDC2626)),
        AccountAvatarOption("av_5", "Cú thông thái", "🦉", Color(0xFFE0F2FE), Color(0xFF0284C7)),
        AccountAvatarOption("av_6", "Rồng nhỏ", "🦖", Color(0xFFDCFCE7), Color(0xFF16A34A)),
        AccountAvatarOption("av_7", "Kỳ lân sao", "🦄", Color(0xFFFCE7F3), Color(0xFFDB2777)),
        AccountAvatarOption("av_8", "Ong chăm chỉ", "🐝", Color(0xFFFEF9C3), Color(0xFFEAB308)),
        AccountAvatarOption("av_9", "Cá heo xanh", "🐬", Color(0xFFE0F7FA), Color(0xFF00ACC1)),
        AccountAvatarOption("av_10", "Cáo lanh lợi", "🦊", Color(0xFFFFEDD5), Color(0xFFEA580C)),
        AccountAvatarOption("av_11", "Ngôi sao vàng", "⭐", Color(0xFFFEF08A), Color(0xFFEAB308)),
        AccountAvatarOption("av_12", "Cầu vồng", "🌈", Color(0xFFF3E8FF), Color(0xFF7C3AED)),
        AccountAvatarOption("av_13", "Mặt trời", "☀️", Color(0xFFFFEED5), Color(0xFFF97316)),
        AccountAvatarOption("av_14", "Bút chì màu", "🖍️", Color(0xFFF1F5F9), Color(0xFF64748B)),
        AccountAvatarOption("av_15", "Quyển sách", "📖", Color(0xFFE8F5E9), Color(0xFF388E3C)),
        AccountAvatarOption("av_16", "Quả táo đỏ", "🍎", Color(0xFFFEE2E2), Color(0xFFEF4444)),
        AccountAvatarOption("av_17", "Dâu tây", "🍓", Color(0xFFFFE4E6), Color(0xFFF43F5E)),
        AccountAvatarOption("av_18", "Tên lửa", "🚀", Color(0xFFE0F2FE), Color(0xFF2563EB)),
        AccountAvatarOption("av_19", "Vương miện", "👑", Color(0xFFFEF9C3), Color(0xFFCA8A04)),
        AccountAvatarOption("av_20", "Cây thông", "🌲", Color(0xFFDCFCE7), Color(0xFF15803D))
    )
}

@Composable
fun AccountTabContent(
    email: String,
    selectedIndex: Int = 4,
    onTabSelected: (Int) -> Unit = {},
    soundEnabled: Boolean = true,
    childName: String = "Bé Minh Anh",
    starsCount: Int = 35,
    streakDays: Int = 5,
    expCount: Int = 120,
    weeklyStudyMinutes: Int = 260,
    speechRate: Float = 0.85f,
    showVietnameseHint: Boolean = true,
    avatarEmoji: String = "🐻",
    onSoundToggle: (Boolean) -> Unit = {},
    onAvatarChange: (String) -> Unit = {},
    onUpdatePreferences: (Float, Boolean, Boolean) -> Unit = { _, _, _ -> },
    onRefreshStats: () -> Unit = {},
    onResetProgress: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    var showLogoutDialog by remember { mutableStateOf(false) }
    var showStatsDialog by remember { mutableStateOf(false) }
    var showPreferencesDialog by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }
    var showAvatarDialog by remember { mutableStateOf(false) }
    var statusBanner by remember { mutableStateOf<String?>(null) }

    // Temporary preferences state for the dialog
    var tempSpeechRate by remember(speechRate) { mutableFloatStateOf(speechRate) }
    var tempVietnameseHint by remember(showVietnameseHint) { mutableStateOf(showVietnameseHint) }
    var tempSoundEnabled by remember(soundEnabled) { mutableStateOf(soundEnabled) }

    val profileGradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFFE0F7FA), Color(0xFFF3E5F5))
    )

    // Logout Confirmation Dialog
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            shape = RoundedCornerShape(24.dp),
            containerColor = Color.White,
            icon = {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(AppColors.StatusRed.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "👋", fontSize = 24.sp)
                }
            },
            title = {
                KidsText(
                    "Đăng xuất",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = AppColors.TextDark
                )
            },
            text = {
                KidsText(
                    "Bạn có chắc muốn đăng xuất khỏi tài khoản $email không?",
                    fontSize = 13.sp,
                    color = AppColors.TextGray
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        onLogout()
                    }
                ) {
                    KidsText("Đăng xuất", color = AppColors.StatusRed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    KidsText("Hủy", color = AppColors.TextGray, fontWeight = FontWeight.SemiBold)
                }
            }
        )
    }

    // Avatar Selection Dialog (20 Default Avatars Grid)
    if (showAvatarDialog) {
        AlertDialog(
            onDismissRequest = { showAvatarDialog = false },
            shape = RoundedCornerShape(26.dp),
            containerColor = Color.White,
            title = {
                KidsText(
                    "Chọn ảnh đại diện của bé",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = AppColors.TextDark,
                    textAlign = TextAlign.Center
                )
            },
            text = {
                val avatars = remember { defaultAccountAvatars() }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(360.dp)
                ) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(4),
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(avatars) { option ->
                            val isSelected = avatarEmoji == option.emoji
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(option.containerColor)
                                    .border(
                                        width = if (isSelected) 3.dp else 1.5.dp,
                                        color = if (isSelected) AppColors.CyanPrimary else option.borderColor,
                                        shape = RoundedCornerShape(18.dp)
                                    )
                                    .clickable {
                                        onAvatarChange(option.emoji)
                                        statusBanner = "Đã đổi ảnh đại diện thành ${option.label}!"
                                        showAvatarDialog = false
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = option.emoji, fontSize = 28.sp)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showAvatarDialog = false }) {
                    KidsText("Đóng", color = AppColors.TextGray, fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    // 1. Progress & Stats Overview Dialog
    if (showStatsDialog) {
        AlertDialog(
            onDismissRequest = { showStatsDialog = false },
            shape = RoundedCornerShape(24.dp),
            containerColor = Color.White,
            icon = {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(AppColors.CyanPrimary.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "📊", fontSize = 24.sp)
                }
            },
            title = {
                KidsText(
                    "Tổng quan tiến độ & Thành tích",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = AppColors.TextDark
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    KidsText("• Bé học: $childName", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    KidsText("• Tổng số sao tích lũy: $starsCount ⭐", fontSize = 14.sp)
                    KidsText("• Điểm kinh nghiệm EXP: $expCount 🌟", fontSize = 14.sp)
                    KidsText("• Chuỗi ngày học liên tiếp: $streakDays ngày 🔥", fontSize = 14.sp)
                    KidsText("• Thời gian học tuần này: ${weeklyStudyMinutes / 60} giờ ${weeklyStudyMinutes % 60} phút ⏱️", fontSize = 14.sp)
                }
            },
            confirmButton = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = {
                            onRefreshStats()
                            statusBanner = "Đã đồng bộ dữ liệu mới nhất từ đám mây!"
                            showStatsDialog = false
                        }
                    ) {
                        KidsText("🔄 Làm mới / Đồng bộ", color = AppColors.CyanPrimary, fontWeight = FontWeight.Bold)
                    }
                    TextButton(onClick = { showStatsDialog = false }) {
                        KidsText("Đóng", color = AppColors.TextGray, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        )
    }

    // 2. Learning Preferences Dialog
    if (showPreferencesDialog) {
        AlertDialog(
            onDismissRequest = { showPreferencesDialog = false },
            shape = RoundedCornerShape(24.dp),
            containerColor = Color.White,
            title = {
                KidsText(
                    "Tùy chọn học tập & Giao diện",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = AppColors.TextDark
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        KidsText("🔊 Tốc độ đọc phát âm (Speech Rate):", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            listOf(0.75f to "Chậm", 0.85f to "Vừa", 1.0f to "Chuẩn").forEach { (rate, label) ->
                                OutlinedButton(
                                    onClick = { tempSpeechRate = rate },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = if (tempSpeechRate == rate) AppColors.CyanPrimary.copy(alpha = 0.15f) else Color.Transparent
                                    ),
                                    border = BorderStroke(1.5.dp, if (tempSpeechRate == rate) AppColors.CyanPrimary else Color(0xFFCBD5E1))
                                ) {
                                    KidsText(label, fontSize = 12.sp, color = if (tempSpeechRate == rate) AppColors.CyanPrimary else AppColors.TextDark, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            KidsText("🇻🇳 Gợi ý tiếng Việt & Hỗ trợ", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            KidsText("Hiển thị nghĩa và gợi ý phụ đề cho bé", fontSize = 11.sp, color = AppColors.TextGray)
                        }
                        Switch(
                            checked = tempVietnameseHint,
                            onCheckedChange = { tempVietnameseHint = it },
                            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = AppColors.CyanPrimary)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            KidsText("🎵 Âm thanh phản hồi", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            KidsText("Hiệu ứng âm thanh khi trả lời đúng/sai", fontSize = 11.sp, color = AppColors.TextGray)
                        }
                        Switch(
                            checked = tempSoundEnabled,
                            onCheckedChange = { tempSoundEnabled = it },
                            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = AppColors.CyanPrimary)
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onUpdatePreferences(tempSpeechRate, tempVietnameseHint, tempSoundEnabled)
                        onSoundToggle(tempSoundEnabled)
                        statusBanner = "Đã lưu tùy chọn học tập thành công!"
                        showPreferencesDialog = false
                    }
                ) {
                    KidsText("Lưu thay đổi", color = AppColors.CyanPrimary, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showPreferencesDialog = false }) {
                    KidsText("Hủy", color = AppColors.TextGray, fontWeight = FontWeight.SemiBold)
                }
            }
        )
    }

    // 3. Reset Progress Confirmation Dialog
    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            shape = RoundedCornerShape(24.dp),
            containerColor = Color.White,
            icon = {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFFEEEE)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "⚠️", fontSize = 24.sp)
                }
            },
            title = {
                KidsText(
                    "Đặt lại / Xóa tiến độ học",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = AppColors.TextDark
                )
            },
            text = {
                KidsText(
                    "Bạn có chắc chắn muốn đặt lại toàn bộ tiến độ học tập (Sao, EXP, Streak, Thời gian học) về 0 không? Thao tác này sẽ xóa sạch lịch sử học và không thể hoàn tác.",
                    fontSize = 13.sp,
                    color = AppColors.TextGray
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        onResetProgress()
                        statusBanner = "Đã đặt lại toàn bộ tiến độ học tập về 0!"
                    }
                ) {
                    KidsText("Xác nhận Đặt lại", color = AppColors.StatusRed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    KidsText("Hủy", color = AppColors.TextGray, fontWeight = FontWeight.SemiBold)
                }
            }
        )
    }

    Scaffold(
        containerColor = AppColors.ScreenGrayBg,
        topBar = { KidsTopAppBar(title = "Account") },
        bottomBar = { KiddoBottomNavBar(selectedIndex = selectedIndex, onSelect = onTabSelected) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // User Profile Card with Avatar & Edit Pencil Badge
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(24.dp),
                        spotColor = AppColors.CyanPrimary.copy(alpha = 0.22f)
                    ),
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFE2E8F0))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(profileGradient)
                        .padding(18.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Circular Avatar Frame with Edit Pencil Badge at bottom-right
                        Box(
                            modifier = Modifier
                                .size(68.dp)
                                .clickable { showAvatarDialog = true }
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                                    .background(Color.White)
                                    .border(2.5.dp, AppColors.CyanPrimary, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = avatarEmoji, fontSize = 34.sp)
                            }

                            // Pencil Edit Badge Icon
                            Surface(
                                shape = CircleShape,
                                color = Color.White,
                                modifier = Modifier
                                    .size(26.dp)
                                    .align(Alignment.BottomEnd),
                                shadowElevation = 3.dp,
                                border = BorderStroke(1.5.dp, AppColors.CyanPrimary)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.Edit,
                                        contentDescription = "Edit Avatar",
                                        tint = AppColors.CyanPrimary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            KidsText(
                                text = childName,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = AppColors.TextDark
                            )
                            KidsText(
                                text = email,
                                fontSize = 12.sp,
                                color = AppColors.TextGray,
                                maxLines = 1
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = Color.White.copy(alpha = 0.9f)
                            ) {
                                KidsText(
                                    text = "⭐ $starsCount sao • 🔥 $streakDays ngày streak",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = AppColors.CyanPrimary,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }

            if (statusBanner != null) {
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
                            text = statusBanner!!,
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
                            modifier = Modifier.clickable { statusBanner = null }
                        )
                    }
                }
            }

            // Settings & Management Group
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = Color.White,
                shadowElevation = 2.dp,
                border = BorderStroke(1.dp, Color(0xFFF1F5F9))
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                val newState = !soundEnabled
                                onSoundToggle(newState)
                                statusBanner = if (newState) "Đã bật âm thanh vui nhộn" else "Đã tắt âm thanh"
                            }
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFFE0F7FA)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.VolumeUp,
                                    contentDescription = null,
                                    tint = AppColors.CyanPrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Column {
                                KidsText(
                                    text = "Âm thanh & hiệu ứng",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = AppColors.TextDark
                                )
                                KidsText(
                                    text = if (soundEnabled) "Đang bật khi trả lời & nhận sao" else "Đang tắt tiếng",
                                    fontSize = 11.sp,
                                    color = AppColors.TextGray
                                )
                            }
                        }

                        Switch(
                            checked = soundEnabled,
                            onCheckedChange = {
                                onSoundToggle(it)
                                statusBanner = if (it) "Đã bật âm thanh vui nhộn" else "Đã tắt âm thanh"
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = AppColors.CyanPrimary
                            )
                        )
                    }

                    HorizontalDivider(
                        thickness = 1.dp,
                        color = Color(0xFFF1F5F9),
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    AccountInfoRow(
                        icon = Icons.Rounded.Insights,
                        iconBg = Color(0xFFE8F5E9),
                        iconTint = Color(0xFF2E7D32),
                        title = "Tổng quan tiến độ & Thành tích",
                        subtitle = "Xem chi tiết sao, EXP và chuỗi ngày học",
                        onClick = { showStatsDialog = true }
                    )

                    HorizontalDivider(
                        thickness = 1.dp,
                        color = Color(0xFFF1F5F9),
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    AccountInfoRow(
                        icon = Icons.Rounded.Tune,
                        iconBg = Color(0xFFFFF3E0),
                        iconTint = Color(0xFFEF6C00),
                        title = "Tùy chọn học tập & Giao diện",
                        subtitle = "Tốc độ đọc, âm lượng và chế độ hiển thị",
                        onClick = { showPreferencesDialog = true }
                    )

                    HorizontalDivider(
                        thickness = 1.dp,
                        color = Color(0xFFF1F5F9),
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    AccountInfoRow(
                        icon = Icons.Rounded.Refresh,
                        iconBg = Color(0xFFFFEBEE),
                        iconTint = Color(0xFFC62828),
                        title = "Đặt lại / Xóa tiến độ học",
                        subtitle = "Thiết lập lại lịch sử học tập của bé",
                        onClick = { showResetDialog = true }
                    )
                }
            }

            // Logout Button Card
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .clickable { showLogoutDialog = true },
                shape = RoundedCornerShape(20.dp),
                color = Color.White,
                shadowElevation = 2.dp,
                border = BorderStroke(1.dp, AppColors.StatusRed.copy(alpha = 0.25f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(11.dp))
                                .background(AppColors.StatusRed.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Logout,
                                contentDescription = "Logout",
                                tint = AppColors.StatusRed,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        KidsText(
                            text = "Đăng xuất",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = AppColors.StatusRed
                        )
                    }
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = null,
                        tint = AppColors.TextGray
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun AccountInfoRow(
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column {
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
        Icon(
            imageVector = Icons.Rounded.ChevronRight,
            contentDescription = null,
            tint = AppColors.TextGray
        )
    }
}

@Preview(name = "Account Tab Content", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun AccountTabContentPreview() {
    LittleSparkTheme {
        AccountTabContent(
            email = "parent.kids@kiddopath.edu",
            selectedIndex = 4,
            onTabSelected = {},
            soundEnabled = true,
            childName = "Bé Minh Anh",
            starsCount = 35,
            streakDays = 5,
            expCount = 120,
            weeklyStudyMinutes = 260,
            speechRate = 0.85f,
            showVietnameseHint = true,
            avatarEmoji = "🐻",
            onSoundToggle = {},
            onAvatarChange = {},
            onUpdatePreferences = { _, _, _ -> },
            onRefreshStats = {},
            onResetProgress = {},
            onLogout = {}
        )
    }
}
