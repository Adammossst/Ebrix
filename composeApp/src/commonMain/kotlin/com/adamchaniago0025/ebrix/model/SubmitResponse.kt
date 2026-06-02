package com.adamchaniago0025.ebrix.model

import kotlinx.serialization.Serializable

@Serializable
data class SubmitBrixResponse(
    val message: String = "",
    val id_data: Int = 0,
    val url_foto: String? = null
)