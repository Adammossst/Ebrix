package com.adamchaniago0025.ebrix.di

import com.adamchaniago0025.ebrix.api.ApiService
import com.adamchaniago0025.ebrix.api.AuthApi
import com.adamchaniago0025.ebrix.api.HttpClientFactory

object AppContainer {

    private const val BASE_URL =
        "https://xstn26ck-3000.asse.devtunnels.ms/"

    private val client =
        HttpClientFactory.create()

    val apiService by lazy {
        ApiService(
            client = client,
            baseUrl = BASE_URL
        )
    }

    val authApi by lazy {
        AuthApi(
            client = client,
            baseUrl = BASE_URL
        )
    }
}