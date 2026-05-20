//package com.example.skycast.data
//
//import android.content.Context
//import androidx.room.Room
//import com.example.skycast.data.local.SkyCastDatabase
//import com.example.skycast.data.remote.WeatherApi
//import com.example.skycast.data.repository.WeatherRepository
//import kotlinx.serialization.json.Json
//import okhttp3.OkHttpClient
//import retrofit2.Retrofit
//import retrofit2.converter.kotlinx.serialization.asConverterFactory
//import okhttp3.MediaType.Companion.toMediaType
//
//object RepositoryProvider {
//
//    fun provideWeatherRepository(context: Context): WeatherRepository {
//        val db = Room.databaseBuilder(
//            context,
//            SkyCastDatabase::class.java,
//            "skycast.db"
//        ).build()
//
//        val json = Json { ignoreUnknownKeys = true }
//
//        val retrofit = Retrofit.Builder()
//            .baseUrl("https://api.open-meteo.com/")
//            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
//            .client(OkHttpClient.Builder().build())
//            .build()
//
//        val api = retrofit.create(WeatherApi::class.java)
//
//        return WeatherRepository(
//            weatherDao = db.weatherDao,
//            api = api
//        )
//    }
//}