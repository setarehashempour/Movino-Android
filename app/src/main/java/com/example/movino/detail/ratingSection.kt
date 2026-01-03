package com.example.movino.detail

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.movino.R

@Composable
fun RatingSection(movie: MovieDetail) {
    Row {
        RatingBox(
            icon = R.drawable.imdb_i,
            value = movie.imdb
        )
        Spacer(modifier = Modifier.width(10.dp))
        RatingBox(
            icon = R.drawable.m_s,
            value = movie.rate
        )
    }
}
