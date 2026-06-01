package com.example.com.pdm0126.tareapre2nav

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.com.pdm0126.tareapre2nav.navigation.AppNavigation
import com.example.com.pdm0126.tareapre2nav.ui.theme.TareaPre2NavTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TareaPre2NavTheme {
                AppNavigation()
            }
        }
    }
}