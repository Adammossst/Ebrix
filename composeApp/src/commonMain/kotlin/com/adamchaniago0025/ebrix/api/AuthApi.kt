package com.adamchaniago0025.ebrix.api

import com.adamchaniago0025.ebrix.model.LoginRequest
import com.adamchaniago0025.ebrix.model.LoginResponse
import com.adamchaniago0025.ebrix.model.RegisterRequest
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthApi(
    private val client: HttpClient,
    private val baseUrl: String
) {

    suspend fun login(
        request: LoginRequest
    ): LoginResponse {
        return client.post("$baseUrl/auth/login") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    suspend fun register(
        request: RegisterRequest
    ): LoginResponse {
        return client.post("$baseUrl/auth/register") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }
}