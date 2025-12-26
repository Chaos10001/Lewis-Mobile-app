package com.example.lewis.ui.screens.auth.signup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person3
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lewis.ui.components.AppButton
import com.example.lewis.ui.components.AppInput
import com.example.lewis.ui.components.GhostButton
import kotlinx.coroutines.launch

@Composable
fun SignUpScreen(
    modifier: Modifier = Modifier,
    onSignUpSuccess: (String) -> Unit={_ ->},
    onLoginClick: () -> Unit = {},
    onBackClick: () -> Unit = {},
    viewModel: SignupViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // Handle success - navigate to OTP screen

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess){
            scope.launch {
                snackbarHostState.showSnackbar(uiState.message)
                onSignUpSuccess(uiState.email)
            }
        }
    }
    // Handle errors
    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let { error ->
            scope.launch {
                snackbarHostState.showSnackbar(error)
                viewModel.onEvent(SignupEvent.NameChanged(uiState.name)) // Clear error
            }
        }
    }

    Scaffold (
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column (
            modifier= Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 32.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AppInput(
                value = uiState.name,
                onValueChange = {viewModel.onEvent(SignupEvent.NameChanged(it))},
                label = "Full Name",
                placeholder = "Enter your full name",
                leadingIcon = Icons.Filled.Person3,
                modifier = Modifier.fillMaxWidth(),
//                isError = uiState.errorMessage?.contains("Name") == true
            )
            AppInput(
                value = uiState.email,
                onValueChange = { viewModel.onEvent(SignupEvent.EmailChanged(it)) },
                label = "Email",
                placeholder = "Enter your email",
                leadingIcon = Icons.Filled.Email,
                modifier = Modifier.fillMaxWidth(),
//                isError = uiState.errorMessage?.contains("Email") == true
            )
            AppInput(
                value =  uiState.password,
                onValueChange = { viewModel.onEvent(SignupEvent.PasswordChanged(it)) },
                label = "Password",
                placeholder = "Enter your Password",
                leadingIcon = Icons.Filled.Lock,
                modifier = Modifier.fillMaxWidth(),
                isPassword = true,
//                isError = uiState.errorMessage?.contains("Password") == true
            )
            AppInput(
                value = uiState.confirmPassword,
                onValueChange = { viewModel.onEvent(SignupEvent.ConfirmPasswordChanged(it)) },                label = "Confirm Password",
                placeholder = "Enter your Confirm Password",
                leadingIcon = Icons.Filled.Lock,
                modifier = Modifier.fillMaxWidth(),
                isPassword = true,
//                isError = uiState.errorMessage?.contains("Passwords") == true
            )
            Spacer(modifier = Modifier.padding(top = 10.dp))

            if (uiState.isLoading){
                CircularProgressIndicator(
                    modifier
                        .fillMaxWidth()
                    .padding(vertical = 16.dp)
                    .align(Alignment.CenterHorizontally)
                )
            }else{
                AppButton(
                    text = "Sign Up",
                    onClick = {viewModel.onEvent(SignupEvent.Signup)},
                    enabled = !uiState.isLoading
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            GhostButton(
                text = "Already have an account? Login",
                onClick = onLoginClick
            )
        }
    }
}