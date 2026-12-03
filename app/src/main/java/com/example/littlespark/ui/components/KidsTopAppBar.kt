package com.example.littlespark.ui.components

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlespark.ui.theme.AppColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KidsTopAppBar(
    title: String,
    subtitle: String? = null,
    onBackClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val rainbowStripBrush = Brush.horizontalGradient(
        colors = listOf(
            AppColors.CyanPrimary,
            Color(0xFFFFD54F),
            Color(0xFFFF8A65),
            Color(0xFFBA68C8)
        )
    )

    val infiniteTransition = rememberInfiniteTransition(label = "topbar_sticker_anim")
    val starAngle by infiniteTransition.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "topbar_star_angle"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFFFFFDF9))
    ) {
        TopAppBar(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding(),
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (onBackClick != null) {
                        StickerBackButton(onClick = onBackClick)
                    }

                    // Huy hiệu ngôi sao kiểu sticker viền đậm, không bóng đổ
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .rotate(starAngle)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFFFFEB3B))
                            .border(
                                width = 2.dp,
                                color = AppColors.TextDark,
                                shape = RoundedCornerShape(14.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = AppColors.TextDark,
                            modifier = Modifier.size(21.dp)
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                        KidsText(
                            text = title,
                            fontWeight = FontWeight.ExtraBold,
                            color = AppColors.TextDark,
                            fontSize = 20.sp,
                            maxLines = 1
                        )
                        if (subtitle != null) {
                            KidsText(
                                text = subtitle,
                                fontWeight = FontWeight.Bold,
                                color = AppColors.TextGray,
                                fontSize = 11.sp,
                                maxLines = 1
                            )
                        }
                    }
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent,
                titleContentColor = AppColors.TextDark
            )
        )

        // Dải màu rực rỡ thay cho đường kẻ xám nhạt
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(3.dp)
                .background(rainbowStripBrush)
        )
    }
}

@Composable
private fun StickerBackButton(
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.9f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "sticker_back_scale"
    )

    Box(
        modifier = Modifier
            .size(38.dp)
            .scale(scale)
            .clip(CircleShape)
            .background(Color(0xFFE0F7FA))
            .border(2.dp, AppColors.TextDark, CircleShape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = "Back",
            tint = AppColors.TextDark,
            modifier = Modifier.size(18.dp)
        )
    }
}