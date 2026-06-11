package com.example.movino.home.ui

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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.movino.R
import com.example.movino.error.ErrorType
import com.example.movino.error.SnackbarManager
import com.example.movino.home.data.ApiState
import com.example.movino.home.data.MovieViewModel
import kotlinx.coroutines.delay


@Composable
fun MainHomeScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    snackbarManager: SnackbarManager
) {
    val moviesViewModel: MovieViewModel = viewModel()
    val movieState by moviesViewModel.state.collectAsStateWithLifecycle()
    val genreState by moviesViewModel.genreState.collectAsStateWithLifecycle()
    var selectedGenreName by rememberSaveable { mutableStateOf<String?>(null) }
    var isLoadingFilter by remember { mutableStateOf(false) }
    val isPaginating by moviesViewModel.isPaginating.collectAsStateWithLifecycle()


    LaunchedEffect(movieState) {
        if (movieState is ApiState.Failure) {
            snackbarManager.showError(
                errorType = ErrorType.CustomError(
                    (movieState as ApiState.Failure).errorMessage
                ),
                retryAction = { moviesViewModel.loadMovies() }
            )
        }
    }

    LaunchedEffect(genreState) {
        if (genreState is ApiState.Failure) {
            snackbarManager.showError(
                errorType = ErrorType.CustomError(
                    (genreState as ApiState.Failure).errorMessage
                ),
                retryAction = { moviesViewModel.loadGenres() }
            )
        }
    }
    LaunchedEffect(selectedGenreName) {
        if (selectedGenreName != null) {
            isLoadingFilter = true
            delay(300)
            isLoadingFilter = false
        }
    }
    val filteredMovies = when (val state = movieState) {
        is ApiState.Success -> {
            if (selectedGenreName == null) {
                state.data
            } else {
                state.data.filter { movie ->
                    movie.genres.any { genre ->
                        genre.equals(selectedGenreName, ignoreCase = true)
                    }
                }
            }
        }

        else -> emptyList()
    }
    Column(
        verticalArrangement = Arrangement.Top,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 20.dp)
    ) {
        HomeHeader(navController = navController)

        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = stringResource(R.string.genre_home),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(modifier = Modifier.height(10.dp))
        when (val g = genreState) {
            is ApiState.Loading -> {}
            is ApiState.Failure -> {}

            is ApiState.Success -> GenreChipsRow(
                g.data, selectedGenreName = selectedGenreName,
                onSelected = { genreId -> selectedGenreName = genreId })

        }

        Spacer(modifier = Modifier.height(10.dp))

        when (val s = movieState) {
            is ApiState.Loading -> {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(top = 300.dp)
                    ,
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,

                    ) {
                    CircularProgressIndicator()
                }
            }

            is ApiState.Failure -> {
            }

            is ApiState.Success -> {
                Text(
                    text = stringResource(R.string.movie_home),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
               // Spacer(modifier = Modifier.height(10.dp))
                //TrendingMoviesRow(movies = s.data)

                if (isLoadingFilter) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator()
                    }
                } else {
                    Spacer(modifier = Modifier.height(20.dp))
                    MovieList(
                        movies = filteredMovies,
                        navController = navController,
                        onLoadMore = { moviesViewModel.loadNextPage() },
                        isPaginating = isPaginating
                    )

                }
            }
        }
    }
}
