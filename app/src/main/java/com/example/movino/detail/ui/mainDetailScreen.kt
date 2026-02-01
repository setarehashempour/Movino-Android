package com.example.movino.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.movino.Home.Home.Data.ApiState
import com.example.movino.detail.data.DetailViewModel


@Composable
fun MainDetailScreen(navController: NavController,modifier: Modifier = Modifier,detailViewModel: DetailViewModel = viewModel()) {
    val detailState by detailViewModel.state.collectAsStateWithLifecycle()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(vertical = 35.dp, horizontal = 20.dp)
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DetailHeader( navController = navController)
        Spacer(modifier = Modifier.height(20.dp))

        when (val s =detailState) {
            is ApiState.Loading -> {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is ApiState.Failure -> {
                Text(
                    text = s.errorMessage
                )
            }

            is ApiState.Success -> {
                MovieDetailItem(s.data)
            }
        }

    }
}
