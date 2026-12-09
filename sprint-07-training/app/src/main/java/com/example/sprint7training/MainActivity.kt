package com.example.sprint7training

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.sprint7training.ui.Sprint7App
import com.example.sprint7training.ui.theme.Sprint7TrainingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Sprint7TrainingTheme {
                Sprint7App()
            }
        }
    }
}
