package com.example.movino.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.movino.R

@Composable
fun CrewInfo(
    director: String,
    writers: List<String>,
    actors: List<String>
) {
    Column {
        InfoRow(R.string.director, director)
        Spacer(modifier = Modifier.height(8.dp))
        InfoRow(R.string.writer, writers.joinToString(", "))
        Spacer(modifier = Modifier.height(8.dp))
        InfoRow(R.string.Actors, actors.joinToString(", "))
    }
}
