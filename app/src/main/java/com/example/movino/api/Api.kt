package com.example.movino.api

import com.example.movino.Home.Data.GenreList.Genres
import com.example.movino.Home.Data.MovieList.MovieResponse
import com.example.movino.Home.Data.MovieList.Movies
import com.example.movino.detail.data.Details
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.request
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess

class MovieApi(private val client: HttpClient) {
    suspend fun getMovie(): List<Movies> {
        val response = client.get("/api/v1/movies")
        return bodyOrThrow<MovieResponse>(response).data
    }
}

class GenreApi(private val client: HttpClient) {
    suspend fun getGenre(): List<Genres> {
        val response = client.get("/api/v1/genres")
        return bodyOrThrow<List<Genres>>(response)
    }
}

class DetailApi(private val client: HttpClient) {
    suspend fun getDetail(id: Int): Details {
        val response = client.get("/api/v1/movies/$id")
        return bodyOrThrow(response)
    }
}
class SearchApi(private val client: HttpClient) {
    suspend fun getSearch(query: String): MovieResponse {
        val response = client.get("/api/v1/movies?") {
            parameter("q", query)
        }
        return bodyOrThrow(response)
    }
}


//suspend inline fun <reified T> bodyOrThrow(response: HttpResponse): T {
//    if (!response.status.isSuccess()) {
//        throw Exception(response.bodyAsText())
//    }
//    return response.body()
//}
suspend inline fun <reified T> bodyOrThrow(response: HttpResponse): T {
    if (!response.status.isSuccess()) {
        val errorText = response.bodyAsText()
        println("API Error: $errorText")
        throw Exception(errorText)
    }
    val responseText = response.bodyAsText()
    println("API Response: $responseText")

    return response.body()
}