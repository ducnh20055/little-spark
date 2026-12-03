package com.example.littlespark

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.littlespark.ui.navigation.KiddoPathRootApp
import com.example.littlespark.ui.theme.LittleSparkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LittleSparkTheme {
                KiddoPathRootApp()
            }
        }
    }
}
