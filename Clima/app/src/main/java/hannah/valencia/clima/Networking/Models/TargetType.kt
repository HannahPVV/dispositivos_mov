package hannah.valencia.clima.Networking.Models

import org.json.JSONObject

/**
 * Clase sellada para las peticiones
 */
interface TargetType {
    var url: String
    var method: HTTPMethod
    var encoding: Encoding // Asegúrate de que esta línea exista
    var parameters: JSONObject?
}
