package com.googleauth.module.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.googleauth.module.auth.AuthUser
import com.googleauth.module.auth.GoogleAuthManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authManager: GoogleAuthManager
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)

    val isLoading = _isLoading.asStateFlow()
    private val _user = MutableStateFlow<AuthUser?>(null)

    val user: StateFlow<AuthUser?> = _user

    init {

        _user.value = authManager.currentUser()

    }

    fun signIn() {

        viewModelScope.launch {

            _isLoading.value = true

            try {

                val result =
                    authManager.signIn()

                _user.value = result

            } finally {

                _isLoading.value = false

            }

        }

    }

    fun signOut() {

        viewModelScope.launch {

            authManager.signOut()

            _user.value = null

        }

    }

}