package com.example.lewis.ui.screens.auth.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lewis.data.remote.api.ApiClient
import com.example.lewis.data.remote.api.ApiService
import com.example.lewis.data.remote.dto.request.SignupRequestModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignupViewModel @Inject constructor(
    private val apiService: ApiService
): ViewModel(){

    //UI state
    private val _uiState= MutableStateFlow(SignupUiState())
    val uiState: StateFlow<SignupUiState> = _uiState.asStateFlow()

    fun onEvent(event: SignupEvent){
        when (event){
            is SignupEvent.NameChanged -> {
                _uiState.value = _uiState.value.copy(name = event.name)
            }
            is SignupEvent.EmailChanged -> {
                _uiState.value = _uiState.value.copy(email = event.email)

            }
            is SignupEvent.PasswordChanged -> {
                _uiState.value = _uiState.value.copy(password = event.password)

            }
            is SignupEvent.ConfirmPasswordChanged -> {
                _uiState.value = _uiState.value.copy(confirmPassword = event.confirmPassword)

            }
            is SignupEvent.Signup -> {
                signupUser()
            }
        }
    }

    private fun signupUser(){
        //validation
        if (!validateInputs()) return

        _uiState.value = _uiState.value.copy(
            isLoading = true,
            errorMessage = null
        )

        viewModelScope.launch {
            try {
                val request = SignupRequestModel(
                    name = _uiState.value.name,
                    email = _uiState.value.email,
                    password = _uiState.value.password
                )
                val response = apiService.signup(request)

                if (response.isSuccessful){
                    val signupResponse = response.body()

                    if (signupResponse?.status == "success"){
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            isSuccess = true,
                            message = signupResponse.message ?: ""
                        )
                    } else{
                      _uiState.value = _uiState.value.copy(
                          isLoading = false,
                          errorMessage = signupResponse?.message ?: "Signup failed"
                      )
                    }
                }else{
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Error: ${response.code()}"
                    )
                }
            }catch (e: Exception){
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Network error ${e.message}"
                )
            }
        }
    }

    private fun validateInputs(): Boolean {
        val state = _uiState.value

        if (state.name.isBlank()) {
            _uiState.value = state.copy(errorMessage = "Name is required")
            return false
        }

        if (state.email.isBlank()) {
            _uiState.value = state.copy(errorMessage = "Email is required")
            return false
        }

        if (state.password.isBlank()) {
            _uiState.value = state.copy(errorMessage = "Password is required")
            return false
        }

        if (state.password != state.confirmPassword) {
            _uiState.value = state.copy(errorMessage = "Passwords don't match")
            return false
        }

        if (state.password.length < 6) {
            _uiState.value = state.copy(errorMessage = "Password must be at least 6 characters")
            return false
        }

        return true
    }
}

data class SignupUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val message: String = "",
    val errorMessage: String? = null
)

// UI Events
sealed class SignupEvent {
    data class NameChanged(val name: String) : SignupEvent()
    data class EmailChanged(val email: String) : SignupEvent()
    data class PasswordChanged(val password: String) : SignupEvent()
    data class ConfirmPasswordChanged(val confirmPassword: String) : SignupEvent()
    object Signup : SignupEvent()
}