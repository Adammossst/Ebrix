package com.adamchaniago0025.ebrix.api

import kotlinx.serialization.Serializable

@Serializable
data class BlokResponse(
    // Gunakan SerialName jika nama kunci di JSON berbeda dengan nama variabel
    val message: String? = null,
    val data: List<BlokItem>
)

@Serializable
data class BlokItem(
    val id_blok: Int,
    val nama_blok: String
)