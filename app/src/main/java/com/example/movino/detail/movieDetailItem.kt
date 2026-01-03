package com.example.movino.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MovieDetailItem(movie: MovieDetail) {
    Column {
        MoviePoster(movie.imageRes)
        Spacer(modifier = Modifier.height(10.dp))

        MovieInfo(movie)
        Spacer(modifier = Modifier.height(10.dp))

        RatingSection(movie)
        Spacer(modifier = Modifier.height(20.dp))

        DescriptionBox(movie.desc)
        Spacer(modifier = Modifier.height(20.dp))

        CrewInfo(
            director = movie.director,
            writers = movie.writers,
            actors = movie.actors
        )
    }
}
