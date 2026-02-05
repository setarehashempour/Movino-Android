package com.example.movino.SearchBar

import com.example.movino.Home.Data.MovieList.Movies


fun Movies.hasCompleteInfo(): Boolean {
    return title.isNotBlank() &&
            poster.isNotBlank() &&
            year.isNotBlank() &&
            country.isNotBlank() &&
            imdb_rating.isNotBlank() &&
            genres.isNotEmpty()
}