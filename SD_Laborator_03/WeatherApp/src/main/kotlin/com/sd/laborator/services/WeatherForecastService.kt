package com.sd.laborator.services

import com.sd.laborator.interfaces.WeatherForecastInterface
import com.sd.laborator.pojo.WeatherForecastData
import org.json.JSONObject
import org.springframework.stereotype.Service
import java.net.URL
import kotlin.math.roundToInt

@Service
class WeatherForecastService (private val timeService: TimeService) : WeatherForecastInterface {
    override fun getForecastData(latitude: Double, longitude: Double): WeatherForecastData {

        val forecastDataURL = URL(
            "https://api.open-meteo.com/v1/forecast?latitude=$latitude&longitude=$longitude&current_weather=true"
        )

        val rawResponse: String = forecastDataURL.readText()

        val responseRootObject = JSONObject(rawResponse)
        val currentWeather = responseRootObject.getJSONObject("current_weather")

        return WeatherForecastData(
            location = "Custom location",
            date = timeService.getCurrentTime(),
            weatherState = currentWeather.getInt("weathercode").toString(),
            weatherStateIconURL = "",
            windDirection = currentWeather.getInt("winddirection").toString(),
            windSpeed = currentWeather.getDouble("windspeed").roundToInt(),
            minTemp = 0,
            maxTemp = 0,
            currentTemp = currentWeather.getDouble("temperature").roundToInt(),
            humidity = 0
        )
    }
}