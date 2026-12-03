package com.example.littlespark.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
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
import com.example.littlespark.ui.components.KidsText
import com.example.littlespark.ui.theme.AppColors
import com.example.littlespark.ui.theme.LittleSparkTheme

@Composable
fun OnboardingScreen(
    onJoinClick: () -> Unit,
    onSignUpClick: () -> Unit
) {
    val bgGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFFF5F8),
            Color(0xFFE8F7FF),
            Color(0xFFF3E8FF)
        )
    )
    val starBadgeGradient = Brush.linearGradient(
        colors = listOf(Color(0xFF00D2E6), AppColors.CyanPrimary, Color(0xFF3B82F6))
    )
    val primaryButtonGradient = Brush.horizontalGradient(
        colors = listOf(AppColors.CyanPrimary, Color(0xFF26A69A))
    )

    // Chuyển động nhẹ nhàng để màn hình sinh động với trẻ nhỏ
    val infiniteTransition = rememberInfiniteTransition(label = "kid_onboarding_anim")
    val starFloatY by infiniteTransition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "star_float"
    )
    val starTilt by infiniteTransition.animateFloat(
        initialValue = -7f,
        targetValue = 7f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "star_tilt"
    )

    val loginInteraction = remember { MutableInteractionSource() }
    val isLoginPressed by loginInteraction.collectIsPressedAsState()
    val loginScale = if (isLoginPressed) 0.96f else 1f

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgGradient)
    ) {
        // Bong bóng trang trí mềm mại xung quanh
        Box(
            modifier = Modifier
                .size(160.dp)
                .offset(x = (-45).dp, y = 40.dp)
                .clip(CircleShape)
                .background(Color(0xFFFFD54F).copy(alpha = 0.22f))
        )
        Box(
            modifier = Modifier
                .size(190.dp)
                .offset(x = 240.dp, y = 90.dp)
                .clip(CircleShape)
                .background(Color(0xFF4DD0E1).copy(alpha = 0.20f))
        )
        Box(
            modifier = Modifier
                .size(170.dp)
                .offset(x = 20.dp, y = 650.dp)
                .clip(CircleShape)
                .background(Color(0xFFCE93D8).copy(alpha = 0.18f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Huy hiệu chào mừng trên cùng
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = Color.White.copy(alpha = 0.94f),
                shadowElevation = 3.dp,
                border = BorderStroke(1.dp, Color(0xFFD6EEF8))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(text = "🌈", fontSize = 15.sp)
                    KidsText(
                        text = "Sân chơi học tập vui nhộn",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.TextDark
                    )
                }
            }

            // Trung tâm: Ngôi sao linh vật + tên app + thế giới chủ đề
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(136.dp)
                        .offset(y = starFloatY.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Vòng sáng ngoài cùng
                    Box(
                        modifier = Modifier
                            .size(132.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.65f))
                    )
                    // Khối ngôi sao chính
                    Box(
                        modifier = Modifier
                            .size(106.dp)
                            .rotate(starTilt)
                            .shadow(
                                elevation = 12.dp,
                                shape = CircleShape,
                                spotColor = AppColors.CyanPrimary.copy(alpha = 0.45f)
                            )
                            .clip(CircleShape)
                            .background(starBadgeGradient)
                            .border(3.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = "LittleSpark Star",
                            tint = Color(0xFFFFEB3B),
                            modifier = Modifier.size(58.dp)
                        )
                    }

                    // Sticker nhỏ quanh ngôi sao
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = (-4).dp, y = 8.dp)
                            .size(36.dp)
                            .shadow(4.dp, CircleShape)
                            .clip(CircleShape)
                            .background(Color(0xFFFFF8E1))
                            .border(2.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "🚀", fontSize = 17.sp)
                    }

                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .offset(x = 6.dp, y = (-6).dp)
                            .size(36.dp)
                            .shadow(4.dp, CircleShape)
                            .clip(CircleShape)
                            .background(Color(0xFFE8F5E9))
                            .border(2.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "🧸", fontSize = 17.sp)
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                KidsText(
                    text = "LittleSpark",
                    fontSize = 36.sp,
                    lineHeight = 42.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AppColors.TextDark
                )

                Spacer(modifier = Modifier.height(8.dp))

                KidsText(
                    text = "Học toán và tiếng Anh vui nhộn mỗi ngày",
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    fontWeight = FontWeight.Medium,
                    color = AppColors.TextGray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                Spacer(modifier = Modifier.height(22.dp))

                // 3 thẻ chủ đề màu sắc tươi vui cho trẻ em
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    KidTopicPill(
                        emoji = "🔢",
                        label = "Đếm số",
                        bgColor = Color(0xFFE0F7FA),
                        modifier = Modifier.weight(1f)
                    )
                    KidTopicPill(
                        emoji = "➕",
                        label = "Phép tính",
                        bgColor = Color(0xFFFFF3E0),
                        modifier = Modifier.weight(1f)
                    )
                    KidTopicPill(
                        emoji = "🔤",
                        label = "Chữ cái",
                        bgColor = Color(0xFFF3E5F5),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Hai nút hành động mũm mĩm ở dưới cùng
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp)
                        .scale(loginScale)
                        .shadow(
                            elevation = 10.dp,
                            shape = RoundedCornerShape(22.dp),
                            spotColor = AppColors.CyanPrimary.copy(alpha = 0.45f)
                        )
                        .clip(RoundedCornerShape(22.dp))
                        .background(primaryButtonGradient)
                        .border(1.5.dp, Color.White.copy(alpha = 0.45f), RoundedCornerShape(22.dp))
                        .clickable(
                            interactionSource = loginInteraction,
                            indication = null
                        ) { onJoinClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(text = "⭐", fontSize = 18.sp)
                        KidsText(
                            text = "Đăng nhập",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                    }
                }

                OutlinedButton(
                    onClick = onSignUpClick,
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(
                        width = 1.5.dp,
                        color = AppColors.CyanPrimary.copy(alpha = 0.45f)
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White.copy(alpha = 0.94f),
                        contentColor = AppColors.CyanPrimary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                ) {
                    KidsText(
                        text = "Tạo tài khoản mới",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.CyanPrimary
                    )
                }
            }
        }
    }
}

@Composable
private fun KidTopicPill(
    emoji: String,
    label: String,
    bgColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = Color.White.copy(alpha = 0.95f),
        shadowElevation = 3.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(bgColor),
                contentAlignment = Alignment.Center
            ) {
                Text(text = emoji, fontSize = 19.sp)
            }
            KidsText(
                text = label,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.TextDark,
                maxLines = 1
            )
        }
    }
}

@Preview(name = "Onboarding Screen", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun OnboardingScreenPreview() {
    LittleSparkTheme {
        OnboardingScreen(onJoinClick = {}, onSignUpClick = {})
    }
}