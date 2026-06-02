package com.adamchaniago0025.ebrix.location

import kotlinx.cinterop.ExperimentalForeignApi
import platform.CoreLocation.*
import platform.Foundation.NSObject

actual class LocationHelper {

    actual fun requestCurrentLocation(
        onSuccess: (LocationResult) -> Unit,
        onError: (String) -> Unit
    ) {
        val manager = CLLocationManager()

        manager.requestWhenInUseAuthorization()

        val location = manager.location

        if (location != null) {
            onSuccess(
                LocationResult(
                    latitude = location.coordinate.latitude.toString(),
                    longitude = location.coordinate.longitude.toString()
                )
            )
        } else {
            onError("Lokasi iOS belum tersedia")
        }
    }
}