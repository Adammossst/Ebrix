package com.adamchaniago0025.ebrix.model

import kotlinx.serialization.Serializable

@Serializable
data class BlokResponse(
    val type: String,
    val features: List<GeoJsonFeature>
)

@Serializable
data class GeoJsonFeature(
    val type: String,
    val properties: GeoJsonProperties,
    val geometry: GeoJsonGeometry
)

@Serializable
data class GeoJsonProperties(
    val id_blok: Int,
    val id_lahan: Int,
    val nama_blok: String,
    val rata_brix: Double
)

@Serializable
data class GeoJsonGeometry(
    val type: String,

    // GeoJSON polygon coordinates:
    // [[[lon, lat], [lon, lat], ...]]
    val coordinates: List<List<List<Double>>>
)