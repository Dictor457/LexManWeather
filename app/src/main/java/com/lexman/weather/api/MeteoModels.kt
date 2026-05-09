package com.lexman.weather.api

import com.google.gson.annotations.SerializedName

data class MeteoResponse(
    @SerializedName("current") val current: MeteoCurrent,
    @SerializedName("daily") val daily: MeteoDaily
)

data class MeteoCurrent(
    @SerializedName("temperature_2m") val temp: Double,
    @SerializedName("weather_code") val weatherCode: Int
)

data class MeteoDaily(
    @SerializedName("time") val dates: List<String>,
    @SerializedName("temperature_2m_max") val tempsMax: List<Double>,
    @SerializedName("weather_code") val weatherCodes: List<Int>
)
