package com.example.movino.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.movino.R
import com.example.movino.rout.Home
import com.example.movino.ui.theme.MovinoIcon
import com.example.movino.ui.theme.SplashPrimary
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController, modifier: Modifier = Modifier) {
    LaunchedEffect(Unit) {
        delay(1500)
        navController.navigate(Home)
    }
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .background(color = SplashPrimary)
    ) {
        Icon(
            painter = painterResource(R.drawable.splash),
            contentDescription = null,
            modifier = modifier
                .size(80.dp, 95.dp),
            tint = MovinoIcon

        )
    }
}