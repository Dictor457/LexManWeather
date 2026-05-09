package com.lexman.weather.api

import com.google.gson.annotations.SerializedName

data class StackWeatherResponse(
    @SerializedName("current") val current: StackCurrent
)

data class StackCurrent(
    @SerializedName("temperature") val temperature: Double
)
