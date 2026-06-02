package com.adamchaniago0025.ebrix.model

import kotlinx.serialization.Serializable

@Serializable
data class RegisterRequest(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val nama: String = "",
    val nomor_telepon: String = "",
    val alamat: String = ""
)