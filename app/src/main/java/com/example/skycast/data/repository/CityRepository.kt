package com.example.skycast.data.repository

import com.example.skycast.data.local.dao.CityDao
import com.example.skycast.data.local.entity.CityEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class CityRepository(
    private val cityDao: CityDao
) {

    fun observeCities(): Flow<List<CityEntity>> =
        cityDao.observeCities()

    suspend fun addCity(name: String) =
        withContext(Dispatchers.IO) {
            cityDao.insert(CityEntity(name = name))
        }

    suspend fun removeCity(id: Int) =
        withContext(Dispatchers.IO) {
            cityDao.delete(id)
        }
}