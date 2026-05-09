package com.lexman.weather.api

import com.google.gson.annotations.SerializedName

data class OpenWeatherResponse(
    @SerializedName("main") val main: MainData,
    @SerializedName("name") val cityName: String
)

data class MainData(
    @SerializedName("temp") val temp: Double
)
