package hannah.valencia.clima.Networking.Models.Responses

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    val name: String,
    val main: Main,
    val wind: Wind,
    val clouds: Clouds,
    val weather: List<Weather>
)

data class Main(
    val temp: Double,
    @SerializedName("feels_like") val feelsLike: Double,
    val humidity: Int,
    val pressure: Int
)

data class Wind(
    val speed: Double
)

data class Clouds(
    val all: Int
)

data class Weather(
    val main: String,
    val description: String,
    val icon: String
)
