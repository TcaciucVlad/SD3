package com.sd.laborator.interfaces

interface LocationSearchInterface {
    fun getLocationCoordonates(locationName: String): Pair<Double, Double>?
}