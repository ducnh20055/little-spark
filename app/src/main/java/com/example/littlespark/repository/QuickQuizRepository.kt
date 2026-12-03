package com.example.littlespark.repository

import com.example.littlespark.model.QuickQuizItem
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class QuickQuizRepository {
    private val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }

    suspend fun getQuickQuizItems(): List<QuickQuizItem> {
        return try {
            val snapshot = firestore.collection("quick_quiz_questions")
                .get()
                .await()
            val list = snapshot.toObjects(QuickQuizItem::class.java)
            if (list.isNotEmpty()) list.sortedBy { it.sortOrder } else defaultQuickQuizItems()
        } catch (_: Exception) {
            defaultQuickQuizItems()
        }
    }

    private fun defaultQuickQuizItems(): List<QuickQuizItem> = listOf(
        QuickQuizItem("qq_1", "animals", "Con vật nào sủa 'Gâu gâu'?", "🐶", listOf("Mèo", "Chó", "Gà", "Vịt"), "Chó", "Chó là loài vật trung thành kêu gâu gâu.", 1, 1),
        QuickQuizItem("qq_2", "animals", "Ai là chúa sơn lâm trong rừng xanh?", "🦁", listOf("Sư tử", "Thỏ", "Khỉ", "Cừu"), "Sư tử", "Sư tử dũng mãnh là chúa sơn lâm.", 1, 2),
        QuickQuizItem("qq_3", "animals", "Con vật nào thích ăn cà rốt và nhảy nhót?", "🐰", listOf("Mèo", "Thỏ", "Chó", "Heo"), "Thỏ", "Thỏ rất thích ăn cà rốt và nhảy tưng tưng.", 1, 3),
        QuickQuizItem("qq_4", "animals", "Con vật nào kêu 'Meo meo' và bắt chuột?", "🐱", listOf("Chó", "Mèo", "Voi", "Hổ"), "Mèo", "Mèo bắt chuột cực giỏi và kêu meo meo.", 1, 4),
        QuickQuizItem("qq_5", "colors", "Quả cà chua chín có màu gì?", "🍅", listOf("Đỏ", "Xanh", "Vàng", "Tím"), "Đỏ", "Cà chua chín mọng có màu đỏ tươi.", 1, 5),
        QuickQuizItem("qq_6", "colors", "Bầu trời trong xanh có màu gì?", "🌤️", listOf("Đỏ", "Xanh dương", "Hồng", "Đen"), "Xanh dương", "Bầu trời cao rộng mang màu xanh dương.", 1, 6),
        QuickQuizItem("qq_7", "colors", "Quả chuối chín ngọt có màu gì?", "🍌", listOf("Vàng", "Đỏ", "Xanh lá", "Cam"), "Vàng", "Chuối chín ngọt lịm có màu vàng óng.", 1, 7),
        QuickQuizItem("qq_8", "colors", "Lá cây tươi tốt thường có màu gì?", "🍃", listOf("Xanh lá", "Đỏ", "Hồng", "Trắng"), "Xanh lá", "Lá cây quang hợp có màu xanh lá.", 1, 8),
        QuickQuizItem("qq_9", "counting", "Đếm xem có mấy quả táo: 🍎🍎🍎", "🍎", listOf("2", "3", "4", "5"), "3", "Có đúng 3 quả táo đỏ.", 1, 9),
        QuickQuizItem("qq_10", "counting", "Số nào lớn hơn số 2 trong các số sau?", "🔢", listOf("1", "2", "3", "0"), "3", "Số 3 lớn hơn số 2.", 1, 10),
        QuickQuizItem("qq_11", "counting", "Có mấy ngôi sao: ⭐⭐⭐⭐", "⭐", listOf("2", "3", "4", "5"), "4", "Tổng cộng có 4 ngôi sao lấp lánh.", 1, 11),
        QuickQuizItem("qq_12", "counting", "Kết quả của 2 + 2 là mấy?", "➕", listOf("2", "3", "4", "5"), "4", "Hai cộng hai bằng bốn.", 1, 12),
        QuickQuizItem("qq_13", "logic", "Vật nào dùng để che mưa che nắng?", "☂️", listOf("Ô (dù)", "Giày", "Ghế", "Bút"), "Ô (dù)", "Chiếc ô giúp chúng ta tránh mưa nắng.", 1, 13),
        QuickQuizItem("qq_14", "logic", "Chúng ta dùng bộ phận nào để nghe âm thanh?", "👂", listOf("Tai", "Mắt", "Miệng", "Tay"), "Tai", "Đôi tai giúp bé lắng nghe âm thanh xung quanh.", 1, 14),
        QuickQuizItem("qq_15", "logic", "Mặt trời mọc vào thời điểm nào trong ngày?", "☀️", listOf("Buổi sáng", "Ban đêm", "Nửa đêm", "Chiều tối"), "Buổi sáng", "Mặt trời chiếu sáng vào buổi sáng sớm.", 1, 15)
    )
}
