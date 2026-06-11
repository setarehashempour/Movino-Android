package com.example.movino.detail.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.movino.R
import com.example.movino.detail.data.Details

@Composable
fun MovieDetailItem(details: Details) {
    LazyColumn {
        item {
            if (details.images.isNotEmpty()) {
                MoviePoster(details.images[2])
            } else {
                Image(
                    painter = painterResource(R.drawable.no_image),
                    contentDescription = null,
                    modifier = Modifier
                        .size(380.dp, 214.dp)
                        .fillMaxWidth()
                        .clip(
                            RoundedCornerShape(10.dp)
                        ),
                )
            }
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
}
