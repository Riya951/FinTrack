package com.example.fintrack.presentation.auth

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import com.example.fintrack.R
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.Firebase
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.tasks.await

class GoogleAuthClient(
    private val context: Context
) {

    private val auth = Firebase.auth

    suspend fun signIn(): Boolean {

        return try {

            val credentialManager =
                CredentialManager.create(context)

            val googleIdOption =
                GetGoogleIdOption.Builder()
                    .setFilterByAuthorizedAccounts(false)
                    .setServerClientId(
                        context.getString(
                            R.string.default_web_client_id
                        )
                    )
                    .build()

            val request =
                GetCredentialRequest.Builder()
                    .addCredentialOption(
                        googleIdOption
                    )
                    .build()

            val result =
                credentialManager.getCredential(
                    context = context,
                    request = request
                )

            val credential =
                result.credential

            val googleIdTokenCredential =
                GoogleIdTokenCredential
                    .createFrom(
                        credential.data
                    )

            val firebaseCredential =
                GoogleAuthProvider.getCredential(
                    googleIdTokenCredential.idToken,
                    null
                )

            auth.signInWithCredential(
                firebaseCredential
            ).await()

            true

        } catch (e: Exception) {

            false
        }
    }
}