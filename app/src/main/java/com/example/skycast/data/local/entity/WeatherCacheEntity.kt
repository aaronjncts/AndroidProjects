package com.example.skycast.data.local.entity

import androidx.room.Entity

@Entity(
    tableName = "weather_cache",
    primaryKeys = ["cityId"]
)
data class WeatherCacheEntity(
    val cityId: Int,
    val temperature: Double,
    val condition: String,
    val fetchedAt: Long
)