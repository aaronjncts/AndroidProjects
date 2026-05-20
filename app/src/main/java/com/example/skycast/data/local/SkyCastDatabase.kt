package com.example.skycast.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.skycast.data.local.dao.CityDao
import com.example.skycast.data.local.dao.WeatherDao
import com.example.skycast.data.local.entity.CityEntity
import com.example.skycast.data.local.entity.WeatherCacheEntity

@Database(
    entities = [
        WeatherCacheEntity::class,
        CityEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class SkyCastDatabase : RoomDatabase() {
    abstract fun weatherDao(): WeatherDao
    abstract fun cityDao(): CityDao
}