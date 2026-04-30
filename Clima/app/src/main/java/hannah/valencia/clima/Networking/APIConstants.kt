package hannah.valencia.clima.Networking

/**
 * Constantes de la API
 */
object APIConstants {
    // Main server
    const val MAIN_SERVER = "https://api.openweathermap.org/data/2.5/"

    // API Key proporcionada en el ejemplo de Swift
    const val API_KEY = "f94944b51f39084eb06c09878700090f"

    // Endpoints
    object EndPoints {
        const val GET_WEATHER = "weather"
        const val GET_FORECAST = "forecast"
    }

    // Coordenadas fijas del ejemplo de Swift
    const val LAT = 20.5888
    const val LON = -100.3899
}
