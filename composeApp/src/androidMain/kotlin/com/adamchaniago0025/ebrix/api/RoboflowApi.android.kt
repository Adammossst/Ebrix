package com.adamchaniago0025.ebrix.api

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import android.util.Log
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.io.ByteArrayOutputStream

actual suspend fun getBrixYCoordinateFromRoboflow(
    imagePath: String
): Float? = withContext(Dispatchers.IO) {
    try {
        val bitmap =
            BitmapFactory.decodeFile(imagePath)
                ?: return@withContext null

        val outputStream = ByteArrayOutputStream()

        bitmap.compress(
            Bitmap.CompressFormat.JPEG,
            100,
            outputStream
        )

        val base64Image =
            Base64.encodeToString(
                outputStream.toByteArray(),
                Base64.NO_WRAP
            )

        val url =
            "https://detect.roboflow.com/e-brix-project/3?api_key=API_KEY_KAMU"

        val response =
            HttpClientFactory.create().post(url) {
                contentType(ContentType.Application.FormUrlEncoded)
                setBody(base64Image)
            }

        val responseData =
            response.bodyAsText()

        Log.d("ROBOFLOW_API", "Response Body: $responseData")

        val jsonObject =
            Json.parseToJsonElement(responseData).jsonObject

        val predictions =
            jsonObject["predictions"]?.jsonArray

        if (!predictions.isNullOrEmpty()) {
            val firstPrediction =
                predictions[0].jsonObject

            return@withContext firstPrediction["y"]
                ?.jsonPrimitive
                ?.content
                ?.toFloatOrNull()
        }

        Log.d("ROBOFLOW_API", "0 predictions: Garis batas tidak ditemukan")

    } catch (e: Exception) {
        e.printStackTrace()
        Log.e("ROBOFLOW_API", "Crash di API: ${e.message}")
    }

    return@withContext null
}