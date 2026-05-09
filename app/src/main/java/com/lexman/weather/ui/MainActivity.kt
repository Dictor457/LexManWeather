package com.lexman.weather.ui

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.lexman.weather.R
import com.lexman.weather.api.WeatherApi
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tempText = findViewById<TextView>(R.id.tempText)
        val cityText = findViewById<TextView>(R.id.cityText)
        val forecastText = findViewById<TextView>(R.id.forecastText)
        val weatherIcon = findViewById<ImageView>(R.id.weatherIcon)
        val refreshBtn = findViewById<Button>(R.id.refreshButton)

        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.open-meteo.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(WeatherApi::class.java)

        refreshBtn.setOnClickListener {
            lifecycleScope.launch {
                try {
                    val data = api.getMeteoWeather()
                    
                    // Температура
                    tempText.text = "${data.current.temp.toInt()}°"
                    cityText.text = "БАРНАУЛ"
                    
                    // Меняем картинку
                    weatherIcon.setImageResource(getIconByCode(data.current.weatherCode))

                    // Прогноз
                    val sb = StringBuilder()
                    for (i in 0 until data.daily.dates.size) {
                        val date = data.daily.dates[i].split("-").drop(1).joinToString(".")
                        val tMax = data.daily.tempsMax[i].toInt()
                        val emoji = getEmojiByCode(data.daily.weatherCodes[i])
                        sb.append("$emoji  $date      —      $tMax°C\n")
                    }
                    forecastText.text = sb.toString()
                    
                } catch (e: Exception) {
                    Toast.makeText(this@MainActivity, "Ошибка сети", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun getIconByCode(code: Int): Int {
        return when (code) {
            0 -> R.drawable.sun
            1, 2, 3 -> R.drawable.cloud
            in 61..81 -> R.drawable.rain
            in 71..86 -> R.drawable.snow
            95, 96, 99 -> R.drawable.storm
            else -> R.drawable.cloud
        }
    }

    private fun getEmojiByCode(code: Int): String {
        return when (code) {
            0 -> "☀️"
            1, 2, 3 -> "☁️"
            in 61..81 -> "🌧️"
            in 71..86 -> "❄️"
            else -> "⛅"
        }
    }
}
