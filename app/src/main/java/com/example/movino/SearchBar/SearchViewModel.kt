package com.example.movino.SearchBar

import androidx.compose.runtime.collectAsState
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.movino.Home.Data.GenreList.Genres
import com.example.movino.Home.Data.MovieList.Movies
import com.example.movino.Home.Data.MovieList.initClient
import com.example.movino.Home.Home.Data.ApiState
import com.example.movino.api.GenreApi
import com.example.movino.api.MovieApi
import com.example.movino.api.SearchApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch


@OptIn(FlowPreview::class)
class SearchViewModel() : ViewModel() {

    private val client = initClient()
    private val _movieState = MutableStateFlow<ApiState<List<Movies>>>(ApiState.Loading)
    val state = _movieState.asStateFlow()
    var job: Job? = null

    // اضافه کردن debounce
    private val searchQuery = MutableStateFlow("")

    init {
        viewModelScope.launch {
            searchQuery
                .debounce(300)
                .distinctUntilChanged()
                .filter { query ->
                    query.length >= 2
                }
                .collect { query ->
                    loadMovies(query)
                }
        }
    }

    private fun loadMovies(query: String) {
        job?.cancel()
        job = viewModelScope.launch {
            _movieState.value = ApiState.Loading
            try {
                val response = SearchApi(client).getSearch(query)
                _movieState.value = ApiState.Success(response)
            } catch (e: Exception) {
                _movieState.value =
                    ApiState.Failure(e.message ?: "Unknown Error!")
            }
        }
    }

    public fun searchQuery(query: String) {
        searchQuery.value = query
    }


    // اضافه کردن retry logic
    fun retrySearch() {
        job?.cancel()
        if (searchQuery.value.isNotEmpty()) {
            loadMovies(searchQuery.value)
        }
    }

    // پاک کردن جستجو
    fun clearSearch() {
        searchQuery.value = ""
        _movieState.value = ApiState.Loading
    }

    // مدیریت lifecycle
    override fun onCleared() {
        super.onCleared()
        job?.cancel()
    }
}

