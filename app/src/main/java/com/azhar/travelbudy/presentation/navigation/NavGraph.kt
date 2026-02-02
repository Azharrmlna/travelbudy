package com.azhar.travelbudy.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.azhar.travelbudy.auth.GoogleAuthUiClient
import com.azhar.travelbudy.presentation.screen.*

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current.applicationContext

    val googleAuthUiClient = remember {
        GoogleAuthUiClient(context)
    }

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(
                googleAuthUiClient = googleAuthUiClient,
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable("home") {
            HomeScreen(
                onTripsClick = { navController.navigate("trips") }
            )
        }

        composable("trips") {
            TripScreen(
                navController = navController,
                onAddTripClick = { navController.navigate("addTrip") }
            )
        }

        composable("addTrip") {
            AddTripScreen(navController)
        }

        composable("budgets/{tripId}") { backStackEntry ->
            val tripId = backStackEntry.arguments?.getString("tripId") ?: return@composable
            BudgetScreen(
                navController = navController,
                tripId = tripId,
                onAddBudgetClick = {
                    navController.navigate("addBudget/$tripId")
                }
            )
        }

        composable("addBudget/{tripId}") { backStackEntry ->
            val tripId = backStackEntry.arguments?.getString("tripId") ?: return@composable
            AddBudgetScreen(
                navController = navController,
                tripId = tripId
            )
        }
    }
}
