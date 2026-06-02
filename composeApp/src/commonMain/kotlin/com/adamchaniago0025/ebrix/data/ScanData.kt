package com.adamchaniago0025.ebrix.data

data class ScanData(
    val id: Int,
    val petak: String,
    val imagePath: String? = null,
    val brix: String,
    val lat: String,
    val lon: String,
    val timestamp: String
)