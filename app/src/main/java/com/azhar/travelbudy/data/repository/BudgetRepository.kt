package com.azhar.travelbudy.data.repository

import com.azhar.travelbudy.data.model.Budget
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

object BudgetRepository {

    private val _budgets = MutableStateFlow<List<Budget>>(emptyList())
    val budgets: StateFlow<List<Budget>> = _budgets.asStateFlow()

    fun addBudget(budget: Budget) {
        _budgets.value = _budgets.value + budget
    }

    fun updateBudget(updatedBudget: Budget) {
        _budgets.value = _budgets.value.map {
            if (it.id == updatedBudget.id) updatedBudget else it
        }
    }

    fun deleteBudget(budget: Budget) {
        _budgets.value = _budgets.value.filter {
            it.id != budget.id
        }
    }

    fun getBudgetsForTripFlow(tripId: String) =
        budgets.map { list ->
            list.filter { it.tripId == tripId }
        }
}
