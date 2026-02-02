package com.azhar.travelbudy.viewmodel

import androidx.lifecycle.ViewModel
import com.azhar.travelbudy.data.model.Budget
import com.azhar.travelbudy.data.repository.BudgetRepository
import kotlinx.coroutines.flow.Flow

class BudgetViewModel : ViewModel() {

    private val repository = BudgetRepository

    fun addBudget(tripId: String, nama: String, amount: Double) {
        repository.addBudget(
            Budget(
                tripId = tripId,
                nama = nama,
                amount = amount
            )
        )
    }

    fun updateBudget(budget: Budget) = repository.updateBudget(budget)
    fun deleteBudget(budget: Budget) = repository.deleteBudget(budget)

    fun getBudgetsForTrip(tripId: String): Flow<List<Budget>> {
        return repository.getBudgetsForTripFlow(tripId)
    }
}
