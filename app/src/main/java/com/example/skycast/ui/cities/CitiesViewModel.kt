package com.example.skycast.ui.cities

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skycast.data.repository.CityRepository
import com.example.skycast.ui.theme.WeatherCondition
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CitiesViewModel(
    private val repository: CityRepository
) : ViewModel() {

    val cities = repository.observeCities()
        .map { list ->
            list.map { entity ->
                CityWeatherUiModel(
                    city = entity.name,
                    country = "",
                    localTime = "",
                    temperature = 0,
                    high = 0,
                    low = 0,
                    condition = WeatherCondition.SUNNY
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun deleteCity(id: Int) {
        viewModelScope.launch {
            repository.removeCity(id)
        }
    }
}
