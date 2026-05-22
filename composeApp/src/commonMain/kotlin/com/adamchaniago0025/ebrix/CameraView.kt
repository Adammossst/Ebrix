package com.adamchaniago0025.ebrix.ui.com.adamchaniago0025.ebrix

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// Representasi file abstrak multiplatform (bisa berupa path string atau wrapper)
data class PlatformFile(val path: String)

@Composable
expect fun CameraView(
    modifier: Modifier,
    onImageCaptured: (PlatformFile) -> Unit,
    onCancel: () -> Unit
)