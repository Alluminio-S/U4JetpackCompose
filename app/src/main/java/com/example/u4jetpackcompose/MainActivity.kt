package com.example.u4jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.u4jetpackcompose.navigation.AppNavigation
import com.example.u4jetpackcompose.ui.theme.U4JetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            U4JetpackComposeTheme {
                AppNavigation()
            }
        }
    }
}