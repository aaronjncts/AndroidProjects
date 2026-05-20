package com.example.skycast.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.skycast.ui.cities.CityWeatherUiModel
import com.example.skycast.ui.theme.weatherGradient

@Composable
fun CityCard(city: CityWeatherUiModel) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = weatherGradient(city.condition),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(modifier = Modifier.weight(1f)) {
            Text(city.city, style = MaterialTheme.typography.titleMedium, color = Color.White)
            Text(
                "${city.localTime} · ${city.country}",
                color = Color.White.copy(0.8f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                city.condition.name.lowercase().replaceFirstChar { it.uppercase() },
                color = Color.White.copy(0.85f)
            )
        }

        Column(horizontalAlignment = Alignment.End) {
            Text("${city.temperature}°", style = MaterialTheme.typography.headlineMedium, color = Color.White)
            Text("H:${city.high}°  L:${city.low}°", color = Color.White.copy(0.8f))
        }
    }
}
