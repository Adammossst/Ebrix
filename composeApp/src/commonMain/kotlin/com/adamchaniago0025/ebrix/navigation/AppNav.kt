package com.adamchaniago0025.ebrix.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.adamchaniago0025.ebrix.di.AppContainer
import com.adamchaniago0025.ebrix.model.LoginRequest
import com.adamchaniago0025.ebrix.model.RegisterRequest
import com.adamchaniago0025.ebrix.ui.DetailScreen
import com.adamchaniago0025.ebrix.ui.ForgotPasswordScreen
import com.adamchaniago0025.ebrix.ui.FormScreen
import com.adamchaniago0025.ebrix.ui.HomeScreen
import com.adamchaniago0025.ebrix.ui.LoginScreen
import com.adamchaniago0025.ebrix.ui.RegisterScreen
import com.adamchaniago0025.ebrix.viewmodel.ScanViewModel
import io.ktor.client.plugins.ClientRequestException
import kotlinx.coroutines.launch

@Composable
fun AppNav(
    scanViewModel: ScanViewModel,
    isLoggedIn: Boolean,
    onSaveLogin: (Int) -> Unit,
    onLogout: () -> Unit
) {
    val navController = rememberNavController()
    val coroutineScope = rememberCoroutineScope()

    var loginError by remember {
        mutableStateOf<String?>(null)
    }

    NavHost(
        navController = navController,
        startDestination = if (isLoggedIn) "home" else "login"
    ) {
        composable("home") {
            HomeScreen(
                viewModel = scanViewModel,
                onAddClick = {
                    navController.navigate("form")
                },
                onItemClick = { id ->
                    navController.navigate("detail/$id")
                },
                onDeleteClick = { idData ->
                    scanViewModel.deleteData(idData)
                },
                onLogoutClick = {
                    onLogout()

                    navController.navigate("login") {
                        popUpTo("home") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("form") {
            FormScreen(
                viewModel = scanViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("detail/{id}") { backStack ->
            val id =
                backStack.arguments
                    ?.getString("id")
                    ?.toIntOrNull() ?: 0

            DetailScreen(
                viewModel = scanViewModel,
                id = id,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("login") {
            LoginScreen(
                errorMessage = loginError,
                onLoginClick = { email, password ->
                    coroutineScope.launch {
                        try {
                            val response =
                                AppContainer.authApi.login(
                                    LoginRequest(
                                        email = email,
                                        password = password
                                    )
                                )

                            loginError = null

                            val userId =
                                response.user?.id_user ?: -1

                            onSaveLogin(userId)

                            navController.navigate("home") {
                                popUpTo("login") {
                                    inclusive = true
                                }
                            }

                        } catch (e: ClientRequestException) {
                            loginError =
                                when (e.response.status.value) {
                                    401 -> "Email / Password salah"
                                    403 -> "Akun belum disetujui admin"
                                    else -> "Login gagal"
                                }

                        } catch (e: Exception) {
                            loginError = "Tidak dapat terhubung ke server"
                            e.printStackTrace()
                        }
                    }
                },
                onRegisterClick = {
                    navController.navigate("register")
                },
                onForgotPasswordClick = {
                    navController.navigate("forgot")
                }
            )
        }

        composable("register") {
            RegisterScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onRegisterClick = {
                        username,
                        email,
                        password,
                        nama,
                        nomorTelepon,
                        alamat ->

                    coroutineScope.launch {
                        try {
                            AppContainer.authApi.register(
                                RegisterRequest(
                                    username = username,
                                    email = email,
                                    password = password,
                                    nama = nama,
                                    nomor_telepon = nomorTelepon,
                                    alamat = alamat
                                )
                            )

                            navController.popBackStack()

                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
            )
        }

        composable("forgot") {
            ForgotPasswordScreen(
                onSendClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}