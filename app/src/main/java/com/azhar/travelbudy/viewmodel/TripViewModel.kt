package com.azhar.travelbudy.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.azhar.travelbudy.data.model.Trip
import com.azhar.travelbudy.data.repository.TripRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TripViewModel : ViewModel() {

    private val repository = TripRepository()

    val trips: StateFlow<List<Trip>> =
        repository.getTrips()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                emptyList()
            )

    fun addTrip(
        name: String,
        destination: String,
        startDate: String,
        endDate: String,
        limitBudget: Double
    ) {
        viewModelScope.launch {
            repository.addTrip(
                Trip(
                    name = name,
                    destination = destination,
                    startDate = startDate,
                    endDate = endDate,
                    limitBudget = limitBudget
                )
            )
        }
    }

    fun deleteTrip(tripId: String) {
        viewModelScope.launch {
            repository.deleteTrip(tripId)
        }
    }
}
