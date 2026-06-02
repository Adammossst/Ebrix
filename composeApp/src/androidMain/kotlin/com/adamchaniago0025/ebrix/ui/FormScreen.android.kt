package com.adamchaniago0025.ebrix.ui

import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

actual fun readImageBytes(
    imagePath: String
): ByteArray {
    return File(imagePath).readBytes()
}

actual fun getCurrentTimestampText(): String {
    return SimpleDateFormat(
        "dd/MM/yyyy HH:mm:ss",
        Locale.getDefault()
    ).format(Date())
}