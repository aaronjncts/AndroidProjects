package com.example.skycast.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skycast.data.local.entity.WeatherCacheEntity
import com.example.skycast.data.repository.WeatherRepository
import com.example.skycast.ui.theme.WeatherCondition
import kotlinx.coroutines.flow.*

class HomeViewModel(
    private val repository: WeatherRepository
) : ViewModel() {

    private val cityId = 1

    val uiState: StateFlow<HomeUiState> =
        repository.observeWeather(cityId)
            .map { it.toUiState() }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = HomeUiState(
                    city = "Chennai",
                    date = "Today",
                    temperature = 0,
                    feelsLike = 0,
                    high = 0,
                    low = 0,
                    condition = WeatherCondition.SUNNY
                )
            )
}

private fun WeatherCacheEntity.toUiState(): HomeUiState =
    HomeUiState(
        city = "Chennai",
        date = "Today",
        temperature = temperature.toInt(),
        feelsLike = temperature.toInt(),
        high = (temperature + 2).toInt(),
        low = (temperature - 2).toInt(),
        condition = condition.toWeatherCondition()
    )

private fun String.toWeatherCondition(): WeatherCondition =
    when (lowercase()) {
        "rain", "rainy" -> WeatherCondition.RAINY
        "cloudy" -> WeatherCondition.CLOUDY
        else -> WeatherCondition.SUNNY
    }