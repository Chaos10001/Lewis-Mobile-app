package com.example.lewis.ui.screens.auth.signup.composables

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lewis.data.remote.api.ApiService
import com.example.lewis.data.remote.dto.request.otpRequest.OtpRequestModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OtpViewModel @Inject constructor(
    private val apiService: ApiService
) : ViewModel() {

    private val _uiState = MutableStateFlow(OtpUiState())
    val uiState: StateFlow<OtpUiState> = _uiState.asStateFlow()

    fun onEvent(event: OtpEvent){
        when (event){
            is OtpEvent.OtpChanged -> {
                _uiState.value= _uiState.value.copy(otp = event.otp)
            }
            is OtpEvent.VerifyOtp -> {
                verifyOtp(event.email)
            }
            is OtpEvent.ResendOtp -> {
                _uiState.value= _uiState.value.copy(
                    message = "Resend functionality coming soon"
                )
            }
        }
    }

    private fun verifyOtp(email: String){
        val otp= _uiState.value.otp

        if (otp.length != 6){
            _uiState.value= _uiState.value.copy(
                errorMessage = "Please enter a valid 6-digit OTP"
            )
            return
        }

        _uiState.value = _uiState.value.copy(
            isLoading = true,
            errorMessage = null,
            message = ""
        )

        viewModelScope.launch {
            try {
                val request = OtpRequestModel(
                    email= email,
                    otp= otp
                )
                val response = apiService.verifyOtp(request)

                if (response.isSuccessful){
                    val otpResponse= response.body()

                    if (otpResponse?.status == "success"){
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            isVerified = true,
                            message = otpResponse.message ?: ""
                        )
                    } else{
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = otpResponse?.message ?: "Verification failed"
                        )
                    }
                }else{
                    val errorBody= response.errorBody()?.string() ?: "Verification Failed"
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage="Error: ${response.code()} - $errorBody"
                    )
                }
            } catch (e: Exception){
                _uiState.value= _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Network error ${e.message}"
                )
            }

        }
    }
}

data class OtpUiState(
    val otp:String ="",
    val isLoading: Boolean = false,
    val isVerified: Boolean = false,
    val message: String="",
    val errorMessage: String? = null
)

sealed class OtpEvent{
    data class OtpChanged(val otp: String): OtpEvent()
    data class VerifyOtp(val email: String): OtpEvent()
    data class ResendOtp(val email: String): OtpEvent()
}