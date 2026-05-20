package com.example.skycast

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import com.example.skycast.data.local.SkyCastDatabase
import com.example.skycast.data.remote.FakeWeatherApi
import com.example.skycast.data.remote.OpenMeteoWeatherApi
import com.example.skycast.data.repository.CityRepository
import com.example.skycast.data.repository.WeatherRepository
import com.example.skycast.ui.theme.SkyCastTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = Room.databaseBuilder(
            applicationContext,
            SkyCastDatabase::class.java,
            "skycast.db"
        ).build()

        val weatherRepository = WeatherRepository(
            weatherDao = database.weatherDao(),
            weatherApi = OpenMeteoWeatherApi()
        )

        val cityRepository = CityRepository(
            cityDao = database.cityDao()
        )

        setContent {
            SkyCastTheme {
                SkyCastApp(
                    weatherRepository = weatherRepository,
                    cityRepository = cityRepository
                )
            }
        }
    }
}