package com.example.movino.detail.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.movino.R

@Composable
fun DetailHeader(modifier: Modifier = Modifier ,navController: NavController) {
    Row() {
        Icon(
            painter = painterResource(R.drawable.back_detail),
            contentDescription = null,
            modifier= Modifier.size(width = 13.dp, height = 22.dp)
                .clickable{
                    navController.popBackStack()
                }
        )
        Text(
            text = stringResource(R.string.home_hello),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f),

            )
    }
}