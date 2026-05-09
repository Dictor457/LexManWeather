package com.lexman.weather.api

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("v1/forecast")
    suspend fun getMeteoWeather(
        @Query("latitude") lat: Double = 53.36,
        @Query("longitude") lon: Double = 83.76,
        @Query("current") current: String = "temperature_2m,weather_code",
        @Query("daily") daily: String = "temperature_2m_max,weather_code",
        @Query("timezone") tz: String = "auto"
    ): MeteoResponse
}
