package com.example.movino.home.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.movino.home.data.genreList.Genres


@Composable
fun GenreChipsRow(
    genres: List<Genres>,
    selectedGenreName: String? = null,
    onSelected: (String?) -> Unit
) {
    val allGenres = listOf(Genres(id = 0, name = "َAll")) + genres
    LazyRow {
        items(allGenres) {
            val selected = when {
                it.id == 0 && selectedGenreName == null -> true
                it.name == selectedGenreName -> true
                else -> false
            }
            FilterChip(
                selected = selected,
                onClick = {
                    if (it.id == 0) {
                        onSelected(null)
                    } else {
                        onSelected(it.name)
                    }
                },
                label = ({ Text(it.name) }),
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    labelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier.padding(end = 8.dp)
            )
        }
    }
}
