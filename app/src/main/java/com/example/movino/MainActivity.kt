package com.example.movino

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.movino.homeUI.MainHomeScreen
import com.example.movino.ui.theme.MovinoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MovinoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainHomeScreen(navController = NavController, modifier = Modifier)
                }
            }
        }
    }
}

