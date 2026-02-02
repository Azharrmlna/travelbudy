package com.azhar.travelbudy.data.model

import java.util.UUID

data class Trip(
    val id: String = UUID.randomUUID().toString(),
    val name: String = "",
    val destination: String = "",
    val startDate: String = "",
    val endDate: String = "",
    val limitBudget: Double = 0.0
)
