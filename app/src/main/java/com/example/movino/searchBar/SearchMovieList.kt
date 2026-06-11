package com.example.movino.searchBar


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.movino.home.data.movieList.Movies
import com.example.movino.home.ui.MovieItem
import kotlinx.coroutines.delay

@Composable
fun SearchMovieList(
    movies: List<Movies>,
    navController: NavController,
    onLoadMore: () -> Unit,
    isPaginating: Boolean
) {
    val lazyListState = rememberLazyListState()
    var hasTriggeredLoadMore by remember { mutableStateOf(false) }

    LaunchedEffect(lazyListState) {
        snapshotFlow { lazyListState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
            .collect { lastVisibleIndex ->
                if (lastVisibleIndex == movies.size - 1 && !isPaginating && !hasTriggeredLoadMore) {
                    onLoadMore()
                    delay(1000)
                }
            }
    }

    LazyColumn(state = lazyListState) {
        items(
            items = movies.distinctBy { it.id },
            key = { movie -> movie.id }
        ) { movie ->
            MovieItem(
                movie = movie,
                navController = navController
            )
            Spacer(modifier = Modifier.height(5.dp))
        }

        if (isPaginating) {
            item(key = "loading") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}

