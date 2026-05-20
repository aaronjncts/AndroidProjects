package com.example.skycast.ui.forecast

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ForecastChart(
    temperatures: List<Int>
) {
    val maxTemp = temperatures.maxOrNull() ?: 0
    val minTemp = temperatures.minOrNull() ?: 0
    val range = (maxTemp - minTemp).coerceAtLeast(1)

    var startAnimation by remember { mutableStateOf(false) }
    val animationProgress by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        label = "chartAnimation"
    )

    LaunchedEffect(Unit) {
        startAnimation = true
    }

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
    ) {
        val stepX = size.width / (temperatures.size - 1)

        val points = temperatures.mapIndexed { index, temp ->
            val x = index * stepX
            val normalized = (temp - minTemp) / range.toFloat()
            val y = size.height - (size.height * normalized * animationProgress)
            Offset(x, y)
        }

        /* Draw line */
        for (i in 0 until points.size - 1) {
            drawLine(
                color = Color(0xFF4FACFE),
                start = points[i],
                end = points[i + 1],
                strokeWidth = 6f
            )
        }

        /* Draw points */
        points.forEach {
            drawCircle(
                color = Color.White,
                radius = 8f,
                center = it
            )
        }
    }
}