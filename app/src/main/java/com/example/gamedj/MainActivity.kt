package com.example.gamedj

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gamedj.ui.controller.AuthViewModel
import com.example.gamedj.ui.controller.MainViewModel
import com.example.gamedj.ui.controller.PhotoViewModel
import com.example.gamedj.ui.screens.ForgotPasswordScreen
import com.example.gamedj.ui.screens.GameListScreen
import com.example.gamedj.ui.screens.LoginScreen
import com.example.gamedj.ui.screens.PhotoCaptureScreen
import com.example.gamedj.ui.screens.PhotoGalleryScreen
import com.example.gamedj.ui.screens.RegisterScreen
import com.example.gamedj.ui.theme.GameDjTheme

class MainActivity : ComponentActivity() {

    private val authVM: AuthViewModel by viewModels()
    private val mainVM: MainViewModel by viewModels()
    private val photoVM: PhotoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GameDjTheme {
                Surface(color = MaterialTheme.colorScheme.background) {

                    val nav = rememberNavController()
                    val userId by authVM.currentUserId.collectAsState()

                    LaunchedEffect(userId) {
                        if (userId != null) {
                            nav.navigate("home", popUpToRoot())
                        } else {
                            photoVM.clear()
                            nav.navigate("login", popUpToRoot())
                        }
                    }

                    NavHost(navController = nav, startDestination = "login") {

                        composable("login") {
                            LoginScreen(
                                vm = authVM,
                                onGoToRegister = { nav.navigate("register") },
                                onGoToForgot = { nav.navigate("forgot") }
                            )
                        }

                        composable("register") {
                            RegisterScreen(
                                vm = authVM,
                                onGoToLogin = { nav.popBackStack() }
                            )
                        }

                        composable("forgot") {
                            ForgotPasswordScreen(
                                vm = authVM,
                                onBackToLogin = { nav.popBackStack() }
                            )
                        }

                        composable("home") {
                            val uid = userId ?: return@composable
                            GameListScreen(
                                vm = mainVM,
                                userId = uid,
                                onLogout = { authVM.logout() },
                                onOpenCamera = { nav.navigate("photoCapture") },
                                onOpenGallery = { nav.navigate("photoGallery") }
                            )
                        }

                        composable("photoCapture") {
                            PhotoCaptureScreen(
                                photoVm = photoVM,
                                onBack = { nav.popBackStack() }
                            )
                        }

                        composable("photoGallery") {
                            PhotoGalleryScreen(
                                photoVm = photoVM,
                                onBack = { nav.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun popUpToRoot(): NavOptionsBuilder.() -> Unit = {
    popUpTo(0) { inclusive = true }
    launchSingleTop = true
}



