package com.adamchaniago0025.ebrix.model

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val message: String,
    val user: UserData? = null
)

@Serializable
data class UserData(
    val id_user: Int,
    val username: String,
    val email: String,
    val role: String
)