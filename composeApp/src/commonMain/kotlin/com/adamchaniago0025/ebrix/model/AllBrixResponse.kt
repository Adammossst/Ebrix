package com.adamchaniago0025.ebrix.model

import kotlinx.serialization.Serializable

@Serializable
data class AllBrixResponse(
    val features: List<BrixFeature>
)

@Serializable
data class BrixFeature(
    val properties: BrixProperties
)

@Serializable
data class BrixProperties(
    val id_data: Int,
    val id_blok: Int? = null,
    val nilai_brix: Double,
    val foto: String? = null
)