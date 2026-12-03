package com.example.littlespark

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.littlespark.ui.screens.AccountTabContent
import com.example.littlespark.ui.screens.AwardsTabContent
import com.example.littlespark.ui.screens.EnglishTabContent
import com.example.littlespark.ui.screens.HomeOverviewTab
import com.example.littlespark.ui.theme.LittleSparkTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LittleSparkComposeUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testHomeOverviewTabRendering() {
        composeTestRule.setContent {
            LittleSparkTheme {
                HomeOverviewTab(
                    selectedIndex = 0,
                    starCount = 35,
                    streakDays = 5,
                    weeklyStudyTime = "1hr 30 min",
                    onOpenPreMaths = {},
                    onOpenAwards = {},
                    onOpenQuickQuiz = {},
                    onOpenListenAndStory = {},
                    onSelectCategory = {}
                )
            }
        }

        // Verify key home elements are displayed
        composeTestRule.onNodeWithText("Chào mừng").assertExists()
        composeTestRule.onNodeWithText("Nhiệm vụ 5 phút: Phép cộng").assertExists()
    }

    @Test
    fun testEnglishTabContentRendering() {
        composeTestRule.setContent {
            LittleSparkTheme {
                EnglishTabContent(selectedIndex = 2)
            }
        }

        // Verify English hub mode cards exist
        composeTestRule.onNodeWithText("Khám phá Chủ đề (Topics)").assertExists()
        composeTestRule.onNodeWithText("Lật thẻ từ vựng (Flashcards)").assertExists()
        composeTestRule.onNodeWithText("Đoán hình vui nhộn (Picture Quiz)").assertExists()
        composeTestRule.onNodeWithText("Ghép chữ & Tìm từ (Word Match)").assertExists()
    }

    @Test
    fun testAwardsTabContentRendering() {
        composeTestRule.setContent {
            LittleSparkTheme {
                AwardsTabContent(selectedIndex = 3)
            }
        }

        // Verify Awards header and badge titles exist
        composeTestRule.onNodeWithText("Awards").assertExists()
        composeTestRule.onNodeWithText("First Step").assertExists()
        composeTestRule.onNodeWithText("7-Day Streak").assertExists()
    }

    @Test
    fun testAccountTabContentRendering() {
        composeTestRule.setContent {
            LittleSparkTheme {
                AccountTabContent(
                    email = "test@example.com",
                    childName = "Bé Minh Anh",
                    starsCount = 35,
                    streakDays = 5,
                    soundEnabled = true
                )
            }
        }

        // Verify Account elements and absence of legacy "Cấp độ Mầm Non" label
        composeTestRule.onNodeWithText("Account").assertExists()
        composeTestRule.onNodeWithText("Bé Minh Anh").assertExists()
        composeTestRule.onNodeWithText("Tổng quan tiến độ & Thành tích").assertExists()
        composeTestRule.onNodeWithText("Tùy chọn học tập & Giao diện").assertExists()
        composeTestRule.onNodeWithText("Đặt lại / Xóa tiến độ học").assertExists()
        composeTestRule.onNodeWithText("Đăng xuất").assertExists()
        
        // Assert "Cấp độ Mầm Non" is completely removed
        composeTestRule.onNodeWithText("Cấp độ Mầm Non").assertDoesNotExist()
    }
}
