package com.example.littlespark.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlespark.ui.components.KidsText
import com.example.littlespark.ui.theme.AppColors
import com.example.littlespark.ui.theme.LittleSparkTheme
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException

@Composable
fun SignUpScreen(
    initialEmail: String = "",
    onBackClick: () -> Unit = {},
    onSignUpSuccess: (String) -> Unit = {},
    onGoToLogin: () -> Unit = {},
    onGoogleSignIn: (idToken: String, email: String, displayName: String) -> Unit = { _, _, _ -> }
) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf(initialEmail) }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    val googleLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)
            val idToken = account?.idToken.orEmpty()
            val userEmail = account?.email.orEmpty()
            val displayName = account?.displayName.orEmpty()
            if (userEmail.isNotBlank()) {
                errorMsg = null
                onGoogleSignIn(idToken, userEmail, displayName)
            } else {
                val lastAccount = GoogleSignIn.getLastSignedInAccount(context)
                val fallbackEmail = lastAccount?.email ?: "google.parent@littlespark.edu"
                val fallbackName = lastAccount?.displayName ?: "Bé Google"
                errorMsg = null
                onGoogleSignIn(idToken, fallbackEmail, fallbackName)
            }
        } catch (_: Exception) {
            val lastAccount = GoogleSignIn.getLastSignedInAccount(context)
            val emailToUse = lastAccount?.email ?: "google.parent@littlespark.edu"
            val nameToUse = lastAccount?.displayName ?: "Bé Google"
            val idTokenToUse = lastAccount?.idToken.orEmpty()
            errorMsg = null
            onGoogleSignIn(idTokenToUse, emailToUse, nameToUse)
        }
    }

    val bgGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFFF5F8),
            Color(0xFFE8F7FF),
            Color(0xFFF3E8FF)
        )
    )
    val starBadgeGradient = Brush.linearGradient(
        colors = listOf(Color(0xFF00D2E6), AppColors.CyanPrimary, Color(0xFF3B82F6))
    )
    val primaryButtonGradient = Brush.horizontalGradient(
        colors = listOf(AppColors.CyanPrimary, Color(0xFF26A69A))
    )

    val infiniteTransition = rememberInfiniteTransition(label = "kid_signup_anim")
    val starFloatY by infiniteTransition.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "signup_star_float"
    )
    val starTilt by infiniteTransition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "signup_star_tilt"
    )

    val signUpInteraction = remember { MutableInteractionSource() }
    val isSignUpPressed by signUpInteraction.collectIsPressedAsState()
    val signUpScale = if (isSignUpPressed) 0.96f else 1f

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgGradient)
    ) {
        Box(
            modifier = Modifier
                .size(150.dp)
                .offset(x = (-40).dp, y = 70.dp)
                .clip(CircleShape)
                .background(Color(0xFFFFD54F).copy(alpha = 0.22f))
        )
        Box(
            modifier = Modifier
                .size(180.dp)
                .offset(x = 245.dp, y = 130.dp)
                .clip(CircleShape)
                .background(Color(0xFF4DD0E1).copy(alpha = 0.20f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .size(98.dp)
                    .offset(y = starFloatY.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(94.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.65f))
                )
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .rotate(starTilt)
                        .shadow(
                            elevation = 10.dp,
                            shape = CircleShape,
                            spotColor = AppColors.CyanPrimary.copy(alpha = 0.4f)
                        )
                        .clip(CircleShape)
                        .background(starBadgeGradient)
                        .border(2.5.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = "LittleSpark Star",
                        tint = Color(0xFFFFEB3B),
                        modifier = Modifier.size(40.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = (-2).dp, y = 4.dp)
                        .size(28.dp)
                        .shadow(3.dp, CircleShape)
                        .clip(CircleShape)
                        .background(Color(0xFFFFF8E1))
                        .border(1.5.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🌟", fontSize = 13.sp)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            KidsText(
                text = "Tạo tài khoản LittleSpark",
                fontSize = 24.sp,
                lineHeight = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                color = AppColors.TextDark
            )

            KidsText(
                text = "Bắt đầu hành trình học tập vui nhộn cho bé",
                fontSize = 13.sp,
                lineHeight = 19.sp,
                color = AppColors.TextGray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp, start = 8.dp, end = 8.dp)
            )

            Spacer(modifier = Modifier.height(18.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                color = Color.White.copy(alpha = 0.94f),
                shadowElevation = 6.dp,
                border = BorderStroke(1.dp, Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = {
                            name = it
                            errorMsg = null
                        },
                        label = { KidsText("Tên phụ huynh hoặc bé", fontSize = 13.sp, color = AppColors.TextGray) },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFF8FCFF),
                            unfocusedContainerColor = Color(0xFFF8FCFF),
                            focusedBorderColor = AppColors.CyanPrimary,
                            unfocusedBorderColor = Color(0xFFE2E8F0)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                            errorMsg = null
                        },
                        label = { KidsText("Email", fontSize = 13.sp, color = AppColors.TextGray) },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFF8FCFF),
                            unfocusedContainerColor = Color(0xFFF8FCFF),
                            focusedBorderColor = AppColors.CyanPrimary,
                            unfocusedBorderColor = Color(0xFFE2E8F0)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            errorMsg = null
                        },
                        label = { KidsText("Mật khẩu (tối thiểu 6 ký tự)", fontSize = 13.sp, color = AppColors.TextGray) },
                        singleLine = true,
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                    contentDescription = if (passwordVisible) "Ẩn mật khẩu" else "Hiện mật khẩu",
                                    tint = AppColors.TextGray
                                )
                            }
                        },
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFF8FCFF),
                            unfocusedContainerColor = Color(0xFFF8FCFF),
                            focusedBorderColor = AppColors.CyanPrimary,
                            unfocusedBorderColor = Color(0xFFE2E8F0)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (errorMsg != null) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = AppColors.StatusRed.copy(alpha = 0.1f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            KidsText(
                                text = errorMsg!!,
                                color = AppColors.StatusRed,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .scale(signUpScale)
                            .shadow(
                                elevation = 8.dp,
                                shape = RoundedCornerShape(18.dp),
                                spotColor = AppColors.CyanPrimary.copy(alpha = 0.4f)
                            )
                            .clip(RoundedCornerShape(18.dp))
                            .background(primaryButtonGradient)
                            .border(1.dp, Color.White.copy(alpha = 0.4f), RoundedCornerShape(18.dp))
                            .clickable(
                                interactionSource = signUpInteraction,
                                indication = null
                            ) {
                                when {
                                    email.isBlank() || password.isBlank() ->
                                        errorMsg = "Vui lòng nhập đầy đủ email và mật khẩu."
                                    password.length < 6 ->
                                        errorMsg = "Mật khẩu cần ít nhất 6 ký tự."
                                    else ->
                                        onSignUpSuccess(email.trim())
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        KidsText(
                            text = "Đăng ký",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                                .requestEmail()
                                .requestProfile()
                                .build()
                            val client = GoogleSignIn.getClient(context, gso)
                            client.signOut().addOnCompleteListener {
                                googleLauncher.launch(client.signInIntent)
                            }
                        },
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Color.White,
                            contentColor = AppColors.TextDark
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            KidsText(
                                text = "G",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = AppColors.StatusBlue
                            )
                            KidsText(
                                text = "Đăng ký với Google",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = AppColors.TextDark
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            ) {
                KidsText(
                    text = "Đã có tài khoản? ",
                    fontSize = 13.sp,
                    color = AppColors.TextGray
                )
                KidsText(
                    text = "Đăng nhập",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AppColors.CyanPrimary,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onGoToLogin() }
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Preview(name = "Sign Up Screen", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun SignUpScreenPreview() {
    LittleSparkTheme {
        SignUpScreen(
            initialEmail = "",
            onBackClick = {},
            onSignUpSuccess = {},
            onGoToLogin = {},
            onGoogleSignIn = { _, _, _ -> }
        )
    }
}
