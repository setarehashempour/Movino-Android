package com.example.movino.Home.Data.MovieList

import kotlinx.serialization.Serializable

@Serializable
data class MovieResponse(
    val data : List<Movies>
)

@Serializable
data class Movies(
    val id : Int,
    val title : String,
<<<<<<< HEAD
    val poster : String="",
    val year: String="",
    val country: String="",
    val imdb_rating: String="",

    val genres : List<String> =emptyList(),
    val images : List<String> =emptyList(),
=======
    val poster : String,
    val year: Int,
    val country: String,
    val imdb_rating: String,
    val genres : List<String>,
    val images: List<String> = emptyList()
>>>>>>> origin/develop
)