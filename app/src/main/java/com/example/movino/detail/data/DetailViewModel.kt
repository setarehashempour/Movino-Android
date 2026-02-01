package com.example.movino.detail.data

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.movino.Home.Data.MovieList.initClient
import com.example.movino.Home.Home.Data.ApiState
import com.example.movino.api.DetailApi
import com.example.movino.splash.Detail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(savedStateHandle: SavedStateHandle) : ViewModel(){
    private val client = initClient()
    private val _detailState = MutableStateFlow<ApiState<Details>>(ApiState.Loading)
    val state = _detailState.asStateFlow()

    val routs = savedStateHandle.toRoute<Detail>()

    init{
        loadDetails(routs.id)
    }
    private fun loadDetails(routs : Int) {
        viewModelScope.launch {
            try {
                val response = DetailApi(client).getDetail(routs)
                _detailState.value = ApiState.Success(response)
            } catch (e: Exception) {
                _detailState.value =
                    ApiState.Failure(e.message ?: "Unknown Error!")
            }
        }
    }
}