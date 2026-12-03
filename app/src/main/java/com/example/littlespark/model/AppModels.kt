package com.example.littlespark.model

import androidx.compose.ui.graphics.Color
import com.example.littlespark.ui.theme.AppColors

data class ChildProfile(
    val name: String,
    val ageGrade: String,
    val email: String,
    val totalStars: Int,
    val streakDays: Int
)

enum class ActivityPeriod {
    DAILY,
    WEEKLY,
    MONTHLY
}

data class ChartSeriesUi(
    val totalHours: String,
    val dateText: String,
    val dataPoints: List<Float>,
    val days: List<String>,
    val selectedDayIndex: Int
)

data class AwardBadgeItem(
    val id: String,
    val emoji: String,
    val title: String,
    val description: String,
    val isUnlocked: Boolean,
    val condition: String,
    val cardBg: Color,
    val bubbleBg: Color,
    val accentColor: Color
)

data class AppUiState(
    val isLoggedIn: Boolean = false,
    val currentUserEmail: String = "",
    val currentChildName: String = "Bé Yêu",
    val currentAgeGroup: String = "4 - 6 tuổi",
    val currentLevelLabel: String = "Cấp độ Mầm Non",
    val starsCount: Int = 0,
    val expCount: Int = 0,
    val streakDays: Int = 0,
    val weeklyStudyMinutes: Int = 0,
    val soundEnabled: Boolean = true,
    val avatarEmoji: String = "🐻",
    val speechRate: Float = 0.85f,
    val showVietnameseHint: Boolean = true,
    val activeRoute: AppRoute = AppRoute.ONBOARDING,
    val selectedBottomTab: Int = 0,
    val activeMathCategory: MathCategory? = null,
    val currentMathQuestions: List<MathQuestion> = emptyList(),
    val currentMathQuestionIndex: Int = 0,
    val selectedMathOption: String? = null,
    val mathScore: Int = 0,
    val mathLessonFinished: Boolean = false,
    val activityPeriod: ActivityPeriod = ActivityPeriod.WEEKLY,
    val activityChartData: Map<ActivityPeriod, ChartSeriesUi> = mapOf(
        ActivityPeriod.DAILY to ChartSeriesUi("0hr 0 min", "3, Feb 2026", listOf(0f, 0f, 0f, 0f, 0f, 0f, 0f, 0f), listOf("09", "10", "11", "12", "13", "14", "15", "16"), 4),
        ActivityPeriod.WEEKLY to ChartSeriesUi("0hr 0 min", "10, Feb 2026", listOf(0f, 0f, 0f, 0f, 0f, 0f, 0f, 0f), listOf("09", "10", "11", "12", "13", "14", "15", "16"), 4),
        ActivityPeriod.MONTHLY to ChartSeriesUi("0hr 0 min", "Tháng 2, 2026", listOf(0f, 0f, 0f, 0f), listOf("W1", "W2", "W3", "W4"), 1)
    ),
    val activityDays: List<String> = listOf("09", "10", "11", "12", "13", "14", "15", "16"),
    val selectedActivityDayIndex: Int = 4,
    val selectedActivityDateText: String = "3, Feb 2026",
    val progressMetrics: List<ProgressItemData> = listOf(
        ProgressItemData("Alphabet", 0, "Normal", AppColors.StatusBlue),
        ProgressItemData("Shapes", 0, "Below", AppColors.StatusYellow),
        ProgressItemData("Rhymes", 0, "Normal", AppColors.StatusGreen),
        ProgressItemData("Stories", 0, "Above", AppColors.StatusRed)
    ),
    val selectedBadgeDetail: AwardBadgeItem? = null,
    val statusBanner: String? = null
) {
    val awardBadges: List<AwardBadgeItem>
        get() = listOf(
            AwardBadgeItem("badge_1", "🌟", "First Step", "Hoàn thành bài học đầu tiên", starsCount > 0, "1 bài học", Color(0xFFFFFBEB), Color(0xFFFEF08A), Color(0xFFD97706)),
            AwardBadgeItem("badge_2", "🔥", "7-Day Streak", "Học liên tục 7 ngày", streakDays >= 7, "7 ngày streak", Color(0xFFFFF7ED), Color(0xFFFED7AA), Color(0xFFEA580C)),
            AwardBadgeItem("badge_3", "🧮", "Math Star", "Trả lời đúng 10 phép tính", starsCount >= 10, "10 câu đúng", Color(0xFFECFEFF), Color(0xFFA5F3FC), Color(0xFF0891B2)),
            AwardBadgeItem("badge_4", "📚", "Bookworm", "Đạt tích lũy 50 EXP", expCount >= 50, "Đạt 50 EXP", Color(0xFFFAF5FF), Color(0xFFE9D5FF), Color(0xFF9333EA)),
            AwardBadgeItem("badge_5", "🔤", "Alphabet Pro", "Hoàn thành chủ đề Alphabet", starsCount >= 15, "15 sao", Color(0xFFEFF6FF), Color(0xFFBFDBFE), Color(0xFF1D4ED8)),
            AwardBadgeItem("badge_6", "🗣️", "Phonics Master", "Chinh phục âm phonic", starsCount >= 20, "20 sao", Color(0xFFF0FDF4), Color(0xFFBBF7D0), Color(0xFF15803D)),
            AwardBadgeItem("badge_7", "🐶", "Animal Friend", "Khám phá chủ đề Động vật", starsCount >= 25, "25 sao", Color(0xFFFEF2F2), Color(0xFFFECDD3), Color(0xFFB91C1C)),
            AwardBadgeItem("badge_8", "🎨", "Color Artist", "Học thuộc màu sắc rực rỡ", starsCount >= 30, "30 sao", Color(0xFFFDF4FF), Color(0xFFF5D0FE), Color(0xFFA21CAF)),
            AwardBadgeItem("badge_9", "🍎", "Fruit Lover", "Sưu tầm tên các loại trái cây", starsCount >= 35, "35 sao", Color(0xFFFFF1F2), Color(0xFFFECDD3), Color(0xFFE11D48)),
            AwardBadgeItem("badge_10", "👋", "Polite Kid", "Học câu chào hỏi Greetings", starsCount >= 40, "40 sao", Color(0xFFFEFCE8), Color(0xFFFEF08A), Color(0xFFCA8A04)),
            AwardBadgeItem("badge_11", "⭐", "Rising Star", "Đạt mốc 50 sao thưởng", starsCount >= 50, "50 sao", Color(0xFFFFFBEB), Color(0xFFFEF08A), Color(0xFFB45309)),
            AwardBadgeItem("badge_12", "🌟", "Super Star", "Đạt mốc 100 sao thưởng", starsCount >= 100, "100 sao", Color(0xFFFEFCE8), Color(0xFFFDE047), Color(0xFFA16207)),
            AwardBadgeItem("badge_13", "🚀", "Fast Learner", "Hoàn thành nhiều bài học", expCount >= 30, "Đạt 30 EXP", Color(0xFFF5F3FF), Color(0xFFDDD6FE), Color(0xFF6D28D9)),
            AwardBadgeItem("badge_14", "⏰", "Study Time", "Học tập chăm chỉ 1 giờ", weeklyStudyMinutes >= 60, "60 phút học", Color(0xFFECFDF5), Color(0xFFA7F3D0), Color(0xFF047857)),
            AwardBadgeItem("badge_15", "🏆", "Champion", "Đạt tích lũy 200 EXP", expCount >= 200, "Đạt 200 EXP", Color(0xFFFFFBEB), Color(0xFFFDE047), Color(0xFFCA8A04)),
            AwardBadgeItem("badge_16", "🔥", "14-Day Streak", "Chuỗi 14 ngày học liên tục", streakDays >= 14, "14 ngày streak", Color(0xFFFFF7ED), Color(0xFFFFEDD5), Color(0xFFC2410C)),
            AwardBadgeItem("badge_17", "🎯", "Quiz Master", "Hoàn thành thử thách Đoán hình", starsCount >= 45, "45 sao", Color(0xFFFDF2F8), Color(0xFFFBCFE8), Color(0xFFDB2777)),
            AwardBadgeItem("badge_18", "🧩", "Word Matcher", "Hoàn thành trò chơi Ghép chữ", starsCount >= 60, "60 sao", Color(0xFFF0FDF4), Color(0xFFD1FAE5), Color(0xFF0D9488)),
            AwardBadgeItem("badge_19", "📖", "Story Reader", "Đọc xong truyện kể Tiếng Anh", expCount >= 80, "Đạt 80 EXP", Color(0xFFF8FAFC), Color(0xFFE2E8F0), Color(0xFF475569)),
            AwardBadgeItem("badge_20", "👑", "Spark King", "Vua thông thái toàn diện", starsCount >= 150 && streakDays >= 7, "150 sao & 7d streak", Color(0xFFFFFAEB), Color(0xFFFEF08A), Color(0xFFB45309))
        )
}

data class MathCategory(
    val title: String,
    val bgColor: Color,
    val formulaPreview: String,
    val badgeEmoji: String
)

data class ProgressItemData(
    val title: String,
    val progress: Int,
    val status: String,
    val color: Color
)

enum class AppRoute {
    ONBOARDING,
    LOGIN,
    SIGN_UP,
    MAIN_TABS,
    MATH_LESSON_DETAIL,
    QUICK_QUIZ,
    LISTEN_AND_STORY
}

data class MathQuestion(
    val prompt: String,
    val options: List<String>,
    val correctAnswer: String
)

fun sampleQuestionsFor(category: MathCategory): List<MathQuestion> = when (category.title) {
    "Tables" -> listOf(
        MathQuestion("2 × 3 bằng bao nhiêu?", listOf("4", "6", "8", "9"), "6"),
        MathQuestion("2 × 5 bằng bao nhiêu?", listOf("8", "10", "12", "15"), "10"),
        MathQuestion("3 × 3 bằng bao nhiêu?", listOf("6", "7", "9", "12"), "9")
    )
    "Numbers" -> listOf(
        MathQuestion("Số nào đứng ngay sau số 7?", listOf("6", "8", "9", "10"), "8"),
        MathQuestion("Số nào lớn nhất?", listOf("3", "9", "5", "7"), "9"),
        MathQuestion("Số nào đứng trước số 5?", listOf("3", "4", "6", "7"), "4")
    )
    "Addition" -> listOf(
        MathQuestion("1 + 1 bằng mấy?", listOf("1", "2", "3", "4"), "2"),
        MathQuestion("4 + 3 bằng mấy?", listOf("6", "7", "8", "9"), "7"),
        MathQuestion("2 + 5 bằng mấy?", listOf("5", "6", "7", "8"), "7")
    )
    "Subtraction" -> listOf(
        MathQuestion("6 - 4 bằng mấy?", listOf("1", "2", "3", "4"), "2"),
        MathQuestion("9 - 5 bằng mấy?", listOf("3", "4", "5", "6"), "4"),
        MathQuestion("8 - 3 bằng mấy?", listOf("4", "5", "6", "7"), "5")
    )
    "Multiplication" -> listOf(
        MathQuestion("2 × 4 bằng mấy?", listOf("6", "8", "10", "12"), "8"),
        MathQuestion("3 × 3 bằng mấy?", listOf("6", "8", "9", "12"), "9"),
        MathQuestion("4 × 2 bằng mấy?", listOf("6", "8", "10", "12"), "8")
    )
    else -> listOf(
        MathQuestion("6 ÷ 2 bằng mấy?", listOf("2", "3", "4", "6"), "3"),
        MathQuestion("8 ÷ 4 bằng mấy?", listOf("1", "2", "3", "4"), "2"),
        MathQuestion("9 ÷ 3 bằng mấy?", listOf("2", "3", "4", "5"), "3")
    )
}
