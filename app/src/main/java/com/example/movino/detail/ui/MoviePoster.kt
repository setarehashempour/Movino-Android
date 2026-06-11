package com.example.movino.detail.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun MoviePoster(image: String) {
    AsyncImage(
        model = image,
        contentDescription = null,
        modifier = Modifier
            .size(380.dp, 214.dp)
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(10.dp)
            ),
        contentScale = ContentScale.Crop
    )

}
