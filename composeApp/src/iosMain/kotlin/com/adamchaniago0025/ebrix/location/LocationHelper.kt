package com.adamchaniago0025.ebrix.location

data class LocationResult(
    val latitude: String,
    val longitude: String
)

expect class LocationHelper {
    fun requestCurrentLocation(
        onSuccess: (LocationResult) -> Unit,
        onError: (String) -> Unit
    )
}