package com.example.movino.detail

import com.example.movino.R

data class MovieDetail(
    val imageRes: Int,
    val name: String,
    val yearRes: Int,
    val time : String,
    val genre: List<String>,
    val imdb: Double,
    val rate : Double,
    val desc : String,
    val director : String,
    val writers : List<String>,
    val actors : List<String>

)

val movieDetails = listOf<MovieDetail>(
    MovieDetail(R.drawable.image,
        "The Shawshank Redemption",
        1994,
        "142 min",
        listOf("Drama"),
        8.2,
        8.3,
        "Two imprisoned men bond over a number of years," +
                " finding solace and eventual redemption through " +
                "acts of common decency.",
        "Frank Darabont",
        listOf("Stephan King","Frank Darabont"),
        listOf("Tim Robbins", "Morgan Freeman","Bob Gunton")
        )
)
