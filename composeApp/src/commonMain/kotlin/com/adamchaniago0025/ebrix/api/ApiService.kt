package com.adamchaniago0025.ebrix.api

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.request.forms.*
import io.ktor.http.*
import kotlinx.serialization.Serializable

class ApiService(private val client: HttpClient) {

    suspend fun sendBrixData(
        idBlok: String,
        latitude: String,
        longitude: String,
        nilaiBrix: String,
        timestamp: String,
        imageBytes: ByteArray, // Gunakan ByteArray untuk foto agar kompatibel multiplatform
        fileName: String
    ) {
        client.post("data-brix") {
            setBody(MultiPartFormDataContent(
                formData {
                    append("id_blok", idBlok)
                    append("latitude", latitude)
                    append("longitude", longitude)
                    append("nilai_brix", nilaiBrix)
                    append("timestamp", timestamp)
                    append("foto", imageBytes, Headers.build {
                        append(HttpHeaders.ContentType, "image/jpeg")
                        append(HttpHeaders.ContentDisposition, "filename=\"$fileName\"")
                    })
                }
            ))
        }
    }

    suspend fun getBlokList(): BlokResponse {
        return client.get("blok").body()
    }
}

@Serializable
data class BlokResponse(
    val data: List<BlokItem> // Sesuaikan dengan struktur JSON Anda
)

@Serializable
data class BlokItem(
    val id: Int,
    val nama: String
)