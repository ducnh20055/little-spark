package com.example.littlespark.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlespark.ui.theme.AppColors

@Composable
fun ActivityChartCard(
    totalHours: String,
    dateText: String,
    onDateClick: () -> Unit,
    dataPoints: List<Float>,
    days: List<String>,
    selectedDayIndex: Int,
    onDaySelected: (Int) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(2.dp, RoundedCornerShape(22.dp))
            .clip(RoundedCornerShape(22.dp))
            .background(Color.White)
            .padding(18.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    KidsText(
                        text = "Tổng thời gian học",
                        fontSize = 12.sp,
                        color = AppColors.TextGray
                    )
                    KidsText(
                        text = totalHours,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AppColors.TextDark
                    )
                }
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = AppColors.ScreenGrayBg,
                    modifier = Modifier.clickable { onDateClick() }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        KidsText(
                            text = dateText,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = AppColors.TextDark
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Rounded.ArrowDropDown,
                            contentDescription = null,
                            tint = AppColors.TextGray,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                dataPoints.forEachIndexed { index, fraction ->
                    val isSelected = index == selectedDayIndex
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onDaySelected(index) }
                    ) {
                        Box(
                            modifier = Modifier
                                .width(16.dp)
                                .height((fraction * 100).dp.coerceAtLeast(12.dp))
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (isSelected) AppColors.CyanPrimary else AppColors.TabContainerBg
                                )
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        KidsText(
                            text = days.getOrElse(index) { "01" },
                            fontSize = 11.sp,
                            color = if (isSelected) AppColors.TextDark else AppColors.TextGray,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
        }
    }
}
