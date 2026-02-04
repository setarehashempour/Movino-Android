package com.example.movino.Home.Data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movino.Home.Data.GenreList.Genres
import com.example.movino.Home.Data.MovieList.Movies
import com.example.movino.Home.Data.MovieList.initClient
import com.example.movino.Home.Home.Data.ApiState
import com.example.movino.api.GenreApi
import com.example.movino.api.MovieApi
import com.example.movino.error.getErrorType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MovieViewModel : ViewModel() {

    private val client = initClient()
    private val movieApi = MovieApi(client)
    private var currentPage = 1
    private val pageSize = 10
    private var hasMoreData = true

    private val _isPaginating = MutableStateFlow(false)
    val isPaginating = _isPaginating.asStateFlow()

    private val allMoviesList = mutableListOf<Movies>()

    private val _movieState =
        MutableStateFlow<ApiState<List<Movies>>>(ApiState.Loading)
    val state = _movieState.asStateFlow()

    private val _genreState =
        MutableStateFlow<ApiState<List<Genres>>>(ApiState.Loading)
    val genreState = _genreState.asStateFlow()

    init {
        loadGenres()
        loadMovies()
    }

    fun loadNextPage() {
        if (!hasMoreData || _isPaginating.value) return

        viewModelScope.launch {
            _isPaginating.value = true
            try {
                val newMovies = movieApi.getMovie(
                    page = currentPage,
                    limit = pageSize
                )

                allMoviesList.addAll(newMovies)
                _movieState.value = ApiState.Success(allMoviesList.toList())

                currentPage++

                if (newMovies.size < pageSize) {
                    hasMoreData = false
                }

            } catch (e: Exception) {
                val errorType = getErrorType(e)
                _movieState.value = ApiState.Failure(errorType.message)
            } finally {
                _isPaginating.value = false
            }
        }
    }
    fun loadMovies() {
        loadNextPage()
    }

    fun loadGenres() {
        viewModelScope.launch {
            try {
                val response = GenreApi(client).getGenre()
                _genreState.value = ApiState.Success(response)
            } catch (e: Exception) {
                val errorType = getErrorType(e)
                _genreState.value = ApiState.Failure(errorType.message)
            }
        }

    }
}
