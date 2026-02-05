package com.example.movino.SearchBar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movino.Home.Data.MovieList.Movies
import com.example.movino.Home.Data.MovieList.initClient
import com.example.movino.Home.Home.Data.ApiState
import com.example.movino.api.SearchApi
import com.example.movino.error.getErrorType
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch


sealed class SearchState {
    object Idle : SearchState()
    data class Content(val movies: List<Movies>) : SearchState()
    object Loading : SearchState()
    data class Error(val message: String) : SearchState()
}

@OptIn(FlowPreview::class)
class SearchViewModel() : ViewModel() {

    private val client = initClient()
    private val _movieState = MutableStateFlow<ApiState<List<Movies>>>(ApiState.Loading)
    val state = _movieState.asStateFlow()
    private val allMoviesList = mutableListOf<Movies>()
    var job: Job? = null
    private var hasMoreData = true
    private var currentPage = 1
    private val pageSize = 10
    private val _searchState = MutableStateFlow<SearchState>(SearchState.Idle)
    val searchState = _searchState.asStateFlow()
    private val searchQuery = MutableStateFlow("")
    private val _isPaginating = MutableStateFlow(false)
    val isPaginating = _isPaginating.asStateFlow()
    private val searchApi = SearchApi(client)
    private var _isLoading = MutableStateFlow(false)
    val isLoading=_isLoading.asStateFlow()

    init {
        viewModelScope.launch {
            searchQuery
                .debounce(300)
                .distinctUntilChanged()
                .collect { query ->
                    handleSearchQuery(query)
                }

        }
    }
    private fun handleSearchQuery(query: String) {
            when {
                query.isEmpty() -> {
                    _movieState.value = ApiState.Success(emptyList())
                    allMoviesList.clear()
                    currentPage = 1
                    hasMoreData = true
                }

                query.length < 3 -> {
                    _movieState.value = ApiState.Success(emptyList())
                    allMoviesList.clear()
                }

                else -> {
                    allMoviesList.clear()
                    currentPage = 1
                    hasMoreData = true
                    loadMovies(query)
                }
            }
        }



    fun searchQuery(query: String) {

            searchQuery.value = query



    }

    private fun loadMovies(query: String, isLoadMore: Boolean = false) {
        if (!isLoadMore) {
            job?.cancel()
        } else {
            _isPaginating.value = true
        }

        job = viewModelScope.launch {

            if (!isLoadMore) {
                _isLoading.value=true
                _movieState.value = ApiState.Loading
            }
            try {
                val response = searchApi.getSearch(
                    query = query,
                    page = currentPage,
                    limit = pageSize
                )
                val newMovies = response.data
                val filterMovies=newMovies.filter { movie->
                    movie.hasCompleteInfo()
                }
                if (!isLoadMore) {
                    allMoviesList.clear()
                }
                allMoviesList.addAll(filterMovies)

                _movieState.value = ApiState.Success(allMoviesList.toList())
                hasMoreData = newMovies.size >= pageSize
                if (isLoadMore) {
                    currentPage++
                    _isPaginating.value = false
                }else {
                _isLoading.value=false
                }
            } catch (e: Exception) {
                val errorType = getErrorType(e)
                _movieState.value = ApiState.Failure(errorType.message)
                if (isLoadMore) {
                    _isPaginating.value = false

                }else{
                    _isLoading.value=false
                }
            }
        }
    }

    fun loadNextPage() {
        if (!hasMoreData || _isPaginating.value) return
        loadMovies(searchQuery.value, isLoadMore = true)
    }


        //    fun retrySearch() {
//        job?.cancel()
//        if (searchQuery.value.isNotEmpty()) {
//            loadMovies(searchQuery.value)
//        }
//    }
        fun retrySearch() {
            loadMovies(searchQuery.value)
        }


        fun clearSearch() {
            searchQuery.value = ""
            allMoviesList.clear()
            currentPage = 1
            hasMoreData = true
            _movieState.value = ApiState.Success(emptyList())
        }

        override fun onCleared() {
            super.onCleared()
            job?.cancel()
        }
    }
