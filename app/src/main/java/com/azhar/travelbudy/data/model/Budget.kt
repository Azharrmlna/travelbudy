package com.azhar.travelbudy.data.model

import java.util.UUID

data class Budget(
    val id: String = UUID.randomUUID().toString(),
    val tripId: String = "",
    val nama: String = "",
    val amount: Double = 0.0
)
