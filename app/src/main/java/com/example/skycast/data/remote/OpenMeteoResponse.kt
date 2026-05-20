package com.example.skycast.data.remote

import com.squareup.moshi.Json

data class OpenMeteoResponse(
    @Json(name = "current_weather")
    val currentWeather: CurrentWeather?
)

data class CurrentWeather(
    val temperature: Double,
    val weathercode: Int
)