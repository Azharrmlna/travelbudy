package com.azhar.travelbudy.presentation.screen.trip

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.azhar.travelbudy.data.model.Trip

@Composable
fun TripListScreen(
    modifier: Modifier = Modifier,
    trips: List<Trip>,
    onTripSelected: (String) -> Unit,
    onAddBudget: (String) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(trips) { trip ->
            TripCardItem(
                trip = trip,
                onViewBudget = { onTripSelected(trip.id) },
                onAddBudget = { onAddBudget(trip.id) }
            )
        }
    }
}

@Composable
private fun TripCardItem(
    trip: Trip,
    onViewBudget: () -> Unit,
    onAddBudget: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(trip.name, style = MaterialTheme.typography.titleMedium)
            Text(trip.destination, style = MaterialTheme.typography.bodyMedium)
            Text("${trip.startDate} - ${trip.endDate}", style = MaterialTheme.typography.bodySmall)

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(onClick = onAddBudget, modifier = Modifier.weight(1f)) {
                    Text("Add Budget")
                }

                Button(onClick = onViewBudget, modifier = Modifier.weight(1f)) {
                    Text("Detail")
                }
            }
        }
    }
}
