package com.example.movino.home.data.movieList

import kotlinx.serialization.Serializable

@Serializable
data class MovieResponse(
    val data: List<Movies>
)


@Serializable
data class Movies(
    val id: Int,
    val title: String = "",
    val poster: String = "",
    val year: String = "",
    val country: String = "",
    val imdb_rating: String = "",
    val genres: List<String> = emptyList(),
    val images: List<String> = emptyList()

)