package com.example.skycast.ui.forecast

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.skycast.model.fakeForecast
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForecastScreen(
    onBack: () -> Unit,
    viewModel: ForecastViewModel = viewModel()
) {
    val forecast = viewModel.forecast.collectAsStateWithLifecycle().value

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        ForecastChart(
            temperatures = forecast.map { it.maxTemp }
        )

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(forecast) { day ->
                ForecastRow(
                    day = day.day,
                    min = day.minTemp,
                    max = day.maxTemp
                )
            }
        }
    }
}