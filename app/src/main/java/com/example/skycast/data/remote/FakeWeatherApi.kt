package com.example.skycast.data.remote

class FakeWeatherApi : WeatherApi {

    override suspend fun getCurrentWeather(): WeatherResponse {
        return WeatherResponse(
            temperature = 32.0,
            condition = "sunny"
        )
    }
}