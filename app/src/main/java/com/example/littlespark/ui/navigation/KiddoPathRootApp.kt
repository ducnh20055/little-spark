package com.example.littlespark.ui.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.littlespark.model.AppRoute
import com.example.littlespark.model.MathCategory
import com.example.littlespark.ui.components.SoundFeedbackController
import com.example.littlespark.ui.components.StudyTimeTracker
import com.example.littlespark.ui.screens.AccountTabContent
import com.example.littlespark.ui.screens.EnglishTabContent
import com.example.littlespark.ui.screens.AwardsTabContent
import com.example.littlespark.ui.screens.HomeOverviewTab
import com.example.littlespark.ui.screens.ListenAndStoryScreen
import com.example.littlespark.ui.screens.LoginScreen
import com.example.littlespark.ui.screens.MathLessonDetailScreen
import com.example.littlespark.ui.screens.OnboardingScreen
import com.example.littlespark.ui.screens.PreMathsTabContent
import com.example.littlespark.ui.screens.QuickQuizScreen
import com.example.littlespark.ui.screens.SignUpScreen
import com.example.littlespark.ui.theme.AppColors
import com.example.littlespark.viewmodel.MainViewModel

@Composable
fun KiddoPathRootApp(
    viewModel: MainViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val currentSoundEnabled by rememberUpdatedState(uiState.soundEnabled)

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

    StudyTimeTracker(
        onMinuteElapsed = {
            viewModel.incrementStudyMinute()
        }
    )

    Surface(modifier = Modifier.fillMaxSize(), color = AppColors.ScreenGrayBg) {
        when (uiState.activeRoute) {
            AppRoute.ONBOARDING -> OnboardingScreen(
                onJoinClick = { viewModel.openLogin() },
                onSignUpClick = { viewModel.openSignUp() }
            )

            AppRoute.LOGIN -> LoginScreen(
                initialEmail = uiState.currentUserEmail,
                onBackClick = { viewModel.completeOnboarding() },
                onLoginSuccess = { email ->
                    viewModel.login(email)
                },
                onGoToSignUp = { viewModel.openSignUp() },
                onGoogleSignIn = { idToken, email, displayName ->
                    viewModel.signInWithGoogle(idToken, email, displayName)
                }
            )

            AppRoute.SIGN_UP -> SignUpScreen(
                initialEmail = uiState.currentUserEmail,
                onBackClick = { viewModel.openLogin() },
                onSignUpSuccess = { email ->
                    viewModel.signUp(email)
                },
                onGoToLogin = { viewModel.openLogin() },
                onGoogleSignIn = { idToken, email, displayName ->
                    viewModel.signInWithGoogle(idToken, email, displayName)
                }
            )

            AppRoute.MAIN_TABS -> {
                when (uiState.selectedBottomTab) {
                    0 -> HomeOverviewTab(
                        selectedIndex = uiState.selectedBottomTab,
                        onTabSelected = { idx -> viewModel.selectTab(idx) },
                        starCount = uiState.starsCount,
                        streakDays = uiState.streakDays,
                        weeklyStudyTime = "${uiState.weeklyStudyMinutes / 60}hr ${uiState.weeklyStudyMinutes % 60} min",
                        onOpenPreMaths = { viewModel.selectTab(1) },
                        onOpenAwards = { viewModel.selectTab(3) },
                        onOpenQuickQuiz = { viewModel.openQuickQuiz() },
                        onOpenListenAndStory = { viewModel.openListenAndStory() },
                        onSelectCategory = { cat ->
                            viewModel.openMathCategory(cat)
                        }
                    )
                    1 -> PreMathsTabContent(
                        selectedIndex = uiState.selectedBottomTab,
                        onTabSelected = { idx -> viewModel.selectTab(idx) },
                        onCourseClick = { cat ->
                            viewModel.openMathCategory(cat)
                        }
                    )
                    2 -> EnglishTabContent(
                        selectedIndex = uiState.selectedBottomTab,
                        onTabSelected = { idx -> viewModel.selectTab(idx) },
                        onRewardEarned = { stars, exp -> viewModel.addRewards(stars, exp) }
                    )
                    3 -> AwardsTabContent(
                        selectedIndex = uiState.selectedBottomTab,
                        onTabSelected = { idx -> viewModel.selectTab(idx) },
                        badges = uiState.awardBadges
                    )
                    4 -> AccountTabContent(
                        email = uiState.currentUserEmail,
                        childName = uiState.currentChildName,
                        starsCount = uiState.starsCount,
                        streakDays = uiState.streakDays,
                        expCount = uiState.expCount,
                        weeklyStudyMinutes = uiState.weeklyStudyMinutes,
                        speechRate = uiState.speechRate,
                        showVietnameseHint = uiState.showVietnameseHint,
                        soundEnabled = uiState.soundEnabled,
                        avatarEmoji = uiState.avatarEmoji,
                        selectedIndex = uiState.selectedBottomTab,
                        onTabSelected = { idx -> viewModel.selectTab(idx) },
                        onSoundToggle = { viewModel.setSoundEnabled(it) },
                        onAvatarChange = { emoji -> viewModel.updateAvatarEmoji(emoji) },
                        onUpdatePreferences = { rate, hint, sound -> viewModel.updateLearningPreferences(rate, hint, sound) },
                        onRefreshStats = { viewModel.refreshUserStats() },
                        onResetProgress = { viewModel.resetUserProgress() },
                        onLogout = { viewModel.logout() }
                    )
                }
            }

            AppRoute.MATH_LESSON_DETAIL -> {
                val category = uiState.activeMathCategory ?: MathCategory(
                    "Addition", AppColors.CardAddition, "1 + 1 = 2", "🐯"
                )
                MathLessonDetailScreen(
                    category = category,
                    onBackClick = { viewModel.closeMathLessonDetail() },
                    soundEnabled = uiState.soundEnabled,
                    questions = uiState.currentMathQuestions,
                    currentIndex = uiState.currentMathQuestionIndex,
                    selectedOption = uiState.selectedMathOption,
                    score = uiState.mathScore,
                    isFinished = uiState.mathLessonFinished,
                    onSelectOption = { selectedOptionStr ->
                        val currentQuestion = uiState.currentMathQuestions.getOrNull(uiState.currentMathQuestionIndex)
                        if (currentQuestion != null) {
                            if (selectedOptionStr == currentQuestion.correctAnswer) {
                                soundController.playCorrectSound()
                            } else {
                                soundController.playIncorrectSound()
                            }
                        }
                        viewModel.selectMathOption(selectedOptionStr)
                    },
                    onNextQuestion = {
                        viewModel.nextOrRestartMathQuestion()
                    }
                )
            }

            AppRoute.QUICK_QUIZ -> QuickQuizScreen(
                onBackClick = { viewModel.closeQuickQuiz() },
                onRewardEarned = { stars, exp -> viewModel.addRewards(stars, exp) },
                soundEnabled = { uiState.soundEnabled }
            )

            AppRoute.LISTEN_AND_STORY -> ListenAndStoryScreen(
                onBackClick = { viewModel.closeListenAndStory() },
                onRewardEarned = { stars, exp -> viewModel.addRewards(stars, exp) },
                soundEnabled = { uiState.soundEnabled }
            )
        }
    }
}
