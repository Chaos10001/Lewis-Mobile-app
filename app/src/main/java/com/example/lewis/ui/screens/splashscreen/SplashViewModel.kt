package com.example.lewis.ui.screens.splashscreen
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lewis.data.local.TokenManager
import com.example.lewis.utils.AuthStateManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor (private val tokenManager: TokenManager) : ViewModel() {

    private val _uiState = MutableStateFlow(SplashUiState())
    val uiState: StateFlow<SplashUiState> = _uiState

    init {
        checkToken()
    }

    private fun checkToken() {
        viewModelScope.launch {
            // Give a brief splash screen duration
            delay(1000)

            // Check if token exists
            val hasToken = tokenManager.hasToken()

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                hasToken = hasToken
            )
        }
    }
}

data class SplashUiState(
    val isLoading: Boolean = true,
    val hasToken: Boolean = false
)