package com.example.movino.Home.Data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movino.Home.Data.MovieList.MovieApi
import com.example.movino.Home.Data.MovieList.Movies
import com.example.movino.Home.Data.MovieList.initClient
import com.example.movino.Home.Home.Data.ApiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MovieViewModel : ViewModel() {
    private val client = initClient()
    private val _state =
        MutableStateFlow<ApiState<List<Movies>>>(ApiState.Loading)
    val state = _state.asStateFlow()

    init {
        loadMovies()
    }

    private fun loadMovies(){
        viewModelScope.launch {
            try {
                val response = MovieApi(client).getMovie()
                _state.value = ApiState.Success(response)
            } catch (e: Exception) {
                _state.value =
                    ApiState.Failure(e.message ?: "Unknown Error!")
            }
        }
    }
}