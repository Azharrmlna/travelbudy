package com.azhar.travelbudy.presentation.screen

import android.app.Activity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.azhar.travelbudy.auth.GoogleAuthUiClient

@Composable
fun LoginScreen(
    googleAuthUiClient: GoogleAuthUiClient,
    onLoginSuccess: () -> Unit
) {
    var loading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode != Activity.RESULT_OK) {
            errorMessage = "Login dibatalkan"
            return@rememberLauncherForActivityResult
        }

        val data = result.data
        if (data == null) {
            errorMessage = "Data login kosong"
            return@rememberLauncherForActivityResult
        }

        loading = true
        googleAuthUiClient.signInWithIntent(data) { success, error ->
            loading = false
            if (success) onLoginSuccess()
            else errorMessage = error ?: "Login gagal"
        }
    }

    Box(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            if (loading) {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(16.dp))
            }

            Button(
                enabled = !loading,
                onClick = {
                    launcher.launch(googleAuthUiClient.getSignInIntent())
                }
            ) {
                Text("Login dengan Google")
            }

            errorMessage?.let {
                Spacer(modifier = Modifier.height(12.dp))
                Text(it, color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
