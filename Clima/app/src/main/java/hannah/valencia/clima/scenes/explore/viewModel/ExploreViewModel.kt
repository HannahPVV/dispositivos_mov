package hannah.valencia.clima.scenes.explore.viewModel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import hannah.valencia.clima.Networking.APIConstants
import hannah.valencia.clima.Networking.Models.AnahuacAPI
import hannah.valencia.clima.Networking.Models.Encoding
import hannah.valencia.clima.Networking.Models.HTTPMethod
import hannah.valencia.clima.Networking.Models.Responses.WeatherResponse
import hannah.valencia.clima.Networking.Models.TargetType
import hannah.valencia.clima.Networking.RequestManager
import hannah.valencia.clima.scenes.explore.model.LocationModel
import hannah.valencia.clima.scenes.explore.model.WeatherType
import hannah.valencia.clima.Networking.RequestListener

class ExploreViewModel(context: Context) : ViewModel() {

    private val requestManager = RequestManager(context)
    private val _locations = MutableLiveData<List<LocationModel>>(emptyList())
    val locations: LiveData<List<LocationModel>> = _locations

    // Error por si la ciudad no existe
    val errorMessage = MutableLiveData<String>()

    init {
        _locations.value = emptyList() // Empieza vacío
    }

    fun addLocation(city: String) {
        // Usamos el TargetType que definiste para buscar por ciudad
        // Nota: Asegúrate que TargetType tenga el caso GetWeatherByCity como vimos antes
        val target = AnahuacAPI(
            url = "${APIConstants.MAIN_SERVER}${APIConstants.EndPoints.GET_WEATHER}?q=$city&appid=${APIConstants.API_KEY}&units=metric&lang=es",
            method = HTTPMethod.GET,
            encoding = Encoding.JSON, // O el que uses en tu proyecto
            parameters = null
        )

        requestManager.request(target, false, object : RequestListener {
            override fun onResponse(response: String) {
                try {
                    // Convertimos el JSON que llega en el WeatherResponse que ya tenías
                    val weatherData = Gson().fromJson(response, WeatherResponse::class.java)

                    // Convertimos la respuesta de la API a tu modelo de la lista
                    val newLocation = LocationModel(
                        city = weatherData.name,
                        temperature = weatherData.main.temp.toInt(),
                        weather = mapWeatherToType(weatherData.weather.firstOrNull()?.main ?: "")
                    )

                    // Actualizamos la lista en el hilo principal
                    val currentList = _locations.value ?: emptyList()
                    _locations.postValue(currentList + newLocation)

                } catch (e: Exception) {
                    errorMessage.postValue("Error al procesar datos")
                }
            }

            override fun onError(error: String) {
                errorMessage.postValue("No se encontró la ciudad: $city")
            }
        })
    }

    // Función auxiliar para mapear el string de la API a tu Enum
    private fun mapWeatherToType(apiWeather: String): WeatherType {
        return when (apiWeather.lowercase()) {
            "clouds" -> WeatherType.CLOUDY
            "rain", "drizzle", "thunderstorm" -> WeatherType.RAINY
            "snow" -> WeatherType.SNOWY
            "clear" -> WeatherType.SUNNY
            else -> WeatherType.SUNNY
        }
    }
}