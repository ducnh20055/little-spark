package com.example.littlespark.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.littlespark.ui.theme.AppColors

@Composable
fun KiddoBottomNavBar(
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    val navIcons: List<ImageVector> = listOf(
        Icons.Rounded.Home,
        Icons.AutoMirrored.Rounded.MenuBook,
        Icons.Rounded.Language,
        Icons.Rounded.EmojiEvents,
        Icons.Rounded.GridView
    )

    val pillShape = RoundedCornerShape(32.dp)
    val glassSurfaceBrush = Brush.verticalGradient(
        colors = listOf(
            Color.White.copy(alpha = 0.90f),
            Color.White.copy(alpha = 0.72f)
        )
    )
    val centerGlassBrush = Brush.linearGradient(
        colors = listOf(
            Color(0xFF5C6BC0),
            AppColors.CyanPrimary,
            Color(0xFF26A69A)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
                .shadow(
                    elevation = 22.dp,
                    shape = pillShape,
                    ambientColor = Color(0xFF0F172A).copy(alpha = 0.22f),
                    spotColor = AppColors.CyanPrimary.copy(alpha = 0.38f)
                )
                .clip(pillShape)
                .background(glassSurfaceBrush)
                .border(
                    width = 1.dp,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.95f),
                            Color.White.copy(alpha = 0.35f)
                        )
                    ),
                    shape = pillShape
                )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(14.dp)
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.White.copy(alpha = 0.55f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                navIcons.forEachIndexed { index, icon ->
                    if (index == 2) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .shadow(
                                    elevation = 14.dp,
                                    shape = CircleShape,
                                    ambientColor = AppColors.CyanPrimary.copy(alpha = 0.35f),
                                    spotColor = AppColors.CyanPrimary.copy(alpha = 0.6f)
                                )
                                .clip(CircleShape)
                                .background(centerGlassBrush)
                                .border(
                                    width = 1.dp,
                                    color = Color.White.copy(alpha = 0.75f),
                                    shape = CircleShape
                                )
                                .clickable { onSelect(index) },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = "English",
                                tint = Color.White,
                                modifier = Modifier.size(23.dp)
                            )
                        }
                    } else {
                        val isSelected = selectedIndex == index
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(
                                    if (isSelected) AppColors.CyanPrimary.copy(alpha = 0.14f)
                                    else Color.Transparent
                                )
                                .clickable { onSelect(index) }
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    tint = if (isSelected) AppColors.CyanPrimary else Color(0xFF6B7280),
                                    modifier = Modifier.size(22.dp)
                                )
                                Box(
                                    modifier = Modifier
                                        .size(5.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (isSelected) AppColors.CyanPrimary else Color.Transparent
                                        )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
