package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.User
import com.example.myapplication.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val authRepository = AuthRepository()

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    fun register(email: String, password: String, name: String, rollNumber: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = authRepository.registerUser(email, password, name, rollNumber)
            result.onSuccess { userId ->
                loadUserData(userId)
                _authState.value = AuthState.Success("Registration successful")
            }
            result.onFailure { exception ->
                _authState.value = AuthState.Error(exception.message ?: "Registration failed")
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = authRepository.loginUser(email, password)
            result.onSuccess { userId ->
                loadUserData(userId)
                _authState.value = AuthState.Success("Login successful")
            }
            result.onFailure { exception ->
                _authState.value = AuthState.Error(exception.message ?: "Login failed")
            }
        }
    }

    fun logout() {
        authRepository.logoutUser()
        _currentUser.value = null
        _authState.value = AuthState.Idle
    }

    private fun loadUserData(userId: String) {
        viewModelScope.launch {
            val result = authRepository.getUserData(userId)
            result.onSuccess { user ->
                _currentUser.value = user
            }
            result.onFailure { exception ->
                _authState.value = AuthState.Error(exception.message ?: "Failed to load user data")
            }
        }
    }

    fun checkUserLoggedIn() {
        if (authRepository.isUserLoggedIn()) {
            authRepository.getCurrentUserId()?.let { userId ->
                loadUserData(userId)
            }
        }
    }

    sealed class AuthState {
        object Idle : AuthState()
        object Loading : AuthState()
        data class Success(val message: String) : AuthState()
        data class Error(val message: String) : AuthState()
    }
}
