package com.example.skycast.data.repository

import com.example.skycast.data.local.dao.WeatherDao
import com.example.skycast.data.local.entity.WeatherCacheEntity
import com.example.skycast.data.remote.WeatherApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow

import kotlinx.coroutines.Dispatchers

import kotlinx.coroutines.withContext


class WeatherRepository(
    private val weatherDao: WeatherDao,
    private val weatherApi: WeatherApi
) {

    private val cacheTtlMillis = 10 * 60 * 1000 // 10 minutes

    /**
     * Home screen: single source of truth
     */

    fun observeWeather(cityId: Int): Flow<WeatherCacheEntity> = flow {

        // ✅ Move DB read to IO thread
        val cached = withContext(Dispatchers.IO) {
            weatherDao.observeWeather(cityId).first()
        }

        if (cached != null && !isCacheExpired(cached)) {
            emit(cached)
        } else {
            val fresh = fetchAndCacheWeather(cityId)
            emit(fresh)
        }
    }


    /**
     * Network → Room
     */
    private suspend fun fetchAndCacheWeather(cityId: Int): WeatherCacheEntity =
        withContext(Dispatchers.IO) {

            val response = weatherApi.getCurrentWeather()

            val entity = WeatherCacheEntity(
                cityId = cityId,
                temperature = response.temperature,
                condition = response.condition,
                fetchedAt = System.currentTimeMillis()
            )

            weatherDao.upsert(entity)   // ✅ Now safe
            entity
        }
    /**
     * TTL logic lives ONLY here
     */
    private fun isCacheExpired(cache: WeatherCacheEntity): Boolean {
        return System.currentTimeMillis() - cache.fetchedAt > cacheTtlMillis
    }
}