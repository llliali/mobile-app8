package com.example.lab_23_24

import com.google.gson.annotations.SerializedName

// Модели данных для OpenWeatherMap
data class WeatherResponse(
    val list: List<ForecastItem>
)

data class ForecastItem(
    val dt: Long,
    val main: MainData,
    val weather: List<WeatherDescription>,
    @SerializedName("dt_txt") val dtTxt: String
)

data class MainData(
    val temp: Double,
    @SerializedName("temp_min") val tempMin: Double,
    @SerializedName("temp_max") val tempMax: Double
)

data class WeatherDescription(
    val main: String,
    val description: String,
    val icon: String
)

