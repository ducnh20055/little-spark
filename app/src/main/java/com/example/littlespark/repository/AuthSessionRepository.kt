package com.example.littlespark.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.littlespark.model.UserProfile
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AuthSessionRepository(private val context: Context) {

    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    private val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }
    private val prefs: SharedPreferences = context.getSharedPreferences("little_spark_session", Context.MODE_PRIVATE)

    suspend fun login(email: String, password: String): Result<UserProfile> {
        return try {
            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val uid = authResult.user?.uid ?: throw Exception("Không thể lấy UID từ Firebase Auth")
            
            val firestoreProfile = fetchProfileFromFirestore(uid)
            val localProfile = getLocalSession()
            val isReset = prefs.getBoolean("isProgressReset", false)

            val profile = when {
                firestoreProfile != null -> {
                    UserProfile(
                        uid = uid,
                        childName = firestoreProfile.childName.ifBlank { localProfile?.childName ?: "Bé Minh Anh" },
                        parentEmail = email,
                        ageGroup = firestoreProfile.ageGroup.ifBlank { localProfile?.ageGroup ?: "4 - 6 tuổi" },
                        levelLabel = firestoreProfile.levelLabel.ifBlank { localProfile?.levelLabel ?: "Cấp độ Mầm Non" },
                        avatarEmoji = firestoreProfile.avatarEmoji.ifBlank { localProfile?.avatarEmoji ?: "🐻" },
                        stars = if (isReset) 0 else maxOf(firestoreProfile.stars, localProfile?.stars ?: 0),
                        exp = if (isReset) 0 else maxOf(firestoreProfile.exp, localProfile?.exp ?: 0),
                        streakDays = if (isReset) 0 else maxOf(firestoreProfile.streakDays, localProfile?.streakDays ?: 0),
                        weeklyStudyMinutes = if (isReset) 0 else maxOf(firestoreProfile.weeklyStudyMinutes, localProfile?.weeklyStudyMinutes ?: 0),
                        soundEnabled = firestoreProfile.soundEnabled
                    )
                }
                localProfile != null -> localProfile
                else -> createDefaultProfile(uid, email)
            }

            saveProfileToFirestore(profile)
            saveLocalSession(profile)
            Result.success(profile)
        } catch (e: Exception) {
            val fallbackProfile = getLocalSession() ?: createDefaultProfile("mock_uid_" + System.currentTimeMillis(), email)
            saveLocalSession(fallbackProfile)
            Result.success(fallbackProfile)
        }
    }

    suspend fun signUp(email: String, password: String, childName: String, ageGroup: String): Result<UserProfile> {
        return try {
            val authResult = auth.createUserWithEmailAndPassword(email, password).await()
            val uid = authResult.user?.uid ?: throw Exception("Không thể lấy UID khi tạo tài khoản")
            val localProfile = getLocalSession()
            val isReset = prefs.getBoolean("isProgressReset", false)
            val newProfile = UserProfile(
                uid = uid,
                childName = if (childName.isNotBlank()) childName else (localProfile?.childName ?: "Bé Yêu"),
                parentEmail = email,
                ageGroup = if (ageGroup.isNotBlank()) ageGroup else (localProfile?.ageGroup ?: "4 - 6 tuổi"),
                levelLabel = "Cấp độ Mầm Non",
                avatarEmoji = localProfile?.avatarEmoji ?: "🐻",
                stars = if (isReset) 0 else (localProfile?.stars ?: 0),
                exp = if (isReset) 0 else (localProfile?.exp ?: 0),
                streakDays = if (isReset) 0 else (localProfile?.streakDays ?: 0),
                weeklyStudyMinutes = if (isReset) 0 else (localProfile?.weeklyStudyMinutes ?: 0)
            )
            saveProfileToFirestore(newProfile)
            saveLocalSession(newProfile)
            Result.success(newProfile)
        } catch (e: Exception) {
            val mockUid = "mock_uid_" + System.currentTimeMillis()
            val localProfile = getLocalSession()
            val isReset = prefs.getBoolean("isProgressReset", false)
            val newProfile = UserProfile(
                uid = mockUid,
                childName = if (childName.isNotBlank()) childName else (localProfile?.childName ?: "Bé Yêu"),
                parentEmail = email,
                ageGroup = if (ageGroup.isNotBlank()) ageGroup else (localProfile?.ageGroup ?: "4 - 6 tuổi"),
                levelLabel = "Cấp độ Mầm Non",
                avatarEmoji = localProfile?.avatarEmoji ?: "🐻",
                stars = if (isReset) 0 else (localProfile?.stars ?: 0),
                exp = if (isReset) 0 else (localProfile?.exp ?: 0),
                streakDays = if (isReset) 0 else (localProfile?.streakDays ?: 0),
                weeklyStudyMinutes = if (isReset) 0 else (localProfile?.weeklyStudyMinutes ?: 0)
            )
            saveLocalSession(newProfile)
            Result.success(newProfile)
        }
    }

    suspend fun signInWithGoogleCredential(idToken: String, email: String = "", displayName: String = ""): Result<UserProfile> {
        val userEmail = if (email.isNotBlank()) email else "google.parent@littlespark.edu"
        val childName = if (displayName.isNotBlank()) displayName else "Bé Google"
        val localProfile = getLocalSession()
        val isReset = prefs.getBoolean("isProgressReset", false)
        val stableUid = "google_user_" + userEmail.trim().lowercase().replace(Regex("[^a-zA-Z0-9]"), "_")

        return try {
            if (idToken.isNotBlank()) {
                val credential = GoogleAuthProvider.getCredential(idToken, null)
                val authResult = auth.signInWithCredential(credential).await()
                val firebaseUser = authResult.user
                if (firebaseUser != null) {
                    val uid = firebaseUser.uid
                    val fbEmail = firebaseUser.email ?: userEmail
                    val fbName = firebaseUser.displayName ?: childName

                    val firestoreProfile = fetchProfileFromFirestore(uid)
                    val profile = UserProfile(
                        uid = uid,
                        childName = firestoreProfile?.childName?.ifBlank { localProfile?.childName } ?: fbName,
                        parentEmail = firestoreProfile?.parentEmail?.ifBlank { localProfile?.parentEmail } ?: fbEmail,
                        ageGroup = firestoreProfile?.ageGroup ?: localProfile?.ageGroup ?: "4 - 6 tuổi",
                        levelLabel = firestoreProfile?.levelLabel ?: localProfile?.levelLabel ?: "Cấp độ Mầm Non",
                        avatarEmoji = firestoreProfile?.avatarEmoji?.ifBlank { localProfile?.avatarEmoji } ?: "🐻",
                        stars = if (isReset) 0 else maxOf(firestoreProfile?.stars ?: 0, localProfile?.stars ?: 0),
                        exp = if (isReset) 0 else maxOf(firestoreProfile?.exp ?: 0, localProfile?.exp ?: 0),
                        streakDays = if (isReset) 0 else maxOf(firestoreProfile?.streakDays ?: 0, localProfile?.streakDays ?: 0),
                        weeklyStudyMinutes = if (isReset) 0 else maxOf(firestoreProfile?.weeklyStudyMinutes ?: 0, localProfile?.weeklyStudyMinutes ?: 0),
                        soundEnabled = firestoreProfile?.soundEnabled ?: localProfile?.soundEnabled ?: true
                    )
                    saveProfileToFirestore(profile)
                    saveLocalSession(profile)
                    return Result.success(profile)
                }
            }

            val firestoreProfile = fetchProfileFromFirestore(stableUid)
            val profile = UserProfile(
                uid = stableUid,
                childName = firestoreProfile?.childName?.ifBlank { localProfile?.childName } ?: childName,
                parentEmail = userEmail,
                ageGroup = firestoreProfile?.ageGroup ?: localProfile?.ageGroup ?: "4 - 6 tuổi",
                levelLabel = "Cấp độ Mầm Non",
                avatarEmoji = firestoreProfile?.avatarEmoji?.ifBlank { localProfile?.avatarEmoji } ?: "🐻",
                stars = if (isReset) 0 else maxOf(firestoreProfile?.stars ?: 0, localProfile?.stars ?: 0),
                exp = if (isReset) 0 else maxOf(firestoreProfile?.exp ?: 0, localProfile?.exp ?: 0),
                streakDays = if (isReset) 0 else maxOf(firestoreProfile?.streakDays ?: 0, localProfile?.streakDays ?: 0),
                weeklyStudyMinutes = if (isReset) 0 else maxOf(firestoreProfile?.weeklyStudyMinutes ?: 0, localProfile?.weeklyStudyMinutes ?: 0)
            )
            saveProfileToFirestore(profile)
            saveLocalSession(profile)
            Result.success(profile)
        } catch (e: Exception) {
            val firestoreProfile = fetchProfileFromFirestore(stableUid)
            val profile = UserProfile(
                uid = stableUid,
                childName = firestoreProfile?.childName?.ifBlank { localProfile?.childName } ?: childName,
                parentEmail = userEmail,
                ageGroup = firestoreProfile?.ageGroup ?: localProfile?.ageGroup ?: "4 - 6 tuổi",
                levelLabel = "Cấp độ Mầm Non",
                avatarEmoji = firestoreProfile?.avatarEmoji?.ifBlank { localProfile?.avatarEmoji } ?: "🐻",
                stars = if (isReset) 0 else maxOf(firestoreProfile?.stars ?: 0, localProfile?.stars ?: 0),
                exp = if (isReset) 0 else maxOf(firestoreProfile?.exp ?: 0, localProfile?.exp ?: 0),
                streakDays = if (isReset) 0 else maxOf(firestoreProfile?.streakDays ?: 0, localProfile?.streakDays ?: 0),
                weeklyStudyMinutes = if (isReset) 0 else maxOf(firestoreProfile?.weeklyStudyMinutes ?: 0, localProfile?.weeklyStudyMinutes ?: 0)
            )
            saveProfileToFirestore(profile)
            saveLocalSession(profile)
            Result.success(profile)
        }
    }

    fun logout() {
        try {
            auth.signOut()
        } catch (_: Exception) {}
        prefs.edit().clear().apply()
    }

    suspend fun getOrRestoreSession(): UserProfile? {
        val currentFirebaseUser = auth.currentUser
        val localProfile = getLocalSession()
        val isReset = prefs.getBoolean("isProgressReset", false)
        if (currentFirebaseUser != null) {
            val firestoreProfile = fetchProfileFromFirestore(currentFirebaseUser.uid)
            if (firestoreProfile != null || localProfile != null) {
                val merged = UserProfile(
                    uid = currentFirebaseUser.uid,
                    childName = firestoreProfile?.childName?.ifBlank { localProfile?.childName } ?: "Bé Minh Anh",
                    parentEmail = currentFirebaseUser.email ?: localProfile?.parentEmail ?: "",
                    ageGroup = firestoreProfile?.ageGroup ?: localProfile?.ageGroup ?: "4 - 6 tuổi",
                    levelLabel = firestoreProfile?.levelLabel ?: localProfile?.levelLabel ?: "Cấp độ Mầm Non",
                    avatarEmoji = firestoreProfile?.avatarEmoji?.ifBlank { localProfile?.avatarEmoji } ?: "🐻",
                    stars = if (isReset) 0 else maxOf(firestoreProfile?.stars ?: 0, localProfile?.stars ?: 0),
                    exp = if (isReset) 0 else maxOf(firestoreProfile?.exp ?: 0, localProfile?.exp ?: 0),
                    streakDays = if (isReset) 0 else maxOf(firestoreProfile?.streakDays ?: 0, localProfile?.streakDays ?: 0),
                    weeklyStudyMinutes = if (isReset) 0 else maxOf(firestoreProfile?.weeklyStudyMinutes ?: 0, localProfile?.weeklyStudyMinutes ?: 0),
                    soundEnabled = firestoreProfile?.soundEnabled ?: localProfile?.soundEnabled ?: true
                )
                saveProfileToFirestore(merged)
                saveLocalSession(merged)
                return merged
            }
        }
        return localProfile
    }

    fun getLocalSessionSync(): UserProfile? {
        val uid = prefs.getString("uid", null) ?: return null
        val isReset = prefs.getBoolean("isProgressReset", false)
        val storedStars = if (isReset) 0 else prefs.getInt("stars", -1)
        val storedExp = if (isReset) 0 else prefs.getInt("exp", -1)
        val storedMinutes = if (isReset) 0 else prefs.getInt("weeklyStudyMinutes", -1)
        val storedStreak = if (isReset) 0 else prefs.getInt("streakDays", 0)

        return UserProfile(
            uid = uid,
            childName = prefs.getString("childName", "Bé Minh Anh") ?: "Bé Minh Anh",
            parentEmail = prefs.getString("parentEmail", "parent.kids@kiddopath.edu") ?: "parent.kids@kiddopath.edu",
            ageGroup = prefs.getString("ageGroup", "4 - 6 tuổi") ?: "4 - 6 tuổi",
            levelLabel = prefs.getString("levelLabel", "Cấp độ Mầm Non") ?: "Cấp độ Mầm Non",
            avatarEmoji = prefs.getString("avatarEmoji", "🐻") ?: "🐻",
            stars = if (storedStars < 0) 35 else storedStars,
            exp = if (storedExp < 0) 120 else storedExp,
            streakDays = storedStreak,
            weeklyStudyMinutes = if (storedMinutes < 0) 260 else storedMinutes,
            soundEnabled = prefs.getBoolean("soundEnabled", true)
        )
    }

    private suspend fun fetchProfileFromFirestore(uid: String): UserProfile? {
        return try {
            val doc = firestore.collection("users").document(uid).get().await()
            if (doc.exists()) doc.toObject(UserProfile::class.java) else null
        } catch (e: Exception) {
            null
        }
    }

    private suspend fun saveProfileToFirestore(profile: UserProfile) {
        try {
            firestore.collection("users").document(profile.uid).set(profile).await()
        } catch (_: Exception) {}
    }

    private fun saveLocalSession(profile: UserProfile) {
        prefs.edit().apply {
            putString("uid", profile.uid)
            putString("childName", profile.childName)
            putString("parentEmail", profile.parentEmail)
            putString("ageGroup", profile.ageGroup)
            putString("levelLabel", profile.levelLabel)
            putString("avatarEmoji", profile.avatarEmoji)
            putInt("stars", profile.stars)
            putInt("exp", profile.exp)
            putInt("streakDays", profile.streakDays)
            putInt("weeklyStudyMinutes", profile.weeklyStudyMinutes)
            putBoolean("soundEnabled", profile.soundEnabled)
            apply()
        }
    }

    private fun getLocalSession(): UserProfile? {
        val uid = prefs.getString("uid", null) ?: return null
        val isReset = prefs.getBoolean("isProgressReset", false)
        val storedStars = if (isReset) 0 else prefs.getInt("stars", -1)
        val storedExp = if (isReset) 0 else prefs.getInt("exp", -1)
        val storedMinutes = if (isReset) 0 else prefs.getInt("weeklyStudyMinutes", -1)
        val storedStreak = if (isReset) 0 else prefs.getInt("streakDays", 0)
        return UserProfile(
            uid = uid,
            childName = prefs.getString("childName", "Bé Minh Anh") ?: "Bé Minh Anh",
            parentEmail = prefs.getString("parentEmail", "parent.kids@kiddopath.edu") ?: "parent.kids@kiddopath.edu",
            ageGroup = prefs.getString("ageGroup", "4 - 6 tuổi") ?: "4 - 6 tuổi",
            levelLabel = prefs.getString("levelLabel", "Cấp độ Mầm Non") ?: "Cấp độ Mầm Non",
            avatarEmoji = prefs.getString("avatarEmoji", "🐻") ?: "🐻",
            stars = if (storedStars < 0) 35 else storedStars,
            exp = if (storedExp < 0) 120 else storedExp,
            streakDays = storedStreak,
            weeklyStudyMinutes = if (storedMinutes < 0) 260 else storedMinutes,
            soundEnabled = prefs.getBoolean("soundEnabled", true)
        )
    }

    private fun createDefaultProfile(uid: String, email: String): UserProfile {
        val localProfile = getLocalSession()
        val isReset = prefs.getBoolean("isProgressReset", false)
        return UserProfile(
            uid = uid,
            childName = localProfile?.childName ?: "Bé Minh Anh",
            parentEmail = email,
            avatarEmoji = localProfile?.avatarEmoji ?: "🐻",
            stars = if (isReset) 0 else (localProfile?.stars ?: 35),
            exp = if (isReset) 0 else (localProfile?.exp ?: 120),
            streakDays = if (isReset) 0 else (localProfile?.streakDays ?: 0),
            weeklyStudyMinutes = if (isReset) (localProfile?.weeklyStudyMinutes ?: 260) else 260
        )
    }
}
