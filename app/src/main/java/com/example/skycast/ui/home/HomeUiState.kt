package com.example.skycast.ui.home

import com.example.skycast.ui.theme.WeatherCondition

data class HomeUiState(
    val city: String,
    val date: String,
    val temperature: Int,
    val feelsLike: Int,
    val high: Int,
    val low: Int,
    val condition: WeatherCondition
)

//val fakeHomeState = HomeUiState(
//    city = "Chennai",
//    date = "Tuesday, May 5",
//    temperature = 32,
//    feelsLike = 36,
//    high = 34,
//    low = 27,
//    condition = WeatherCondition.SUNNY
//)