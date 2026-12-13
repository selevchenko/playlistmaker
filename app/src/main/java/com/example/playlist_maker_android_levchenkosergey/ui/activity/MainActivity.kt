package com.example.playlist_maker_android_levchenkosergey.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import com.example.playlist_maker_android_levchenkosergey.ui.navigation.PlaylistHost
import com.example.playlist_maker_android_levchenkosergey.ui.theme.Typography
import com.google.gson.Gson

/**
 * Единственная Activity приложения.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(typography = Typography) {
                PlaylistHost(
                    navController = rememberNavController(),
                    gson = remember { Gson() }
                )
            }
        }
    }
}
