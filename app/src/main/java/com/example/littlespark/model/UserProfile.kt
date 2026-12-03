package com.example.littlespark.model

data class UserProfile(
    val uid: String = "",
    val childName: String = "Bé Minh Anh",
    val parentEmail: String = "parent.kids@kiddopath.edu",
    val ageGroup: String = "4 - 6 tuổi",
    val levelLabel: String = "Cấp độ Mầm Non",
    val avatarEmoji: String = "🐻",
    val avatarUrl: String = "",
    val soundEnabled: Boolean = true,
    val stars: Int = 35,
    val exp: Int = 120,
    val streakDays: Int = 5,
    val lastActiveDate: String = "",
    val weeklyStudyMinutes: Int = 260,
    val updatedAt: Long = System.currentTimeMillis()
)
