package com.example.lewis.ui.screens.dashboard.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lewis.data.local.TokenManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadUserData()
    }

    private fun loadUserData(){
        viewModelScope.launch {
            // Combine all user data into a single flow
            tokenManager.getUserDataFlow().collectLatest { userData ->
                _uiState.value = _uiState.value.copy(
                    userName = userData["name"] ?: "",
                    userEmail = userData["email"] ?: "",
                    userId = userData["id"] ?: "",
                    isLoading = false
                )
            }
        }
    }


    fun logout(){
        viewModelScope.launch {
            tokenManager.clearLoginData()
        }
    }

    fun refreshUserData() {
        _uiState.value = _uiState.value.copy(isLoading = true)
        loadUserData()
    }
}

//ui state
data class HomeUiState(
    val userName: String = "",
    val userEmail: String = "",
    val userId: String = "",
    val isLoading: Boolean = true,
    val isLoggingOut: Boolean = false,
    val logoutCompleted: Boolean = false
)