package com.example.movino.homeData

import kotlinx.serialization.Serializable

@Serializable
data class MovieResponse(
    val data : List<Movies>
)

@Serializable
data class Movies(
    val id : Int,
    val title : String,
    val poster : String,
    val year: Int,
    val country: String,
    val imdb_rating: String,
    val genres : List<String>,
    val images : List<String>,
)