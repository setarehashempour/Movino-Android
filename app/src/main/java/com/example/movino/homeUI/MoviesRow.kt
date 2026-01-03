package com.example.movino.homeUI

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.movino.R

@Composable
fun TrendingMoviesRow() {
    LazyRow {
        items(5) {
            Box {
                Image(
                    painter = painterResource(R.drawable.rec_moc),
                    contentDescription = null,
                    modifier = Modifier
                        .size(265.dp, 148.dp)
                        .padding(end = 10.dp)
                )
                Text(
                    text = "Movino",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(horizontal = 10.dp, vertical = 10.dp)
                )
            }
        }
    }
}
