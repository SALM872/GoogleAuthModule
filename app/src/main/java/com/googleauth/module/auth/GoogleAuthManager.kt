package com.googleauth.module.auth

import android.content.Context

import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest

import com.google.android.libraries.identity.googleid.GetGoogleIdOption

import com.google.firebase.auth.FirebaseAuth

import com.googleauth.module.storage.SessionManager

import androidx.credentials.CustomCredential

import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential

import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException

import com.google.firebase.auth.GoogleAuthProvider

import kotlinx.coroutines.tasks.await

class GoogleAuthManager(

    private val context: Context,

    private val sessionManager: SessionManager

) {
    private val credentialManager = CredentialManager.create(context)
    private val serverClientId =
        "918788018366-rckguhlkehpjkg187054vrj9cm6m2g5k.apps.googleusercontent.com"

    private val auth =
        FirebaseAuth.getInstance()

    fun currentUser(): AuthUser? {

        val user = auth.currentUser

        return user?.let {

            AuthUser(
                uid = it.uid,
                name = it.displayName ?: "",
                email = it.email ?: "",
                photoUrl = it.photoUrl?.toString() ?: ""
            )

        }

    }
    //......................................................
    suspend fun signOut() {

        auth.signOut()

        sessionManager.clearSession()

    }
    //..............................................

    private fun getGoogleIdOption(): GetGoogleIdOption {

        return GetGoogleIdOption.Builder()

            .setServerClientId(
                serverClientId
            )

            .setFilterByAuthorizedAccounts(
                false
            )

            .build()

    }
    //…............….........
    private fun getCredentialRequest():
            GetCredentialRequest {

        return GetCredentialRequest.Builder()

            .addCredentialOption(
                getGoogleIdOption()
            )

            .build()

    }
//..........................………

    suspend fun signIn(): AuthUser? {

        try {

            val credentialResult =
                credentialManager.getCredential(
                    context = context,
                    request = getCredentialRequest()
                )

            val credential =
                credentialResult.credential

            if (
                credential is CustomCredential &&
                credential.type ==
                GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
            ) {

                val googleIdTokenCredential =
                    GoogleIdTokenCredential
                        .createFrom(
                            credential.data
                        )

                val firebaseCredential =
                    GoogleAuthProvider
                        .getCredential(
                            googleIdTokenCredential.idToken,
                            null
                        )

                val authResult =
                    auth.signInWithCredential(
                        firebaseCredential
                    ).await()

                val firebaseUser =
                    authResult.user
                        ?: return null

                sessionManager.saveLoginState(
                    true
                )

                return AuthUser(

                    uid = firebaseUser.uid,

                    name =
                        firebaseUser.displayName
                            ?: "",

                    email =
                        firebaseUser.email
                            ?: "",

                    photoUrl =
                        firebaseUser.photoUrl
                            ?.toString()
                            ?: ""

                )

            }

        } catch (
            e: GoogleIdTokenParsingException
        ) {

            e.printStackTrace()

        } catch (
            e: Exception
        ) {

            e.printStackTrace()

        }

        return null

    }
    //...............................................end
}