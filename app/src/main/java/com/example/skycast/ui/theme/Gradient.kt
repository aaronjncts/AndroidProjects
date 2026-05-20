package com.example.skycast.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

enum class WeatherCondition {
    SUNNY, CLOUDY, RAINY
}

@Composable
fun weatherGradient(condition: WeatherCondition): Brush {
    return when (condition) {
        WeatherCondition.SUNNY -> Brush.verticalGradient(
            listOf(
                Color(0xFF4FACFE),
                Color(0xFF00F2FE)
            )
        )

        WeatherCondition.CLOUDY -> Brush.verticalGradient(
            listOf(
                Color(0xFF757F9A),
                Color(0xFFD7DDE8)
            )
        )

        WeatherCondition.RAINY -> Brush.verticalGradient(
            listOf(
                Color(0xFF2C5364),
                Color(0xFF203A43)
            )
        )
    }
}