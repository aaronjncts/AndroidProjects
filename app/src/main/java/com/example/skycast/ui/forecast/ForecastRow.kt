package com.example.skycast.ui.forecast

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ForecastRow(
    day: String,
    min: Int,
    max: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(day, style = MaterialTheme.typography.bodyLarge)
        Text("Min $min°   Max $max°", style = MaterialTheme.typography.bodyMedium)
    }
}