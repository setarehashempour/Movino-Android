package com.example.movino

val listGen = listOf<String>("All","Drama","Action","Sport","Sad","Happy End")
data class MovieInfo(
    val imageRes: Int,
    val name: String,
    val country: String,
    val yearRes: Int,
    val genre: List<String>,
    val imdb: Double
        )

val movies = listOf<MovieInfo>(
    MovieInfo(
        imageRes = R.drawable.first_mov,
        name = "The Shawshank Redemption",
        country = "USA",
        yearRes = 1994,
        genre = listOf("Crime", "Drama"),
        imdb = 9.3
    ),
    MovieInfo(
        imageRes = R.drawable.batman,
        name = "The Dark Knight",
        country = "USA",
        yearRes = 2008,
        genre = listOf("Crime", "Drama"),
        imdb = 9.3
    ),
    MovieInfo(
        imageRes = R.drawable.ted,
        name = "Ted Lasso",
        country = "USA",
        yearRes = 2021,
        genre = listOf("Sport", "Drama"),
        imdb = 9.3
    ),
    MovieInfo(
        imageRes = R.drawable.harry,
        name = "Harry Potter",
        country = "USA",
        yearRes = 2016,
        genre = listOf("Sport", "Drama"),
        imdb = 9.3
    ),
    MovieInfo(
        imageRes = R.drawable.ted,
        name = "Ted Lasso",
        country = "USA",
        yearRes = 2021,
        genre = listOf("Sport", "Drama"),
        imdb = 9.3
    ),
)