package com.example.movino.home.data.genreList

import kotlinx.serialization.Serializable

@Serializable
data class GenreResponse(
    val data: List<Genres>
)

@Serializable
data class Genres(
    val id: Int,
    val name: String
)