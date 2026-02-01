package com.example.movino

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.movino.Home.UI.MainHomeScreen
import com.example.movino.SearchBar.SearchScreen
import com.example.movino.detail.MainDetailScreen
import com.example.movino.splash.Detail
import com.example.movino.splash.Home
import com.example.movino.splash.Search
import com.example.movino.splash.Splash
import com.example.movino.splash.SplashScreen
import com.example.movino.ui.theme.MovinoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            MovinoTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Splash,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        composable<Splash> {
                            SplashScreen(navController = navController)
                        }

                        composable<Home> {
                            MainHomeScreen(
                                navController = navController,
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                        composable < Detail>{
                            MainDetailScreen(
                                navController = navController,
                            )
                        }
                        composable < Search>{
                            SearchScreen(
                                navController = navController,
                            )
                        }
                    }
                }
            }
        }
    }
}

