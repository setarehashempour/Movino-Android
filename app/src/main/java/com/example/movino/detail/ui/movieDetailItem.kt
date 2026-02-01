package com.example.movino.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.movino.detail.data.Details

@Composable
fun MovieDetailItem(details : Details) {
    Column {
        MoviePoster(details.images[2])
        Spacer(modifier = Modifier.height(10.dp))

        MovieInfo(details)
        Spacer(modifier = Modifier.height(10.dp))

        RatingSection(details)
        Spacer(modifier = Modifier.height(20.dp))

        DescriptionBox(details.plot)
        Spacer(modifier = Modifier.height(20.dp))

        CrewInfo(
            director = details.director,
            writers = details.writer,
            actors = details.actors
        )
    }
}
