package com.azhar.travelbudy.data.repository

import com.azhar.travelbudy.data.model.Trip
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class TripRepository {

    private val firestore = FirebaseFirestore.getInstance()

    private val currentUserId: String?
        get() = FirebaseAuth.getInstance().currentUser?.uid

    fun getTrips(): Flow<List<Trip>> = callbackFlow {
        val userId = currentUserId ?: run {
            trySend(emptyList())
            return@callbackFlow
        }

        val listener = firestore
            .collection("users")
            .document(userId)
            .collection("trips")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val trips = snapshot?.documents?.mapNotNull {
                    it.toObject(Trip::class.java)?.copy(id = it.id)
                } ?: emptyList()

                trySend(trips)
            }

        awaitClose { listener.remove() }
    }

    fun addTrip(trip: Trip) {
        val userId = currentUserId ?: return
        firestore
            .collection("users")
            .document(userId)
            .collection("trips")
            .add(trip)
    }

    fun deleteTrip(tripId: String) {
        val userId = currentUserId ?: return
        firestore
            .collection("users")
            .document(userId)
            .collection("trips")
            .document(tripId)
            .delete()
    }
}
