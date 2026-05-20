package com.example.skycast.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.skycast.ui.theme.WeatherCondition
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun WeatherAnimatedBackground(
    condition: WeatherCondition,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "weather_background")

    val progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 6000,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "weather_progress"
    )

    Canvas(
        modifier = modifier.fillMaxSize()
    ) {
        when (condition) {
            WeatherCondition.SUNNY -> drawSunnyBackground(progress)
            WeatherCondition.CLOUDY -> drawCloudyBackground(progress)
            WeatherCondition.RAINY -> drawRainyBackground(progress)
        }
    }
}

private fun DrawScope.drawSunnyBackground(progress: Float) {
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(
                Color(0xFF4FC3F7),
                Color(0xFF81D4FA),
                Color(0xFFFFF59D)
            )
        )
    )

    val sunCenter = Offset(
        x = size.width * 0.78f,
        y = size.height * 0.18f
    )

    val sunRadius = size.width * 0.12f

    rotate(
        degrees = progress * 360f,
        pivot = sunCenter
    ) {
        repeat(16) { index ->
            val angle = Math.toRadians((index * 22.5).toDouble())
            val start = Offset(
                x = sunCenter.x + cos(angle).toFloat() * sunRadius * 1.3f,
                y = sunCenter.y + sin(angle).toFloat() * sunRadius * 1.3f
            )
            val end = Offset(
                x = sunCenter.x + cos(angle).toFloat() * sunRadius * 2.1f,
                y = sunCenter.y + sin(angle).toFloat() * sunRadius * 2.1f
            )

            drawLine(
                color = Color(0xFFFFF176).copy(alpha = 0.55f),
                start = start,
                end = end,
                strokeWidth = 6f
            )
        }
    }

    drawCircle(
        color = Color(0xFFFFEB3B),
        radius = sunRadius,
        center = sunCenter
    )

    drawCircle(
        color = Color(0xFFFFF9C4).copy(alpha = 0.35f),
        radius = sunRadius * 1.8f,
        center = sunCenter
    )
}

private fun DrawScope.drawCloudyBackground(progress: Float) {
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(
                Color(0xFF90A4AE),
                Color(0xFFB0BEC5),
                Color(0xFFECEFF1)
            )
        )
    )

    drawCloud(
        x = movingX(progress, 0.05f),
        y = size.height * 0.16f,
        scale = 1.15f,
        alpha = 0.85f
    )

    drawCloud(
        x = movingX(progress, 0.45f),
        y = size.height * 0.32f,
        scale = 0.9f,
        alpha = 0.65f
    )

    drawCloud(
        x = movingX(progress, 0.72f),
        y = size.height * 0.52f,
        scale = 1.05f,
        alpha = 0.55f
    )
}

private fun DrawScope.drawRainyBackground(progress: Float) {
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(
                Color(0xFF263238),
                Color(0xFF37474F),
                Color(0xFF455A64)
            )
        )
    )

    drawCloud(
        x = size.width * 0.12f,
        y = size.height * 0.12f,
        scale = 1.25f,
        alpha = 0.55f
    )

    drawCloud(
        x = size.width * 0.48f,
        y = size.height * 0.22f,
        scale = 1.05f,
        alpha = 0.45f
    )

    val rainCount = 45
    val rainHeight = size.height
    val offsetY = progress * rainHeight

    repeat(rainCount) { index ->
        val x = (index * 73f) % size.width
        val baseY = (index * 97f) % rainHeight
        val y = (baseY + offsetY) % rainHeight

        drawLine(
            color = Color(0xFFB3E5FC).copy(alpha = 0.55f),
            start = Offset(x, y),
            end = Offset(x - 18f, y + 42f),
            strokeWidth = 4f
        )
    }
}

private fun DrawScope.drawCloud(
    x: Float,
    y: Float,
    scale: Float,
    alpha: Float
) {
    val cloudColor = Color.White.copy(alpha = alpha)

    drawCircle(
        color = cloudColor,
        radius = 45f * scale,
        center = Offset(x + 55f * scale, y + 45f * scale)
    )

    drawCircle(
        color = cloudColor,
        radius = 60f * scale,
        center = Offset(x + 115f * scale, y + 35f * scale)
    )

    drawCircle(
        color = cloudColor,
        radius = 48f * scale,
        center = Offset(x + 180f * scale, y + 50f * scale)
    )

    drawRoundRect(
        color = cloudColor,
        topLeft = Offset(x + 35f * scale, y + 45f * scale),
        size = Size(
            width = 190f * scale,
            height = 70f * scale
        ),
        cornerRadius = CornerRadius(
            x = 35f * scale,
            y = 35f * scale
        )
    )
}

private fun DrawScope.movingX(
    progress: Float,
    offset: Float
): Float {
    val adjustedProgress = (progress + offset) % 1f
    return adjustedProgress * (size.width + 320f) - 260f
}