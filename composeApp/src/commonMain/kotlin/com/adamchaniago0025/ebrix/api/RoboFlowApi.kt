package com.adamchaniago0025.ebrix.api

expect suspend fun getBrixYCoordinateFromRoboflow(
    imagePath: String
): Float?