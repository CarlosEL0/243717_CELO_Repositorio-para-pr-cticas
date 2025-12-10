package com.carlose.examen_practico_u3.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.carlose.examen_practico_u3.ui.screens.*
import com.carlose.examen_practico_u3.viewmodel.MainViewModel

@Composable
fun AppNavigation(viewModel: MainViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "loading") {
        composable("loading") {
            LoadingScreen(onTimeout = {
                navController.navigate("home") {
                    popUpTo("loading") { inclusive = true }
                }
            })
        }
        composable("home") {
            HomeScreen(
                viewModel = viewModel,
                onNavigateToDetail = { navController.navigate("detail") },
                onNavigateToFavorites = { navController.navigate("favorites") }
            )
        }
        composable("detail") {
            DetailScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable("favorites") {
            FavoritesScreen(
                viewModel = viewModel,
                onNavigateToDetail = { navController.navigate("detail") },
                onBack = { navController.popBackStack() }
            )
        }
    }
}