package com.googleauth.module.auth

sealed interface AuthState {

    data object Loading : AuthState

    data object Authenticated : AuthState

    data object Unauthenticated : AuthState

    data class Error(
        val message: String
    ) : AuthState

}