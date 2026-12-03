# LittleSpark 🌟 — App Học Tập Thông Minh Cho Trẻ Em (Toán & Tiếng Anh)

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-2.1.10-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-Material3-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-Auth_%26_Firestore-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)

**LittleSpark** là ứng dụng giáo dục mầm non & tiểu học chất lượng cao viết bằng **Kotlin + Jetpack Compose**, kết hợp đồ họa 3D Tactile vui nhộn, âm thanh sống động, hệ thống điểm thưởng Sao/EXP/Streak liên tục và đồng bộ dữ liệu đám mây **Firebase**.

---

## 🚀 Tính Năng Nổi Bật

### 1. 🧮 Module Toán Học (Pre-Maths)
- **Đầy đủ các chủ đề:** Đếm số, Phép cộng, Phép trừ, Phép nhân, Phép chia và Bảng cửu chương.
- **Thử thách 5 phút & Quick Quiz:** Thẻ học tương tác 3D sinh động, tự động cộng sao thưởng (+15 ⭐) và điểm kinh nghiệm (+30 EXP) ngay khi hoàn thành.

### 2. 🔤 Module Tiếng Anh (English Hub — 4 Chế Độ 3D Độc Lập)
- **Danh sách chủ đề (Topics):** Alphabet, Phonics, Animals, Colors, Fruits, Greetings...
- **Chi tiết bài học 3D (`EnglishLessonDetailScreen`):** Lật thẻ từ vựng minh họa, nghe phát âm Tiếng Anh và thử thách câu hỏi ngắn.
- **Lật thẻ từ vựng (Flashcards):** 50 thẻ từ vựng với minh họa emoji rực rỡ và phát âm chuẩn.
- **Đoán hình vui nhộn (Picture Quiz):** 50 câu hỏi trắc nghiệm hình ảnh trực quan.
- **Ghép chữ & Tìm từ (Word Match):** 50 cặp từ vựng Tiếng Anh – Tiếng Việt ghép đôi tương tác theo từng lượt 5 cặp.

### 3. 🗣️ Phát Âm Tiếng Anh Chuẩn Native (TextToSpeech)
- Tích hợp **Native TextToSpeech (`Locale.US`)** với tốc độ đọc `0.85f` chuẩn trẻ em.
- Hiệu ứng âm thanh phản hồi (Success / Fail) được tinh chỉnh riêng cho chế độ Game & Quiz.

### 4. 👤 Quản Lý Tài Khoản & Bộ 20 Avatar Mặc Định
- **Profile Card hiện đại:** Hiển thị tên bé, email phụ huynh, số sao và chuỗi ngày streak.
- **Biểu tượng cây bút góc Avatar:** Bấm vào khung avatar hoặc nút cây bút để chọn 1 trong **20 mẫu Avatar 3D mặc định** phong cách động vật/thiên nhiên/đồ chơi.
- **3 Hộp thoại tương tác:**
  1. *Tổng quan tiến độ & Thành tích:* Xem sao, EXP, streak, thời gian học và nút **🔄 Làm mới / Đồng bộ** đám mây.
  2. *Tùy chọn học tập:* Tùy chỉnh tốc độ đọc, hiển thị gợi ý Tiếng Việt và bật/tắt âm thanh.
  3. *Đặt lại tiến độ:* Xác nhận xóa sạch tiến độ về 0 đồng bộ lên server.

### 5. 🏆 Kho Huy Hiệu (20 Badges Collection)
- Bộ **20 huy hiệu độc đáo** tự động kiểm tra điều kiện và mở khóa real-time theo tiến độ học tập (First Step, 7-Day Streak, Math Star, Bookworm, Alphabet Pro, Champion, Spark King...).

### 6. ☁️ Đồng Bộ Phiên Đăng Nhập & Firebase Firestore
- Tích hợp **Firebase Auth** (Email/Password & Google Sign-In) + **Cloud Firestore** (`users/{uid}`).
- **Bảo toàn dữ liệu 100%:** Thuật toán gộp thông minh (`maxOf`) bảo vệ tiến độ học tập của bé không bị về 0 khi đăng nhập lại.

---

## 🛠️ Cấu Trúc Dự Án (Architecture)

```text
com.example.littlespark/
├── data/
│   └── LittleSparkRepository.kt          # Repository trung tâm quản lý StateFlow & UI Route
├── model/
│   ├── AppModels.kt                       # AppUiState, AppRoute, AwardBadgeItem
│   ├── UserProfile.kt                     # Data model thông tin người dùng
│   ├── EnglishSampleData.kt              # Kho 50 từ vựng, 50 quiz, 50 matching pairs
│   └── PreMathModels.kt                   # Câu hỏi và chủ đề Pre-Maths
├── repository/
│   ├── AuthSessionRepository.kt           # Firebase Auth + SharedPreferences local session
│   └── UserStatsRepository.kt             # Quản lý Real-time Streak (yyyyMMdd) & Firestore sync
├── ui/
│   ├── components/                        # KiddoBottomNavBar, StudyTimeTracker, SoundController
│   ├── navigation/                        # KiddoPathRootApp (Điều hướng ứng dụng)
│   ├── screens/                           # Màn hình Onboarding, Login, SignUp, Home, PreMaths,
│   │                                        EnglishTabContent, EnglishLessonDetail, Awards, Account
│   └── theme/                             # Color, Type, Theme
└── viewmodel/
    └── MainViewModel.kt                   # ViewModel chính xử lý dữ liệu và hành động
```

---

## 🧪 Kiểm Thử Tự Động (Automated Testing)

Dự án đi kèm trọn bộ Unit Test và Compose UI Test:
- **`DataIntegrityTest.kt`**: Kiểm tra quy mô 50 từ vựng, 50 cặp matching, 50 quiz câu hỏi, 20 avatar và đáp án chính xác.
- **`AuthSessionTest.kt`**: Kiểm tra trạng thái khởi tạo `AppUiState` và `UserProfile`.
- **`LittleSparkComposeUiTest.kt`**: Kiểm thử giao diện Jetpack Compose trên thiết bị/emulator.

---

## ⚙️ Hướng Dẫn Build & Chạy Dự Án

### 1. Yêu cầu môi trường
- Android Studio Ladybug hoặc mới hơn.
- JDK 17 / 21 / 25.
- Android SDK 35 (`minSdk 24`).

### 2. Biên dịch & Chạy Test
```bash
# Biểu diễn kiểm thử tự động (Unit Tests)
./gradlew testDebugUnitTest

# Biên dịch tạo bản APK Debug chính thức (LittleSpark-v1.0-debug.apk)
./gradlew assembleDebug
```

File APK đầu ra nằm tại: `app/build/outputs/apk/debug/LittleSpark-v1.0-debug.apk`

---

## 📄 Giấy Phép (License)
Dự án phát triển cho mục đích giáo dục cho trẻ em. Bản quyền thuộc về **LittleSpark Team**.
