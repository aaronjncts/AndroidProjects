package com.example.skycast.ui.cities

import com.example.skycast.ui.theme.WeatherCondition

data class CityWeatherUiModel(
    val city: String,
    val country: String,
    val localTime: String,
    val temperature: Int,
    val high: Int,
    val low: Int,
    val condition: WeatherCondition
)

data class CitiesUiState(
    val cities: List<CityWeatherUiModel>,
    val lastSynced: String
)

val fakeCitiesState = CitiesUiState(
    lastSynced = "Synced 2 min ago",
    cities = listOf(
        CityWeatherUiModel(
            city = "Chennai",
            country = "India",
            localTime = "9:41 AM",
            temperature = 32,
            high = 34,
            low = 27,
            condition = WeatherCondition.SUNNY
        ),
        CityWeatherUiModel(
            city = "Mumbai",
            country = "India",
            localTime = "9:41 AM",
            temperature = 28,
            high = 30,
            low = 25,
            condition = WeatherCondition.RAINY
        ),
        CityWeatherUiModel(
            city = "London",
            country = "UK",
            localTime = "5:11 AM",
            temperature = 14,
            high = 17,
            low = 11,
            condition = WeatherCondition.CLOUDY
        )
    )
)