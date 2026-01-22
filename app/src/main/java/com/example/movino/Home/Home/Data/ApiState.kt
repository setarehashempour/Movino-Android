package com.example.movino.Home.Home.Data

sealed class ApiState <out T>{
    data object Loading : ApiState<Nothing>()
    data class Failure(val errorMessage : String) : ApiState<Nothing>()
    data class Success<out T>(val data : T): ApiState<T>()
}
