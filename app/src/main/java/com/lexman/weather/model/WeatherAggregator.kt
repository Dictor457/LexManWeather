package com.lexman.weather.model

import kotlin.math.roundToInt

class WeatherAggregator {
    // Функция принимает список температур с разных сайтов и выдает среднее
    fun getAverageTemp(sourceA: Double, sourceB: Double): Int {
        return ((sourceA + sourceB) / 2).roundToInt()
    }

    fun getCityStatus(temp: Int): String {
        return when {
            temp < -20 -> "В Барнауле суровая Сибирь"
            temp in -20..0 -> "Нормальная погодка"
            else -> "Тепло, идем гулять"
        }
    }
}
