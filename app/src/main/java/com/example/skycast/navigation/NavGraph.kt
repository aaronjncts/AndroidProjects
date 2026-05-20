package com.example.skycast.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.skycast.data.repository.CityRepository
import com.example.skycast.data.repository.WeatherRepository
import com.example.skycast.ui.cities.CitiesScreen
import com.example.skycast.ui.home.HomeScreen
import com.example.skycast.ui.forecast.ForecastScreen
import com.example.skycast.ui.addcity.AddCityScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    padding: PaddingValues,
    weatherRepository: WeatherRepository,
    cityRepository: CityRepository

) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Today.route,
        modifier = Modifier.padding(padding)
    ) {
        composable(BottomNavItem.Today.route) {
            HomeScreen(repository = weatherRepository)
        }

        composable(BottomNavItem.Cities.route) {
            CitiesScreen(
                onNavigate = { navController.navigate(it) },
                cityRepository = cityRepository
            )
        }

        composable(BottomNavItem.Forecast.route) {
            ForecastScreen(onBack = { navController.popBackStack() })
        }

        composable(BottomNavItem.Settings.route) {
            PlaceholderScreen(title = "Settings")
        }

        composable("add_city") {
            AddCityScreen(
                onBack = { navController.popBackStack() },
                onCitySelected = { navController.popBackStack() },
                cityRepository = cityRepository   // ✅ REQUIRED
            )
        }
    }
}