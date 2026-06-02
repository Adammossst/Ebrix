package com.adamchaniago0025.ebrix.model

import kotlinx.serialization.Serializable

@Serializable
data class LahanResponse(
    val type: String,
    val features: List<LahanGeoJsonFeature>
)

@Serializable
data class LahanGeoJsonFeature(
    val type: String,
    val properties: LahanGeoJsonProperties,
    val geometry: LahanGeoJsonGeometry
)

@Serializable
data class LahanGeoJsonProperties(
    val id_lahan: Int,
    val nama_lahan: String
)

@Serializable
data class LahanGeoJsonGeometry(
    val type: String,

    // GeoJSON Polygon:
    // [[[longitude, latitude], ...]]
    val coordinates: List<List<List<Double>>>
)