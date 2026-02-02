package com.azhar.travelbudy.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.azhar.travelbudy.presentation.screen.trip.TripListScreen
import com.azhar.travelbudy.viewmodel.TripViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TripScreen(
    navController: NavController,
    onAddTripClick: () -> Unit,
    viewModel: TripViewModel = viewModel()
) {
    val trips by viewModel.trips.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Trips") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddTripClick) {
                Icon(Icons.Default.Add, contentDescription = "Add Trip")
            }
        }
    ) { padding ->

        if (trips.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Belum ada trip", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Tap + untuk menambahkan trip")
                }
            }
        } else {
            TripListScreen(
                modifier = Modifier.padding(padding),
                trips = trips,
                onTripSelected = { tripId -> navController.navigate("budgets/$tripId") },
                onAddBudget = { tripId -> navController.navigate("addBudget/$tripId") }
            )
        }
    }
}
