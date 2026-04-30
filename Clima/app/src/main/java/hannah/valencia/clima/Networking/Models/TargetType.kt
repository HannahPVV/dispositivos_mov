package hannah.valencia.clima.Networking.Models

import org.json.JSONObject

/**
 * Interface para las peticiones
 */
interface TargetType {
    var url: String
    var method: HTTPMethod
    var encoding: Encoding
    var parameters: JSONObject?
}
