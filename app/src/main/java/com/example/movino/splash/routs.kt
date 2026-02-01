package com.example.movino.splash

import kotlinx.serialization.Serializable

sealed interface RoutsApp

@Serializable
data object Splash : RoutsApp

@Serializable
data object Home : RoutsApp

@Serializable
data object Detail : RoutsApp

@Serializable
data object Search : RoutsApp