package com.sd.laborator.services

import com.sd.laborator.interfaces.LocationSearchInterface
import org.springframework.stereotype.Service
import java.net.URL
import org.json.JSONObject
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Service
class LocationSearchService : LocationSearchInterface {
    override fun getLocationCoordonates(locationName: String): Pair<Double,Double> ?{
        val encodedLocationName =
            URLEncoder.encode(locationName, StandardCharsets.UTF_8.toString())

        val locationSearchURL = URL(
            "https://geocoding-api.open-meteo.com/v1/search?name=$encodedLocationName&count=1&language=en&format=json"
        )

        val rawResponse: String = locationSearchURL.readText()

        // ✅ NU mai împachetăm manual JSON-ul
        val responseRootObject = JSONObject(rawResponse)

        val resultsArray = responseRootObject.optJSONArray("results") ?: return null

        if (resultsArray.length() == 0) return null

        val locationObject = resultsArray.getJSONObject(0)

        val latitude = locationObject.getDouble("latitude")
        val longitude = locationObject.getDouble("longitude")

        return Pair(latitude, longitude)
    }
}