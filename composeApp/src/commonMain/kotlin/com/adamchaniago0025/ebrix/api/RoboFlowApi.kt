package com.adamchaniago0025.ebrix.api

import androidx.compose.ui.autofill.ContentType
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import kotlinx.serialization.json.*
import io.ktor.http.*
import io.ktor.util.*

class RoboflowService(private val client: HttpClient) {

    suspend fun getBrixYCoordinate(imageBytes: ByteArray): Float? {
        return try {
            // Encode Base64 (Ktor punya fungsi bawaan encodeBase64)
            val base64Image = imageBytes.encodeBase64()

            // URL Endpoint
            val url = "https://serverless.roboflow.com/e-brix-project/3?api_key=wQRsBNnFlhCRhbFyevOY&confidence=15"

            // Melakukan Request
            val response: HttpResponse = client.post(url) {
                setBody(base64Image)
                contentType(ContentType.Application.FormUrlEncoded)
            }

            if (response.status.isSuccess()) {
                val responseData = response.bodyAsText()

                // Parsing JSON menggunakan kotlinx-serialization
                val json = Json.parseToJsonElement(responseData).jsonObject
                val predictions = json["predictions"]?.jsonArray

                if (predictions != null && predictions.isNotEmpty()) {
                    // Ambil koordinat 'y' dari prediksi pertama
                    val firstPrediction = predictions[0].jsonObject
                    val yCenter = firstPrediction["y"]?.jsonPrimitive?.float

                    yCenter
                } else {
                    null
                }
            } else {
                null
            }
        } catch (e: Exception) {
            println("ROBOFLOW_API Error: ${e.message}")
            null
        }
    }
}