package com.azhar.travelbudy.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.azhar.travelbudy.data.model.Budget
import com.azhar.travelbudy.viewmodel.BudgetViewModel
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BudgetScreen(
    navController: NavController,
    tripId: String,
    viewModel: BudgetViewModel = viewModel(),
    onAddBudgetClick: () -> Unit
) {
    val budgets by viewModel
        .getBudgetsForTrip(tripId)
        .collectAsState(initial = emptyList())

    // 🔥 LIMIT BUDGET (sementara, nanti ambil dari Trip)
    val limitBudget = 10_000_000.0

    val totalBudget = budgets.sumOf { it.amount }
    val sisaBudget = limitBudget - totalBudget

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Budget Trip", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(12.dp))

        // 🔥 TOTAL + SISA CARD
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Total Budget Terpakai")
                Text(
                    "Rp ${formatRupiah(totalBudget)}",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Sisa Budget")
                Text(
                    "Rp ${formatRupiah(sisaBudget.coerceAtLeast(0.0))}",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (sisaBudget < 0)
                        MaterialTheme.colorScheme.error
                    else
                        MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (budgets.isEmpty()) {
            Text("Belum ada budget")
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(budgets) { budget ->
                    BudgetItem(
                        budget = budget,
                        onEdit = { viewModel.updateBudget(it) },
                        onDelete = { viewModel.deleteBudget(it) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onAddBudgetClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah Budget")
        }
    }
}

@Composable
fun BudgetItem(
    budget: Budget,
    onEdit: (Budget) -> Unit,
    onDelete: (Budget) -> Unit
) {
    var isEditing by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    var editedNama by remember { mutableStateOf(budget.nama) }
    var editedAmount by remember { mutableStateOf(budget.amount.toString()) }

    // 🔥 CONFIRM DELETE
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Hapus Budget") },
            text = { Text("Budget ini akan dihapus permanen") },
            confirmButton = {
                TextButton(onClick = {
                    onDelete(budget)
                    showDeleteDialog = false
                }) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            if (isEditing) {

                OutlinedTextField(
                    value = editedNama,
                    onValueChange = { editedNama = it },
                    label = { Text("Nama Budget") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = editedAmount,
                    onValueChange = { editedAmount = it },
                    label = { Text("Jumlah") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row {
                    Button(onClick = {
                        onEdit(
                            budget.copy(
                                nama = editedNama,
                                amount = editedAmount.toDoubleOrNull() ?: budget.amount
                            )
                        )
                        isEditing = false
                    }) {
                        Text("Simpan")
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    OutlinedButton(onClick = { isEditing = false }) {
                        Text("Batal")
                    }
                }

            } else {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(budget.nama, style = MaterialTheme.typography.titleMedium)
                        Text(
                            "Rp ${formatRupiah(budget.amount)}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    Row {
                        IconButton(onClick = { isEditing = true }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit")
                        }
                        IconButton(onClick = { showDeleteDialog = true }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete")
                        }
                    }
                }
            }
        }
    }
}

/**
 * FORMAT RUPIAH: 6.666.666,66
 */
fun formatRupiah(amount: Double): String {
    val symbols = DecimalFormatSymbols(Locale("id", "ID")).apply {
        groupingSeparator = '.'
        decimalSeparator = ','
    }
    val formatter = DecimalFormat("#,##0.00", symbols)
    return formatter.format(amount)
}
