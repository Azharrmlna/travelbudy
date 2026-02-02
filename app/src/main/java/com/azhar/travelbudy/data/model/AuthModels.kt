package com.azhar.travelbudy.data.model


data class SignInResult(
    val user: AuthUser?,
    val errorMessage: String?
)

data class AuthUser(
    val userId: String,
    val username: String?,
    val profilePictureUrl: String?
)
