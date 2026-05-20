package com.example.skycast.ui.home


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.skycast.data.repository.WeatherRepository
import com.example.skycast.ui.components.HourlyForecastItem
import com.example.skycast.ui.components.WeatherStatCard
import androidx.compose.foundation.layout.Box
import com.example.skycast.ui.components.WeatherAnimatedBackground

@Composable

fun HomeScreen(
    repository: WeatherRepository
) {
    val viewModel: HomeViewModel =
        viewModel(factory = HomeViewModelFactory(repository))

    val state = viewModel.uiState.collectAsStateWithLifecycle().value



    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        WeatherAnimatedBackground(
            condition = state.condition
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {


        Spacer(modifier = Modifier.height(24.dp))

        Text(
            state.city,
            style = MaterialTheme.typography.titleLarge,
            color = Color.White
        )

        Text(
            state.date,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.8f)
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            "${state.temperature}°",
            style = MaterialTheme.typography.displayLarge,
            color = Color.White
        )

        Text(
            "Feels like ${state.feelsLike}°  H:${state.high}°  L:${state.low}°",
            color = Color.White.copy(alpha = 0.85f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            WeatherStatCard("68%", "Humidity")
            WeatherStatCard("12 km/h", "Wind")
            WeatherStatCard("2%", "Rain")
            WeatherStatCard("UV 8", "Index")
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            "HOURLY FORECAST",
            color = Color.White.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow {
            items(12) { hour ->
                HourlyForecastItem(
                    time = "${hour + 9} AM",
                    temp = "${30 + hour % 4}°"
                )
            }
        }
    }
}
}
