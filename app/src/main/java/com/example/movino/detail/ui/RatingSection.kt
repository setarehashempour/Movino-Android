package com.example.movino.detail.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.movino.R
import com.example.movino.detail.data.Details

@Composable
fun RatingSection(details: Details) {
    Row {
        RatingBox(
            icon = R.drawable.imdb_i,
            value = details.imdb_rating
        )
        Spacer(modifier = Modifier.width(10.dp))
        RatingBox(
            icon = R.drawable.m_s,
            value = details.rated
        )
    }
}
