package com.example.movino.Home.home.Data.data.MovieList

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess

class MovieApi(private val client : HttpClient){
    suspend fun getMovie():List<Movies>{
        val response: MovieResponse = client.get("/api/v1/movies").body()
        return response.data
    }
}


suspend inline  fun <reified T>bodyOrThrow(response: HttpResponse):T{
    if(!response.status.isSuccess()){
        throw Exception(response.bodyAsText())
    }
    return  response.body()
}