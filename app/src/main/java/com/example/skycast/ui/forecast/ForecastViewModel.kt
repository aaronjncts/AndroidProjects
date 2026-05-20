package com.example.skycast.ui.forecast

import androidx.lifecycle.ViewModel
import com.example.skycast.model.fakeForecast
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ForecastViewModel : ViewModel() {

    private val _forecast = MutableStateFlow(fakeForecast)
    val forecast: StateFlow<List<com.example.skycast.model.DailyForecast>> =
        _forecast.asStateFlow()
}