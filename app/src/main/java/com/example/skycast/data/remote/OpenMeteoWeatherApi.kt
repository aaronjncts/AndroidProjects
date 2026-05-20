package com.example.skycast.data.remote

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

class OpenMeteoWeatherApi : WeatherApi {

    // ✅ Moshi configured for Kotlin data classes
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    // ✅ Retrofit service using Moshi
    // Changed to http to avoid SSLHandshakeException on older devices/emulators
    private val service: OpenMeteoService =
        Retrofit.Builder()
            .baseUrl("http://api.open-meteo.com/")
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(OpenMeteoService::class.java)

    override suspend fun getCurrentWeather(): WeatherResponse {

        val response = service.getCurrentWeather(
            latitude = 13.0827,   // Chennai
            longitude = 80.2707
        )

        val weather = response.currentWeather

        return WeatherResponse(
            temperature = weather?.temperature ?: 0.0,
            condition = mapWeatherCode(weather?.weathercode ?: 0)
        )
    }

    private fun mapWeatherCode(code: Int): String =
        when (code) {
            0 -> "Clear"
            1, 2 -> "Partly Cloudy"
            3 -> "Cloudy"
            45, 48 -> "Fog"
            51, 53, 55 -> "Drizzle"
            61, 63, 65 -> "Rain"
            71, 73, 75 -> "Snow"
            else -> "Unknown"
        }
}