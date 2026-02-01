package com.example.movino.splash

import kotlinx.serialization.Serializable

sealed interface RoutsApp

@Serializable
data object Splash : RoutsApp

@Serializable
data object Home : RoutsApp

@Serializable
data class Detail ( val id : Int): RoutsApp

@Serializable
data object Search : RoutsApp