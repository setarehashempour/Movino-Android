package com.example.movino.Home.UI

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.movino.Home.Data.MovieList.Movies
import com.example.movino.Home.Data.MovieViewModel
import com.example.movino.Home.Home.Data.ApiState
import com.example.movino.R
import com.example.movino.listGen


@Composable
fun MainHomeScreen(navController: NavController, modifier: Modifier = Modifier,moviesViewModel : MovieViewModel = viewModel()) {
    val movieState by moviesViewModel.state.collectAsStateWithLifecycle()

    Column(
        verticalArrangement = Arrangement.Top,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 20.dp)
    ) {
        HomeHeader( navController = navController)

        Spacer(modifier = Modifier.height(20.dp))
        when (val s = movieState) {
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

            is ApiState.Success<*> -> {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = stringResource(R.string.genre_home),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                GenreChipsRow(listGen, s.data as List<Movies>)
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = stringResource(R.string.movie_home),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(10.dp))
                TrendingMoviesRow(movies = s.data as List<Movies>)
                Spacer(modifier = Modifier.height(20.dp))
                MovieList(movies = s.data, navController = navController)
            }
        }
    }
}
