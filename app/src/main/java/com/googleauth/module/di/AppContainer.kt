package com.googleauth.module.di

import android.content.Context
import com.googleauth.module.auth.GoogleAuthManager
import com.googleauth.module.storage.SessionManager
import com.googleauth.module.viewmodel.AuthViewModel

class AppContainer(
    context: Context
) {

    val sessionManager by lazy {
        SessionManager(context)
    }

    val googleAuthManager by lazy {
        GoogleAuthManager(
            context = context,
            sessionManager = sessionManager
        )
    }

    val authViewModel by lazy {
        AuthViewModel(
            googleAuthManager
        )
    }

}