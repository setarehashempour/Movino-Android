package com.example.movino.searchBar

import com.example.movino.home.data.movieList.Movies


fun Movies.hasCompleteInfo(): Boolean {
    return title.isNotBlank() &&
            poster.isNotBlank() &&
            year.isNotBlank() &&
            country.isNotBlank() &&
            imdb_rating.isNotBlank() &&
            genres.isNotEmpty()
}