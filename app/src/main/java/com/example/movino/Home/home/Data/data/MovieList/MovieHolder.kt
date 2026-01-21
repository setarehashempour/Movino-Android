package com.example.movino.Home.home.Data.data.MovieList

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class
MovieHolder {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val client = initClient()
    private val _state =
        MutableStateFlow<ApiState<List<Movies>>>(ApiState.Loading)
    val state = _state.asStateFlow()

    init {
        loadMovies()
    }

    private fun loadMovies(){
        scope.launch {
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