package com.example.movino.Home.Data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movino.Home.Data.GenreList.Genres
import com.example.movino.Home.Data.MovieList.Movies
import com.example.movino.Home.Data.MovieList.initClient
import com.example.movino.Home.Home.Data.ApiState
import com.example.movino.api.GenreApi
import com.example.movino.api.MovieApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MovieViewModel : ViewModel() {
    private val client = initClient()
    private val _movieState = MutableStateFlow<ApiState<List<Movies>>>(ApiState.Loading)
    val state = _movieState.asStateFlow()

    private val _genreState = MutableStateFlow<ApiState<List<Genres>>>(ApiState.Loading)
    val genreState = _genreState.asStateFlow()

    init {
        loadGenres()
        loadMovies()
    }

    private fun loadMovies() {
        viewModelScope.launch {
            try {
                val response = MovieApi(client).getMovie()
                _movieState.value = ApiState.Success(response)
            } catch (e: Exception) {
                _movieState.value =
                    ApiState.Failure(e.message ?: "Unknown Error!")
            }
        }
    }

    private fun loadGenres() {
        viewModelScope.launch {
            try {
                val response = GenreApi(client).getGenre()
                _genreState.value = ApiState.Success(response)
            } catch (e: Exception) {
                _genreState.value =
                    ApiState.Failure(e.message ?: "Unknown Error!")
            }
        }
    }
}