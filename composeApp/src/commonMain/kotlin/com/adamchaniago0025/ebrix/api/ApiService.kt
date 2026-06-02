package com.adamchaniago0025.ebrix.api

import com.adamchaniago0025.ebrix.model.AllBrixResponse
import com.adamchaniago0025.ebrix.model.BlokResponse
import com.adamchaniago0025.ebrix.model.LahanResponse
import com.adamchaniago0025.ebrix.model.SubmitBrixResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.request.get
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders

class ApiService(
    private val client: HttpClient,
    private val baseUrl: String
) {

    suspend fun sendBrixData(
        idBlok: String,
        idUser: String,
        latitude: String,
        longitude: String,
        nilaiBrix: String,
        timestamp: String,
        fotoBytes: ByteArray,
        fotoFileName: String = "foto.jpg"
    ): SubmitBrixResponse {
        return client.submitFormWithBinaryData(
            url = "$baseUrl/data-brix",
            formData = formData {
                append("id_blok", idBlok)
                append("id_user", idUser)
                append("latitude", latitude)
                append("longitude", longitude)
                append("nilai_brix", nilaiBrix)
                append("timestamp", timestamp)

                append(
                    key = "foto",
                    value = fotoBytes,
                    headers = Headers.build {
                        append(HttpHeaders.ContentDisposition, "filename=\"$fotoFileName\"")
                        append(HttpHeaders.ContentType, "image/jpeg")
                    }
                )
            }
        ).body()
    }

    suspend fun getBlokList(): BlokResponse {
        return client.get("$baseUrl/blok").body()
    }

    suspend fun getLahanList(): LahanResponse {
        return client.get("$baseUrl/lahan").body()
    }

    suspend fun deleteBrixData(idData: Int) {
        client.delete("$baseUrl/data-brix/$idData")
    }

    suspend fun getAllBrixData(): AllBrixResponse {
        return client.get("$baseUrl/data-brix").body()
    }
}