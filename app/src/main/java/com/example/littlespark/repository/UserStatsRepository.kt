package com.example.littlespark.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.littlespark.model.UserProfile
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class UserStatsRepository(context: Context) {

    private val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }
    private val prefs: SharedPreferences = context.getSharedPreferences("little_spark_session", Context.MODE_PRIVATE)

    suspend fun updateUserStats(
        uid: String,
        starsToAdd: Int = 0,
        expToAdd: Int = 0,
        minutesToAdd: Int = 0,
        newStreakDays: Int? = null,
        soundEnabled: Boolean? = null
    ): UserProfile {
        val isReset = prefs.getBoolean("isProgressReset", false)
        val storedStars = if (isReset) 0 else prefs.getInt("stars", -1)
        val currentStars = (if (storedStars < 0) 35 else storedStars) + starsToAdd

        val storedExp = if (isReset) 0 else prefs.getInt("exp", -1)
        val currentExp = (if (storedExp < 0) 120 else storedExp) + expToAdd

        val storedMinutes = if (isReset) 0 else prefs.getInt("weeklyStudyMinutes", -1)
        val currentMinutes = (if (storedMinutes < 0) 260 else storedMinutes) + minutesToAdd

        val currentSound = soundEnabled ?: prefs.getBoolean("soundEnabled", true)
        val currentAvatar = prefs.getString("avatarEmoji", "🐻") ?: "🐻"

        val storedStreak = if (isReset) 0 else prefs.getInt("streakDays", 0)
        val lastStudyDate = if (isReset) "" else (prefs.getString("lastStudyDate", "") ?: "")
        
        val dateFormat = SimpleDateFormat("yyyyMMdd", Locale.getDefault())
        val todayStr = dateFormat.format(Date())

        val finalStreak = when {
            newStreakDays != null -> newStreakDays
            starsToAdd > 0 || expToAdd > 0 -> {
                if (lastStudyDate != todayStr) {
                    if (storedStreak == 0) 1 else storedStreak + 1
                } else {
                    maxOf(storedStreak, 1)
                }
            }
            else -> storedStreak
        }

        prefs.edit().apply {
            putInt("stars", currentStars)
            putInt("exp", currentExp)
            putInt("weeklyStudyMinutes", currentMinutes)
            putInt("streakDays", finalStreak)
            if (starsToAdd > 0 || expToAdd > 0) {
                putString("lastStudyDate", todayStr)
            }
            putBoolean("isProgressReset", false)
            putBoolean("soundEnabled", currentSound)
            apply()
        }

        val updatedProfile = UserProfile(
            uid = uid,
            childName = prefs.getString("childName", "Bé Minh Anh") ?: "Bé Minh Anh",
            parentEmail = prefs.getString("parentEmail", "parent.kids@kiddopath.edu") ?: "parent.kids@kiddopath.edu",
            ageGroup = prefs.getString("ageGroup", "4 - 6 tuổi") ?: "4 - 6 tuổi",
            levelLabel = prefs.getString("levelLabel", "Cấp độ Mầm Non") ?: "Cấp độ Mầm Non",
            avatarEmoji = currentAvatar,
            stars = currentStars,
            exp = currentExp,
            streakDays = finalStreak,
            weeklyStudyMinutes = currentMinutes,
            soundEnabled = currentSound,
            updatedAt = System.currentTimeMillis()
        )

        if (uid.isNotBlank() && !uid.startsWith("mock_")) {
            try {
                firestore.collection("users").document(uid).update(
                    mapOf(
                        "stars" to currentStars,
                        "exp" to currentExp,
                        "weeklyStudyMinutes" to currentMinutes,
                        "streakDays" to finalStreak,
                        "soundEnabled" to currentSound,
                        "avatarEmoji" to currentAvatar,
                        "updatedAt" to System.currentTimeMillis()
                    )
                ).await()
            } catch (_: Exception) {}
        }

        return updatedProfile
    }

    suspend fun updateAvatarEmoji(uid: String, emoji: String) {
        prefs.edit().apply {
            putString("avatarEmoji", emoji)
            apply()
        }

        if (uid.isNotBlank() && !uid.startsWith("mock_")) {
            try {
                firestore.collection("users").document(uid).update(
                    mapOf(
                        "avatarEmoji" to emoji,
                        "updatedAt" to System.currentTimeMillis()
                    )
                ).await()
            } catch (_: Exception) {}
        }
    }

    suspend fun resetUserStats(uid: String) {
        prefs.edit().apply {
            putInt("stars", 0)
            putInt("exp", 0)
            putInt("weeklyStudyMinutes", 0)
            putInt("streakDays", 0)
            putString("lastStudyDate", "")
            putBoolean("isProgressReset", true)
            apply()
        }

        if (uid.isNotBlank() && !uid.startsWith("mock_")) {
            try {
                firestore.collection("users").document(uid).update(
                    mapOf(
                        "stars" to 0,
                        "exp" to 0,
                        "weeklyStudyMinutes" to 0,
                        "streakDays" to 0,
                        "updatedAt" to System.currentTimeMillis()
                    )
                ).await()
            } catch (_: Exception) {}
        }
    }
}
