package com.unilocal.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.unilocal.app.ui.screens.*
import com.unilocal.app.ui.components.TopAppBar
import com.unilocal.app.ui.viewmodel.UniLocalViewModel

@Composable
fun UniLocalApp(
    viewModel: UniLocalViewModel,
    navController: NavHostController = rememberNavController()
) {
    val currentUser by viewModel.currentUser.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                currentUser = currentUser,
                onNavigate = { route -> navController.navigate(route) },
                onLogout = { 
                    viewModel.logout()
                    navController.navigate("home") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("home") {
                HomeScreen(
                    viewModel = viewModel,
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            
            composable("login") {
                LoginScreen(
                    viewModel = viewModel,
                    onNavigate = { route -> navController.navigate(route) },
                    onLoginSuccess = { user ->
                        if (user.role.name == "MODERATOR") {
                            navController.navigate("moderator_dashboard") {
                                popUpTo(0) { inclusive = true }
                            }
                        } else {
                            navController.navigate("home") {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    }
                )
            }
            
            composable("register") {
                RegisterScreen(
                    viewModel = viewModel,
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            
            composable("place_detail") {
                PlaceDetailScreen(
                    viewModel = viewModel,
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            
            composable("user_dashboard") {
                UserDashboardScreen(
                    viewModel = viewModel,
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            
            composable("moderator_dashboard") {
                ModeratorDashboardScreen(
                    viewModel = viewModel,
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            
            composable("create_place") {
                CreatePlaceScreen(
                    viewModel = viewModel,
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            
            composable("favorites") {
                FavoritesScreen(
                    viewModel = viewModel,
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            
            composable("forgot_password") {
                ForgotPasswordScreen(
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
        }
    }
}