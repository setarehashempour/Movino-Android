package com.example.movino.SearchBar

import com.example.movino.Home.Data.MovieList.Movies



fun Movies.countEmptyFields(): Int {
    var count = 0


    if (title.isEmpty()) count++
    if (poster.isBlank()) count++
    if (year.isBlank()) count++
    if (country.isBlank()) count++
    if (imdb_rating.isBlank()) count++
    if (genres.isEmpty()) count++
    if (images.isEmpty()) count++

    return count
}

fun Movies.hasMinimumInfo(): Boolean {
    return countEmptyFields() <= 1
}

fun Movies.isValidForDisplay(): Boolean {
    return title.isNotBlank() &&
            poster.isNotBlank() &&
            year.isNotBlank()&&
            country.isNotBlank()&&
            genres.isNotEmpty()
}

fun Movies.hasCompleteInfo(): Boolean {
    return title.isNotBlank() &&
            poster.isNotBlank() &&
            year.isNotBlank() &&
            country.isNotBlank() &&
            imdb_rating.isNotBlank() &&
            genres.isNotEmpty()
}