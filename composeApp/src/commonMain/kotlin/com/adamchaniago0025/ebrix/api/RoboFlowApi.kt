package com.adamchaniago0025.ebrix.api

import android.graphics.Bitmap
import android.util.Base64
import android.util.Log
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.io.ByteArrayOutputStream
import kotlin.io.encoding.Base64

suspend fun getBrixYCoordinateFromRoboflow(
    bitmap: Bitmap
): Float? = withContext(Dispatchers.IO) {
    try {
        val outputStream = ByteArrayOutputStream()

        bitmap.compress(
            Bitmap.CompressFormat.JPEG,
            100,
            outputStream
        )

        val base64Image = Base64.encodeToString(
            outputStream.toByteArray(),
            Base64.NO_WRAP
        )

        val client = HttpClientFactory.create()

        val url = "25 6e=15"

        val response = client.post(url) {
            contentType(ContentType.Application.FormUrlEncoded)
            setBody(base64Image)
        }

        val responseData = response.bodyAsText()

        Log.d("ROBOFLOW_API", "Response Body: $responseData")

        val jsonObject = Json.parseToJsonElement(responseData).jsonObject
        val predictions = jsonObject["predictions"]?.jsonArray

        if (!predictions.isNullOrEmpty()) {
            val firstPrediction = predictions[0].jsonObject
            val yCenter = firstPrediction["y"]
                ?.jsonPrimitive
                ?.content
                ?.toFloatOrNull()

            return@withContext yCenter
        } else {
            Log.d("ROBOFLOW_API", "0 predictions: Garis batas tidak ditemukan")
        }

    } catch (e: Exception) {
        e.printStackTrace()
        Log.e("ROBOFLOW_API", "Crash di API: ${e.message}")
    }

    return@withContext null
}