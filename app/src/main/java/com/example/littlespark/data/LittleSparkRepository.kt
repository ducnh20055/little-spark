package com.example.littlespark.data

import android.content.Context
import com.example.littlespark.model.*
import com.example.littlespark.repository.AuthSessionRepository
import com.example.littlespark.repository.UserStatsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LittleSparkRepository(context: Context? = null) {
    private val scope = CoroutineScope(Dispatchers.IO)
    private val authRepo = context?.let { AuthSessionRepository(it) }
    private val statsRepo = context?.let { UserStatsRepository(it) }

    private val initialSession = authRepo?.getLocalSessionSync()

    private val _uiState = MutableStateFlow(
        if (initialSession != null) {
            AppUiState(
                isLoggedIn = true,
                currentUserEmail = initialSession.parentEmail,
                currentChildName = initialSession.childName,
                currentAgeGroup = initialSession.ageGroup,
                currentLevelLabel = initialSession.levelLabel,
                starsCount = initialSession.stars,
                expCount = initialSession.exp,
                streakDays = initialSession.streakDays,
                weeklyStudyMinutes = initialSession.weeklyStudyMinutes,
                soundEnabled = initialSession.soundEnabled,
                avatarEmoji = initialSession.avatarEmoji,
                activeRoute = AppRoute.MAIN_TABS
            )
        } else {
            AppUiState()
        }
    )
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    init {
        restoreSession()
    }

    private fun restoreSession() {
        if (authRepo == null) return
        scope.launch {
            val session = authRepo.getOrRestoreSession()
            if (session != null) {
                _uiState.update { current ->
                    current.copy(
                        isLoggedIn = true,
                        currentUserEmail = session.parentEmail,
                        currentChildName = session.childName,
                        currentAgeGroup = session.ageGroup,
                        currentLevelLabel = session.levelLabel,
                        starsCount = session.stars,
                        expCount = session.exp,
                        streakDays = session.streakDays,
                        weeklyStudyMinutes = session.weeklyStudyMinutes,
                        soundEnabled = session.soundEnabled,
                        avatarEmoji = session.avatarEmoji,
                        activeRoute = AppRoute.MAIN_TABS
                    )
                }
            } else {
                _uiState.update { current ->
                    current.copy(
                        isLoggedIn = false,
                        currentUserEmail = "",
                        activeRoute = AppRoute.ONBOARDING
                    )
                }
            }
        }
    }

    fun openLogin() {
        _uiState.update { current ->
            current.copy(activeRoute = AppRoute.LOGIN)
        }
    }

    fun openSignUp() {
        _uiState.update { current ->
            current.copy(activeRoute = AppRoute.SIGN_UP)
        }
    }

    fun login(email: String, password: String = "123456") {
        scope.launch {
            if (authRepo != null) {
                val res = authRepo.login(email, password)
                res.getOrNull()?.let { profile ->
                    _uiState.update { current ->
                        current.copy(
                            isLoggedIn = true,
                            currentUserEmail = profile.parentEmail,
                            currentChildName = profile.childName,
                            currentAgeGroup = profile.ageGroup,
                            currentLevelLabel = profile.levelLabel,
                            starsCount = profile.stars,
                            expCount = profile.exp,
                            streakDays = profile.streakDays,
                            weeklyStudyMinutes = profile.weeklyStudyMinutes,
                            soundEnabled = profile.soundEnabled,
                            avatarEmoji = profile.avatarEmoji,
                            activeRoute = AppRoute.MAIN_TABS,
                            selectedBottomTab = 0,
                            statusBanner = "Đăng nhập thành công $email"
                        )
                    }
                    return@launch
                }
            }
            _uiState.update { current ->
                current.copy(
                    isLoggedIn = true,
                    currentUserEmail = email,
                    activeRoute = AppRoute.MAIN_TABS,
                    selectedBottomTab = 0,
                    statusBanner = "Đăng nhập thành công $email"
                )
            }
        }
    }

    fun signUp(email: String, password: String = "123456", childName: String = "Bé Yêu", ageGroup: String = "4 - 6 tuổi") {
        scope.launch {
            if (authRepo != null) {
                val res = authRepo.signUp(email, password, childName, ageGroup)
                res.getOrNull()?.let { profile ->
                    _uiState.update { current ->
                        current.copy(
                            isLoggedIn = true,
                            currentUserEmail = profile.parentEmail,
                            currentChildName = profile.childName,
                            currentAgeGroup = profile.ageGroup,
                            currentLevelLabel = profile.levelLabel,
                            starsCount = profile.stars,
                            expCount = profile.exp,
                            streakDays = profile.streakDays,
                            weeklyStudyMinutes = profile.weeklyStudyMinutes,
                            soundEnabled = profile.soundEnabled,
                            avatarEmoji = profile.avatarEmoji,
                            activeRoute = AppRoute.MAIN_TABS,
                            selectedBottomTab = 0,
                            statusBanner = "Đã tạo tài khoản cho $childName!"
                        )
                    }
                    return@launch
                }
            }
            _uiState.update { current ->
                current.copy(
                    isLoggedIn = true,
                    currentUserEmail = email,
                    currentChildName = if (childName.isNotBlank()) childName else "Bé Minh Anh",
                    activeRoute = AppRoute.MAIN_TABS,
                    selectedBottomTab = 0,
                    statusBanner = "Đã tạo tài khoản với $email"
                )
            }
        }
    }

    fun signInWithGoogle(idToken: String, email: String = "", displayName: String = "") {
        scope.launch {
            if (authRepo != null) {
                val res = authRepo.signInWithGoogleCredential(idToken, email, displayName)
                res.getOrNull()?.let { profile ->
                    _uiState.update { current ->
                        current.copy(
                            isLoggedIn = true,
                            currentUserEmail = profile.parentEmail,
                            currentChildName = profile.childName,
                            currentAgeGroup = profile.ageGroup,
                            currentLevelLabel = profile.levelLabel,
                            starsCount = profile.stars,
                            expCount = profile.exp,
                            streakDays = profile.streakDays,
                            weeklyStudyMinutes = profile.weeklyStudyMinutes,
                            soundEnabled = profile.soundEnabled,
                            avatarEmoji = profile.avatarEmoji,
                            activeRoute = AppRoute.MAIN_TABS,
                            selectedBottomTab = 0,
                            statusBanner = "Đăng nhập Google thành công!"
                        )
                    }
                    return@launch
                }
            }
            _uiState.update { current ->
                current.copy(
                    isLoggedIn = true,
                    currentUserEmail = if (email.isNotBlank()) email else "google.parent@littlespark.edu",
                    currentChildName = if (displayName.isNotBlank()) displayName else "Bé Google",
                    activeRoute = AppRoute.MAIN_TABS,
                    selectedBottomTab = 0,
                    statusBanner = "Đăng nhập Google thành công!"
                )
            }
        }
    }

    fun logout() {
        scope.launch {
            authRepo?.logout()
            _uiState.update { current ->
                current.copy(
                    isLoggedIn = false,
                    currentUserEmail = "",
                    activeRoute = AppRoute.ONBOARDING,
                    statusBanner = "Đã đăng xuất tài khoản"
                )
            }
        }
    }

    fun completeOnboarding() {
        _uiState.update { current ->
            current.copy(activeRoute = AppRoute.LOGIN)
        }
    }

    fun selectTab(tabIndex: Int) {
        _uiState.update { current ->
            current.copy(selectedBottomTab = tabIndex)
        }
    }

    fun openMathCategory(category: MathCategory) {
        val questions = sampleQuestionsFor(category)
        _uiState.update { current ->
            current.copy(
                activeMathCategory = category,
                currentMathQuestions = questions,
                currentMathQuestionIndex = 0,
                selectedMathOption = null,
                mathScore = 0,
                mathLessonFinished = false,
                activeRoute = AppRoute.MATH_LESSON_DETAIL
            )
        }
    }

    fun closeMathLessonDetail() {
        _uiState.update { current ->
            current.copy(
                activeRoute = AppRoute.MAIN_TABS,
                activeMathCategory = null,
                currentMathQuestions = emptyList(),
                currentMathQuestionIndex = 0,
                selectedMathOption = null
            )
        }
    }

    fun selectMathOption(option: String) {
        _uiState.update { current ->
            if (current.selectedMathOption != null) return@update current
            val questions = current.currentMathQuestions
            val index = current.currentMathQuestionIndex
            val question = questions.getOrNull(index) ?: return@update current
            val isCorrect = option == question.correctAnswer
            val addedScore = if (isCorrect) 10 else 0
            val newScore = current.mathScore + addedScore
            val newStars = if (isCorrect) current.starsCount + 2 else current.starsCount
            val newExp = if (isCorrect) current.expCount + 5 else current.expCount

            current.copy(
                selectedMathOption = option,
                mathScore = newScore,
                starsCount = newStars,
                expCount = newExp
            )
        }
    }

    fun nextOrRestartMathQuestion() {
        _uiState.update { current ->
            val questions = current.currentMathQuestions
            val nextIndex = current.currentMathQuestionIndex + 1
            if (nextIndex < questions.size) {
                current.copy(
                    currentMathQuestionIndex = nextIndex,
                    selectedMathOption = null
                )
            } else {
                addRewards(15, 30)
                current.copy(
                    currentMathQuestionIndex = 0,
                    selectedMathOption = null,
                    mathLessonFinished = true,
                    statusBanner = "Hoàn thành bài học! +15 ⭐, +30 EXP"
                )
            }
        }
    }

    fun selectActivityPeriod(period: ActivityPeriod) {
        _uiState.update { current ->
            current.copy(activityPeriod = period)
        }
    }

    fun selectActivityDay(dayIndex: Int) {
        _uiState.update { current ->
            val currentSeries = current.activityChartData[current.activityPeriod] ?: return@update current
            val selectedDate = currentSeries.days.getOrNull(dayIndex) ?: "3"
            current.copy(
                selectedActivityDayIndex = dayIndex,
                selectedActivityDateText = "$selectedDate, Feb 2026"
            )
        }
    }

    fun toggleActivityDate() {
        _uiState.update { current ->
            val newDate = if (current.selectedActivityDateText.contains("3")) "10, Feb 2026" else "3, Feb 2026"
            current.copy(selectedActivityDateText = newDate)
        }
    }

    fun selectAwardBadge(badge: AwardBadgeItem?) {
        _uiState.update { current ->
            current.copy(selectedBadgeDetail = badge)
        }
    }

    fun setSoundEnabled(enabled: Boolean) {
        scope.launch {
            if (authRepo != null && statsRepo != null) {
                val session = authRepo.getOrRestoreSession()
                val uid = session?.uid ?: "mock_uid"
                statsRepo.updateUserStats(uid = uid, soundEnabled = enabled)
            }
            _uiState.update { current ->
                current.copy(
                    soundEnabled = enabled,
                    statusBanner = if (enabled) "Đã bật âm thanh vui nhộn" else "Đã tắt âm thanh"
                )
            }
        }
    }

    fun refreshUserStats() {
        scope.launch {
            if (authRepo != null) {
                val session = authRepo.getOrRestoreSession()
                if (session != null) {
                    _uiState.update { current ->
                        current.copy(
                            starsCount = session.stars,
                            expCount = session.exp,
                            streakDays = session.streakDays,
                            weeklyStudyMinutes = session.weeklyStudyMinutes,
                            soundEnabled = session.soundEnabled,
                            avatarEmoji = session.avatarEmoji,
                            statusBanner = "Đã đồng bộ dữ liệu mới nhất từ hệ thống!"
                        )
                    }
                }
            } else {
                _uiState.update { current ->
                    current.copy(
                        statusBanner = "Đã đồng bộ dữ liệu cục bộ!"
                    )
                }
            }
        }
    }

    fun resetUserProgress() {
        scope.launch {
            if (authRepo != null && statsRepo != null) {
                val session = authRepo.getOrRestoreSession()
                val uid = session?.uid ?: "mock_uid"
                statsRepo.resetUserStats(uid)
            }
            _uiState.update { current ->
                current.copy(
                    starsCount = 0,
                    expCount = 0,
                    streakDays = 0,
                    weeklyStudyMinutes = 0,
                    statusBanner = "Đã đặt lại toàn bộ tiến độ học tập về 0!"
                )
            }
        }
    }

    fun updateLearningPreferences(speechRate: Float, showHint: Boolean, soundEnabled: Boolean) {
        scope.launch {
            if (authRepo != null && statsRepo != null) {
                val session = authRepo.getOrRestoreSession()
                val uid = session?.uid ?: "mock_uid"
                statsRepo.updateUserStats(uid = uid, soundEnabled = soundEnabled)
            }
            _uiState.update { current ->
                current.copy(
                    speechRate = speechRate,
                    showVietnameseHint = showHint,
                    soundEnabled = soundEnabled,
                    statusBanner = "Đã lưu tùy chọn học tập thành công!"
                )
            }
        }
    }

    fun updateAvatarEmoji(emoji: String) {
        scope.launch {
            if (authRepo != null && statsRepo != null) {
                val session = authRepo.getOrRestoreSession()
                val uid = session?.uid ?: "mock_uid"
                statsRepo.updateAvatarEmoji(uid, emoji)
            }
            _uiState.update { current ->
                current.copy(
                    avatarEmoji = emoji,
                    statusBanner = "Đã đổi ảnh đại diện thành công!"
                )
            }
        }
    }

    fun clearStatusBanner() {
        _uiState.update { current ->
            current.copy(statusBanner = null)
        }
    }

    fun incrementStudyMinute() {
        scope.launch {
            if (authRepo != null && statsRepo != null) {
                val session = authRepo.getOrRestoreSession()
                val uid = session?.uid ?: "mock_uid"
                val updated = statsRepo.updateUserStats(uid = uid, minutesToAdd = 1)
                _uiState.update { current ->
                    current.copy(
                        weeklyStudyMinutes = updated.weeklyStudyMinutes
                    )
                }
            } else {
                _uiState.update { current ->
                    current.copy(
                        weeklyStudyMinutes = current.weeklyStudyMinutes + 1
                    )
                }
            }
        }
    }

    fun addRewards(stars: Int, exp: Int) {
        scope.launch {
            if (authRepo != null && statsRepo != null) {
                val session = authRepo.getOrRestoreSession()
                val uid = session?.uid ?: "mock_uid"
                val updated = statsRepo.updateUserStats(uid = uid, starsToAdd = stars, expToAdd = exp)
                _uiState.update { current ->
                    current.copy(
                        starsCount = updated.stars,
                        expCount = updated.exp,
                        streakDays = updated.streakDays
                    )
                }
            } else {
                _uiState.update { current ->
                    current.copy(
                        starsCount = current.starsCount + stars,
                        expCount = current.expCount + exp
                    )
                }
            }
        }
    }

    fun openQuickQuiz() {
        _uiState.update { current ->
            current.copy(activeRoute = AppRoute.QUICK_QUIZ)
        }
    }

        fun closeQuickQuiz() {
        _uiState.update { current ->
            current.copy(activeRoute = AppRoute.MAIN_TABS)
        }
    }

    fun openListenAndStory() {
        _uiState.update { current ->
            current.copy(activeRoute = AppRoute.LISTEN_AND_STORY)
        }
    }

    fun closeListenAndStory() {
        _uiState.update { current ->
            current.copy(activeRoute = AppRoute.MAIN_TABS)
        }
    }
}
