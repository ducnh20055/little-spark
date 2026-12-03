package com.example.littlespark.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.littlespark.data.LittleSparkRepository
import com.example.littlespark.model.ActivityPeriod
import com.example.littlespark.model.AwardBadgeItem
import com.example.littlespark.model.MathCategory
import com.example.littlespark.model.AppUiState
import kotlinx.coroutines.flow.StateFlow

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = LittleSparkRepository(application)

    val uiState: StateFlow<AppUiState> = repository.uiState

    fun openLogin() {
        repository.openLogin()
    }

    fun openSignUp() {
        repository.openSignUp()
    }

    fun login(email: String, password: String = "123456") {
        repository.login(email, password)
    }

    fun signUp(email: String, password: String = "123456", childName: String = "Bé Yêu", ageGroup: String = "4 - 6 tuổi") {
        repository.signUp(email, password, childName, ageGroup)
    }

    fun signInWithGoogle(idToken: String, email: String = "", displayName: String = "") {
        repository.signInWithGoogle(idToken, email, displayName)
    }

    fun completeOnboarding() {
        repository.completeOnboarding()
    }

    fun selectTab(tabIndex: Int) {
        repository.selectTab(tabIndex)
    }

    fun openMathCategory(category: MathCategory) {
        repository.openMathCategory(category)
    }

    fun closeMathLessonDetail() {
        repository.closeMathLessonDetail()
    }

    fun selectMathOption(option: String) {
        repository.selectMathOption(option)
    }

    fun nextOrRestartMathQuestion() {
        repository.nextOrRestartMathQuestion()
    }

    fun selectActivityPeriod(period: ActivityPeriod) {
        repository.selectActivityPeriod(period)
    }

    fun selectActivityDay(dayIndex: Int) {
        repository.selectActivityDay(dayIndex)
    }

    fun toggleActivityDate() {
        repository.toggleActivityDate()
    }

    fun selectAwardBadge(badge: AwardBadgeItem?) {
        repository.selectAwardBadge(badge)
    }

    fun setSoundEnabled(enabled: Boolean) {
        repository.setSoundEnabled(enabled)
    }

    fun refreshUserStats() {
        repository.refreshUserStats()
    }

    fun resetUserProgress() {
        repository.resetUserProgress()
    }

    fun updateLearningPreferences(speechRate: Float, showHint: Boolean, soundEnabled: Boolean) {
        repository.updateLearningPreferences(speechRate, showHint, soundEnabled)
    }

    fun updateAvatarEmoji(emoji: String) {
        repository.updateAvatarEmoji(emoji)
    }

    fun logout() {
        repository.logout()
    }

    fun clearStatusBanner() {
        repository.clearStatusBanner()
    }

    fun incrementStudyMinute() {
        repository.incrementStudyMinute()
    }

    fun addRewards(stars: Int, exp: Int) {
        repository.addRewards(stars, exp)
    }

    fun openQuickQuiz() {
        repository.openQuickQuiz()
    }

    fun closeQuickQuiz() {
        repository.closeQuickQuiz()
    }

    fun openListenAndStory() {
        repository.openListenAndStory()
    }

    fun closeListenAndStory() {
        repository.closeListenAndStory()
    }
}
