package com.azhar.travelbudy.auth

import android.content.Context
import android.content.Intent
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider

class GoogleAuthUiClient(context: Context) {

    private val appContext = context.applicationContext
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val googleSignInClient: GoogleSignInClient

    init {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(
                appContext.getString(
                    appContext.resources.getIdentifier(
                        "default_web_client_id",
                        "string",
                        appContext.packageName
                    )
                )
            )
            .requestEmail()
            .build()

        googleSignInClient = GoogleSignIn.getClient(appContext, gso)
    }

    fun getSignInIntent(): Intent = googleSignInClient.signInIntent

    fun signInWithIntent(
        intent: Intent,
        onResult: (Boolean, String?) -> Unit
    ) {
        GoogleSignIn.getSignedInAccountFromIntent(intent)
            .addOnSuccessListener { account ->
                val idToken = account.idToken
                if (idToken == null) {
                    onResult(false, "ID Token null")
                    return@addOnSuccessListener
                }

                val credential = GoogleAuthProvider.getCredential(idToken, null)
                auth.signInWithCredential(credential)
                    .addOnSuccessListener { onResult(true, null) }
                    .addOnFailureListener { onResult(false, it.message) }
            }
            .addOnFailureListener {
                onResult(false, it.message)
            }
    }

    fun signOut() {
        auth.signOut()
        googleSignInClient.signOut()
    }
}
