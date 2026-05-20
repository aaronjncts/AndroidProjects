package com.example.skycast.model

data class DailyForecast(
    val day: String,
    val minTemp: Int,
    val maxTemp: Int
)

val fakeForecast = listOf(
    DailyForecast("Mon", 26, 33),
    DailyForecast("Tue", 25, 32),
    DailyForecast("Wed", 24, 31),
    DailyForecast("Thu", 26, 34),
    DailyForecast("Fri", 27, 35)
)
