package com.example.sucustore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sucustore.SucuStoreApp
import com.example.sucustore.data.db.entity.User
import com.example.sucustore.data.repo.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repo = AuthRepository(SucuStoreApp.database.userDao())

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser = _currentUser.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    // 🟢 Registrar usuario usando el repositorio
    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            val result = repo.registerUser(User(name = name, email = email, password = password))
            if (result == -1L) {
                _error.value = "El correo ya está registrado."
            } else {
                _error.value = null
            }
        }
    }

    // 🔑 Iniciar sesión usando el repositorio
    fun login(email: String, password: String) {
        viewModelScope.launch {
            val user = repo.login(email, password)
            if (user == null) {
                _error.value = "Correo o contraseña incorrectos."
                _currentUser.value = null
            } else {
                _error.value = null
                _currentUser.value = user
            }
        }
    }

    // 🚪 Cerrar sesión
    fun logout() {
        _currentUser.value = null
    }
}