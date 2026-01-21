package com.example.movino.Home.home.UI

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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.movino.Home.home.Data.data.MovieList.ApiState
import com.example.movino.Home.home.Data.data.MovieList.MovieHolder
import com.example.movino.R
import com.example.movino.listGen


@Composable
fun MainHomeScreen(navController: NavController, modifier: Modifier = Modifier) {
    val holder = remember { MovieHolder() }
    val state by holder.state.collectAsStateWithLifecycle()

    Column(
        verticalArrangement = Arrangement.Top,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 20.dp)
    ) {
        HomeHeader()

        Spacer(modifier = Modifier.height(20.dp))
        when (val s = state) {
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
                    text = s.errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            is ApiState.Success -> {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = stringResource(R.string.genre_home),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                GenreChipsRow(listGen, s.data)
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = stringResource(R.string.movie_home),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(10.dp))
                TrendingMoviesRow(movies = s.data)
                Spacer(modifier = Modifier.height(20.dp))
                MovieList(movies = s.data, navController = navController)
            }
        }
    }
}
