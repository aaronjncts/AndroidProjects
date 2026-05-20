package com.example.skycast.data.remote

interface WeatherApi {
    suspend fun getCurrentWeather(): WeatherResponse
}