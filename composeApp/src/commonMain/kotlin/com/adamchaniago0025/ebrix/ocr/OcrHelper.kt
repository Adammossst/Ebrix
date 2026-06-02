package com.adamchaniago0025.ebrix.ocr

data class OcrNumber(
    val value: Float,
    val centerY: Float
)

expect class PlatformBitmap

expect fun recognizeTextWithCoordinates(
    bitmap: PlatformBitmap,
    onResult: (List<OcrNumber>) -> Unit,
    onError: (String) -> Unit
)