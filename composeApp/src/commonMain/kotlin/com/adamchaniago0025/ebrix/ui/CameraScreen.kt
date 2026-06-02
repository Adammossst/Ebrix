package com.adamchaniago0025.ebrix.ui

import androidx.compose.runtime.Composable

@Composable
expect fun CameraScreen(
    onImageCaptured: (String) -> Unit,
    onCancel: () -> Unit
)