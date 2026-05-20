package com.example.skycast

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.compose.rememberNavController
import com.example.skycast.data.repository.CityRepository
import com.example.skycast.data.repository.WeatherRepository
import com.example.skycast.navigation.AppNavGraph
import com.example.skycast.navigation.BottomNavBar

@Composable

fun SkyCastApp(
    weatherRepository: WeatherRepository,
    cityRepository: CityRepository
) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { BottomNavBar(navController) }
    ) { padding ->
        AppNavGraph(
            navController = navController,
            padding = padding,
            weatherRepository = weatherRepository,
            cityRepository = cityRepository
        )
    }
}