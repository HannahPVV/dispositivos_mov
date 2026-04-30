package hannah.valencia.clima.scenes.home.viewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import hannah.valencia.clima.R
import hannah.valencia.clima.Networking.APIConstants
import hannah.valencia.clima.Networking.Models.AnahuacAPI
import hannah.valencia.clima.Networking.Models.Encoding
import hannah.valencia.clima.Networking.Models.HTTPMethod
import hannah.valencia.clima.Networking.RequestListener
import hannah.valencia.clima.Networking.RequestManager
import hannah.valencia.clima.Networking.Models.Responses.ForecastResponse
import hannah.valencia.clima.Networking.Models.Responses.WeatherResponse
import hannah.valencia.clima.scenes.base.BaseActivity
import hannah.valencia.clima.scenes.home.model.ForecastModel
import hannah.valencia.clima.scenes.home.model.HomeModel

class HomeViewModel(val context: Context, val activity: BaseActivity) : ViewModel() {
    private val TAG = "HomeViewModel"
    private val model = HomeModel()
    private val requestManager = RequestManager(context)

    init {
        // Al iniciar, cargamos tanto el clima actual como el pronóstico usando coordenadas
        fetchWeather()
        fetchForecast()
    }

    val name: LiveData<String> get() = this.model.name
    val temp: LiveData<String> get() = this.model.temp
    val forecastList: LiveData<List<ForecastModel>> get() = this.model.forecastList
    val humidity: LiveData<String> get() = this.model.humidity
    val wind: LiveData<String> get() = this.model.wind
    val uvIndex: LiveData<String> get() = this.model.uvIndex
    val precipitation: LiveData<String> get() = this.model.precipitation
    val feelsLike: LiveData<String> get() = this.model.feelsLike

    fun fetchWeather() {
        // Usamos lat y lon como en el ejemplo de Swift
        val url = "${APIConstants.MAIN_SERVER}${APIConstants.EndPoints.GET_WEATHER}" +
                "?lat=${APIConstants.LAT}&lon=${APIConstants.LON}" +
                "&units=metric&lang=es&appid=${APIConstants.API_KEY}"
        
        val target = AnahuacAPI(url, HTTPMethod.GET, Encoding.URL, null)

        requestManager.request(target, false, object : RequestListener {
            override fun onResponse(response: String) {
                try {
                    val weatherData = Gson().fromJson(response, WeatherResponse::class.java)
                    updateCurrentWeatherUI(weatherData)
                } catch (e: Exception) {
                    Log.e(TAG, "Error parsing Weather: ${e.message}")
                }
            }
            override fun onError(error: String) {
                Log.e(TAG, "Error fetching weather: $error")
            }
        })
    }

    fun fetchForecast() {
        // Endpoint de pronóstico con las mismas coordenadas
        val url = "${APIConstants.MAIN_SERVER}${APIConstants.EndPoints.GET_FORECAST}" +
                "?lat=${APIConstants.LAT}&lon=${APIConstants.LON}" +
                "&units=metric&lang=es&appid=${APIConstants.API_KEY}"
        
        val target = AnahuacAPI(url, HTTPMethod.GET, Encoding.URL, null)

        requestManager.request(target, false, object : RequestListener {
            override fun onResponse(response: String) {
                try {
                    val forecastData = Gson().fromJson(response, ForecastResponse::class.java)
                    updateForecastUI(forecastData)
                } catch (e: Exception) {
                    Log.e(TAG, "Error parsing Forecast: ${e.message}")
                }
            }
            override fun onError(error: String) {
                Log.e(TAG, "Error fetching forecast: $error")
            }
        })
    }

    private fun updateCurrentWeatherUI(data: WeatherResponse) {
        this.model.name.postValue(data.name)
        this.model.temp.postValue("${data.main.temp.toInt()}°")
        this.model.humidity.postValue("${data.main.humidity} %")
        this.model.wind.postValue("${data.wind.speed} km/h")
        this.model.feelsLike.postValue("${data.main.feelsLike.toInt()}°")
        this.model.precipitation.postValue("${data.clouds.all} %")
        this.model.uvIndex.postValue("N/A")
    }

    private fun updateForecastUI(data: ForecastResponse) {
        // Mapeamos los elementos del pronóstico (vienen de 3 en 3 horas)
        val items = data.list.take(8).map { item ->
            // Extraemos la hora del texto "2023-10-27 15:00:00" -> "15:00"
            val hourFull = item.dtTxt.substring(11, 16)
            ForecastModel(
                hour = hourFull,
                temp = item.main.temp.toInt(),
                iconRes = R.drawable.ic_viento // Podrías mapear iconos según item.weather[0].icon
            )
        }
        this.model.forecastList.postValue(items)
    }
}
