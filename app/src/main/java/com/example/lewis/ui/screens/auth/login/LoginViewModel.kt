package com.example.lewis.ui.screens.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lewis.data.local.TokenManager
import com.example.lewis.data.remote.api.ApiService
import com.example.lewis.data.remote.dto.request.Login.LoginRequestModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor (
    private val apiService: ApiService,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()


    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.EmailChanged -> {
                _uiState.value = _uiState.value.copy(email = event.email)
            }

            is LoginEvent.PasswordChanged -> {
                _uiState.value = _uiState.value.copy(password = event.password)
            }

            is LoginEvent.Login -> {
                loginUser()
            }
        }
    }

    private fun loginUser() {
        if (!validateInputs()) return

        _uiState.value = _uiState.value.copy(
            isLoading = true,
            errorMessage = null
        )

        viewModelScope.launch {

            try {
                val request = LoginRequestModel(
                    email = _uiState.value.email,
                    password = _uiState.value.password
                )
                val response = apiService.login(request)

                if (response.isSuccessful) {
                    val loginResponse = response.body()

                    if (loginResponse?.status == "success") {
                        tokenManager.saveLoginData(
                            token = loginResponse.token ?: "",
                            userId = loginResponse.data?.user?.id ?: "",
                            userName = loginResponse.data?.user?.name ?: "",
                            userEmail = loginResponse.data?.user?.email ?: ""
                        )

                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            isSuccess = true,
                            message = "Login Successful!"
                        )
                    }
                } else {
                    // Handle 401 or other errors
                    val errorMessage = when (response.code()) {
                        401 -> "Invalid email or password"
                        else -> "Error: ${response.code()}"
                    }

                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = errorMessage
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Network error: ${e.message}"
                )
            }
        }
    }

        private fun validateInputs(): Boolean {
            val state = _uiState.value

            if (state.email.isBlank()) {
                _uiState.value = state.copy(errorMessage = "Email is required")
                return false
            }

            if (state.password.isBlank()) {
                _uiState.value = state.copy(errorMessage = "Password is required")
                return false
            }

            return true
        }
    }

