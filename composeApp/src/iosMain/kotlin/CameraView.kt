package com.adamchaniago0025.ebrix.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import com.adamchaniago0025.ebrix.ui.com.adamchaniago0025.ebrix.PlatformFile

@Composable
actual fun CameraView(
    modifier: Modifier,
    onImageCaptured: (PlatformFile) -> Unit,
    onCancel: () -> Unit
) {
    // TODO: Implementasi kamera native iOS menggunakan UIKitView & AVFoundation
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Text("Kamera iOS belum diimplementasikan", color = Color.White)
    }
}