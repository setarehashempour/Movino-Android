package com.example.movino.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.movino.R


@Composable
fun DetailScreen(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding(vertical = 35.dp, horizontal = 20.dp)
            .background(color = MaterialTheme.colorScheme.background)
    ) {
        Row() {
            Icon(
                painter = painterResource(R.drawable.back_detail),
                contentDescription = null,
                modifier= Modifier.size(width = 13.dp, height = 22.dp)
                    .clickable{}
            )
            Text(
                text = stringResource(R.string.home_hello),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f),

                )
        }
        Spacer(modifier = Modifier.height(20.dp))
        LazyColumn() {
            items(movieDetails) {
                Image(
                    painter = painterResource(it.imageRes),
                    contentDescription = null,
                    modifier = Modifier.size(380.dp, 214.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = it.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row() {
                    Text(
                        text = "${it.yearRes}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = it.time,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = it.genre[0],
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row() {
                    Box(
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.secondary,
                                shape = MaterialTheme.shapes.extraSmall
                            )
                            .size(69.dp, 36.dp)
                            .padding(10.dp)
                    ) {
                        Row() {
                            Icon(
                                painter = painterResource(R.drawable.imdb_i),
                                contentDescription = null,
                                modifier = Modifier.size(25.dp),
                                tint = MaterialTheme.colorScheme.background
                            )
                            Text(
                                text = "${it.imdb}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.background,
                                modifier= Modifier.weight(1f)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Box(
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.secondary,
                                shape = MaterialTheme.shapes.extraSmall
                            )
                            .size(69.dp, 36.dp)
                            .padding(10.dp)
                    ) {
                        Row() {
                            Icon(
                                painter = painterResource(R.drawable.m_s),
                                contentDescription = null,
                                modifier = Modifier.size(25.dp),
                                tint = MaterialTheme.colorScheme.background
                            )
                            Text(
                                text = "${it.rate}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.background,
                                modifier= Modifier.weight(1f)
                            )
                        }
                    }
                }
                Spacer(modifier= Modifier.height(20.dp))
                Box(
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.surface,
                            shape = MaterialTheme.shapes.medium
                        )
                        .size(382.dp, 92.dp)
                        .padding(10.dp)
                ){
                    Text(
                        text=it.desc,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                Spacer(modifier= Modifier.height(20.dp))
                Row(){
                    Text(
                        text = stringResource(R.string.director),
                        style = MaterialTheme.typography.titleSmall,
                        color= MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier= Modifier.width(10.dp))
                    Text(
                        text = it.director,
                        style = MaterialTheme.typography.bodySmall,
                        color= MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier= Modifier.height(8.dp))
                Row(){
                    Text(
                        text = stringResource(R.string.writer),
                        style = MaterialTheme.typography.titleSmall,
                        color= MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier= Modifier.width(10.dp))
                    Text(
                        text = "${it.writers}",
                        style = MaterialTheme.typography.bodySmall,
                        color= MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier= Modifier.height(8.dp))
                Row(){
                    Text(
                        text = stringResource(R.string.Actors),
                        style = MaterialTheme.typography.titleSmall,
                        color= MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier= Modifier.width(10.dp))
                    Text(
                        text = "${(it.actors)}",
                        style = MaterialTheme.typography.bodySmall,
                        color= MaterialTheme.colorScheme.onBackground
                    )
                }

            }
        }
    }
}