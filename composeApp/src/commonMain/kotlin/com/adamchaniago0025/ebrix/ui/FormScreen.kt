package com.adamchaniago0025.ebrix.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.adamchaniago0025.ebrix.data.ScanData
import com.adamchaniago0025.ebrix.di.AppContainer
import com.adamchaniago0025.ebrix.model.GeoJsonFeature
import com.adamchaniago0025.ebrix.model.LahanGeoJsonFeature
import com.adamchaniago0025.ebrix.viewmodel.ScanViewModel
import kotlinx.coroutines.launch
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen(
    viewModel: ScanViewModel,
    userId: Int,
    imagePath: String?,
    latitude: String,
    longitude: String,
    brixResult: String,
    isProcessingImage: Boolean,
    onOpenCamera: () -> Unit,
    onRequestLocation: () -> Unit,
    onBack: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()

    var lahan by remember { mutableStateOf("") }
    var peta by remember { mutableStateOf("") }
    var idBlokTerdeteksi by remember { mutableStateOf("") }
    var brix by remember { mutableStateOf(brixResult) }
    var isLoading by remember { mutableStateOf(false) }

    var daftarLahanPoligon by remember {
        mutableStateOf<List<LahanGeoJsonFeature>>(emptyList())
    }

    var daftarBlokPoligon by remember {
        mutableStateOf<List<GeoJsonFeature>>(emptyList())
    }

    val greenColor = Color(0xFF059669)

    LaunchedEffect(Unit) {
        try {
            daftarLahanPoligon =
                AppContainer.apiService.getLahanList().features

            daftarBlokPoligon =
                AppContainer.apiService.getBlokList().features
        } catch (e: Exception) {
            peta = "Gagal memuat peta dari server"
        }
    }

    LaunchedEffect(brixResult) {
        if (brixResult.isNotBlank()) {
            brix = brixResult
        }
    }

    LaunchedEffect(latitude, longitude, daftarLahanPoligon, daftarBlokPoligon) {
        val lat = latitude.toDoubleOrNull()
        val lon = longitude.toDoubleOrNull()

        if (lat != null && lon != null) {
            val result = detectLahanAndBlok(
                currentLat = lat,
                currentLon = lon,
                daftarLahanPoligon = daftarLahanPoligon,
                daftarBlokPoligon = daftarBlokPoligon
            )

            lahan = result.namaLahan
            peta = result.namaBlok
            idBlokTerdeteksi = result.idBlok
        }
    }

    val isFormValid =
        idBlokTerdeteksi.isNotBlank() &&
                brix.isNotBlank() &&
                !isLoading &&
                !isProcessingImage &&
                imagePath != null

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Tambah Data")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = greenColor,
                    titleContentColor = Color.Black
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            OutlinedTextField(
                value = lahan,
                onValueChange = {},
                label = { Text("Lahan Otomatis dari GPS") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                enabled = false
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = peta,
                onValueChange = {},
                label = { Text("Petak Otomatis dari GPS") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                enabled = false
            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clickable(enabled = !isLoading && !isProcessingImage) {
                        onOpenCamera()
                        onRequestLocation()
                    }
                    .border(
                        width = 1.dp,
                        color = Color.Gray,
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (imagePath != null) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Foto berhasil diambil")
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(imagePath)
                    }

                    if (isProcessingImage) {
                        CircularProgressIndicator(color = greenColor)
                    }
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(48.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Ambil Foto Refraktometer",
                            color = Color.Gray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = brix,
                onValueChange = {
                    brix = it
                },
                label = {
                    Text("Brix Otomatis / Manual")
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = latitude,
                onValueChange = {},
                label = {
                    Text("Latitude")
                },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                enabled = false
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = longitude,
                onValueChange = {},
                label = {
                    Text("Longitude")
                },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                enabled = false
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedButton(
                    onClick = onBack,
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.Red
                    )
                ) {
                    Text("Batal")
                }

                Button(
                    enabled = isFormValid,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = greenColor,
                        disabledContainerColor = Color.LightGray
                    ),
                    onClick = {
                        coroutineScope.launch {
                            try {
                                isLoading = true

                                val timestamp =
                                    getCurrentTimestampText()

                                val namaLengkapHistory =
                                    if (lahan.isNotBlank()) "$lahan - $peta"
                                    else peta

                                val response =
                                    AppContainer.apiService.sendBrixData(
                                        idBlok = idBlokTerdeteksi,
                                        idUser = userId.toString(),
                                        latitude = latitude,
                                        longitude = longitude,
                                        nilaiBrix = brix,
                                        timestamp = timestamp,
                                        fotoBytes = readImageBytes(imagePath!!),
                                        fotoFileName = "foto_brix.jpg"
                                    )

                                val newData =
                                    ScanData(
                                        id = response.id_data,
                                        petak = namaLengkapHistory,
                                        imagePath = imagePath,
                                        brix = brix,
                                        lat = latitude,
                                        lon = longitude,
                                        timestamp = timestamp
                                    )

                                viewModel.addData(newData)
                                onBack()

                            } catch (e: Exception) {
                                brix = "Gagal menyimpan data"
                                e.printStackTrace()
                            } finally {
                                isLoading = false
                            }
                        }
                    }
                ) {
                    Text("Simpan")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

private data class DetectionResult(
    val namaLahan: String,
    val namaBlok: String,
    val idBlok: String
)

private fun detectLahanAndBlok(
    currentLat: Double,
    currentLon: Double,
    daftarLahanPoligon: List<LahanGeoJsonFeature>,
    daftarBlokPoligon: List<GeoJsonFeature>
): DetectionResult {
    var namaLahan = "Lahan Tidak Dikenali"
    var namaBlok = "Di luar area blok"
    var idBlok = ""

    for (feature in daftarLahanPoligon) {
        if (
            feature.geometry.type == "Polygon" &&
            feature.geometry.coordinates.isNotEmpty()
        ) {
            val polygon = feature.geometry.coordinates[0]

            if (isPointInPolygon(currentLat, currentLon, polygon)) {
                namaLahan = feature.properties.nama_lahan
                break
            }
        }
    }

    for (feature in daftarBlokPoligon) {
        if (
            feature.geometry.type == "Polygon" &&
            feature.geometry.coordinates.isNotEmpty()
        ) {
            val polygon = feature.geometry.coordinates[0]

            if (isPointInPolygon(currentLat, currentLon, polygon)) {
                namaBlok = feature.properties.nama_blok
                idBlok = feature.properties.id_blok.toString()
                break
            }
        }
    }

    return DetectionResult(
        namaLahan = namaLahan,
        namaBlok = namaBlok,
        idBlok = idBlok
    )
}

private fun isPointInPolygon(
    lat: Double,
    lon: Double,
    polygon: List<List<Double>>
): Boolean {
    var isInside = false
    var j = polygon.size - 1

    for (i in polygon.indices) {
        val polyLonI = polygon[i][0]
        val polyLatI = polygon[i][1]
        val polyLonJ = polygon[j][0]
        val polyLatJ = polygon[j][1]

        val intersect =
            ((polyLonI > lon) != (polyLonJ > lon)) &&
                    (
                            lat <
                                    (polyLatJ - polyLatI) *
                                    (lon - polyLonI) /
                                    (polyLonJ - polyLonI) +
                                    polyLatI
                            )

        if (intersect) {
            isInside = !isInside
        }

        j = i
    }

    return isInside
}

expect fun readImageBytes(
    imagePath: String
): ByteArray

expect fun getCurrentTimestampText(): String