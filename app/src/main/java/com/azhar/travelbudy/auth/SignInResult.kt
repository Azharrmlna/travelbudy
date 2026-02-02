package com.azhar.travelbudy.auth

import com.google.firebase.auth.FirebaseUser

data class SignInResult(
    val data: FirebaseUser?,
    val errorMessage: String?
)
