package hannah.valencia.clima.Networking.Models

import org.json.JSONObject

/**
 * Modelo para las peticiones
 */
open class AnahuacAPI(
    override var url: String,
    override var method: HTTPMethod,
    override var encoding: Encoding,
    override var parameters: JSONObject?
) : TargetType
