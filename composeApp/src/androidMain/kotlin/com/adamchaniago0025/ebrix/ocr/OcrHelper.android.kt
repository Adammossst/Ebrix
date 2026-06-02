package com.adamchaniago0025.ebrix.ocr

actual class PlatformBitmap

actual fun recognizeTextWithCoordinates(
    bitmap: PlatformBitmap,
    onResult: (List<OcrNumber>) -> Unit,
    onError: (String) -> Unit
) {
    onError("OCR belum tersedia untuk iOS")
}