package hannah.valencia.clima.Networking.Models

import com.android.volley.Request.Method

/**
 * Method de petición
 */
enum class HTTPMethod(val rawValue: Int) {
    GET(Method.GET),
    HEAD(Method.HEAD),
    POST(Method.POST),
    PUT(Method.PUT),
    PATCH(Method.PATCH),
    DELETE(Method.DELETE)
}
