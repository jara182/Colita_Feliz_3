package com.example.colitafeliz.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.colitafeliz.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false
)

class LoginViewModel(
    private val repo: UserRepository = UserRepository()
) : ViewModel() {
    private val _ui = MutableStateFlow(LoginUiState())
    val ui: StateFlow<LoginUiState> = _ui

    fun onEmailChange(v: String)    { _ui.value = _ui.value.copy(email = v, error = null) }
    fun onPasswordChange(v: String) { _ui.value = _ui.value.copy(password = v, error = null) }

    fun submit() {
        val email = _ui.value.email.trim()
        val pass  = _ui.value.password
        if (email.isEmpty() || pass.length < 6) {
            _ui.value = _ui.value.copy(error = "Email o contraseña inválidos (min 6).")
            return
        }
        viewModelScope.launch {
            _ui.value = _ui.value.copy(isLoading = true, error = null)
            val res = repo.login(email, pass)
            _ui.value = if (res.isSuccess)
                _ui.value.copy(isLoading=false, success=true)
            else
                _ui.value.copy(isLoading=false, error=res.exceptionOrNull()?.message)
        }
    }
}