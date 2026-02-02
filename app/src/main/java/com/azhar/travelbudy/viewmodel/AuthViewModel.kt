package com.azhar.travelbudy.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.azhar.travelbudy.auth.SignInState
import com.azhar.travelbudy.data.repository.AuthRepository

class AuthViewModel : ViewModel() {

    private val repo = AuthRepository()

    private val _state = MutableStateFlow(SignInState())
    val state = _state.asStateFlow()

    fun login(email: String, password: String) {
        repo.login(email, password) { success, error ->
            _state.value = SignInState(
                isSignInSuccessful = success,
                signInError = error
            )
        }
    }
}
