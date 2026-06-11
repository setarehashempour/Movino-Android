package com.example.movino.home.data.movieList

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.URLProtocol
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun initClient() = HttpClient(OkHttp) {
    defaultRequest {
        host = "moviesapi.ir"
        url {
            protocol = URLProtocol.HTTPS
        }
    }
    install(Logging) {
        logger = Logger.ANDROID
        level = LogLevel.BODY
    }

    install(ContentNegotiation) {
        json(

            Json {
                ignoreUnknownKeys = true
                coerceInputValues = true
                isLenient = true
                explicitNulls = false
            }
        )
    }

}