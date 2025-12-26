package com.example.lewis.ui.screens.auth.signup.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lewis.ui.components.AppButton
import com.example.lewis.ui.components.AppText
import com.example.lewis.ui.components.OTPInput
import kotlinx.coroutines.launch

@Composable
fun SignUpOtp(
    modifier: Modifier = Modifier,
    onSignUpOtpSuccess: () -> Unit = {},
    onBackClick: () -> Unit = {},
    email: String = "",
    viewModel: OtpViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }

    val scope = rememberCoroutineScope()

    // Handle OTP auto Submit when complete
//    LaunchedEffect(uiState.otp) {
//        if (uiState.otp.length == 6 && !uiState.isLoading && !uiState.isVerified){
//            viewModel.onEvent(OtpEvent.VerifyOtp(email))
//        }
//    }

    // Handle success - navigate to next screen
    LaunchedEffect(uiState.isVerified) {
            if (uiState.isVerified) {
                snackbarHostState.showSnackbar(uiState.message)
                kotlinx.coroutines.delay(500)
                onSignUpOtpSuccess()
        }
    }

    // Handle errors
    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let {  error ->
            scope.launch {
                snackbarHostState.showSnackbar(error)
            }
        }
    }

    // Handle messages
    LaunchedEffect(uiState.message) {
        if (uiState.message.isNotBlank() && uiState.message != "Resend functionality coming soon"){
            scope.launch {
                snackbarHostState.showSnackbar(uiState.message)
            }
        }
    }

    Scaffold( snackbarHost = { SnackbarHost(snackbarHostState) }) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 32.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AppText(
                text = "Verify your email",
                fontSize = 24,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.padding(top = 8.dp))

            AppText(
                text = "Enter the 6-digit code sent to",
                fontSize = 16,
                fontWeight = FontWeight.Normal,
            )

            AppText(
                text = email,
                fontSize = 16,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 4.dp)
            )

            // Everything below is now correctly inside the Column
            Spacer(modifier = Modifier.padding(top = 32.dp))

            OTPInput(
                otpLength = 6,
                onOtpComplete = { code ->
                    // Store OTP in ViewModel
                    viewModel.onEvent(OtpEvent.OtpChanged(code))
                }
            )

            Spacer(modifier = Modifier.weight(1f)) // Now works because it's inside ColumnScope

            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp)
                        .align(Alignment.CenterHorizontally)
                )
            } else if (!uiState.isVerified) {
                AppButton(
                    text = "Verify",
                    onClick = {
                        viewModel.onEvent(OtpEvent.VerifyOtp(email))
                    },
                    enabled = uiState.otp.length == 6 && !uiState.isLoading
                )
            } else {
                // Success state - you could show a success message here
                AppButton(
                    text = "Verified ✓",
                    onClick = { /* Already verified */ },
                    enabled = false
                )
            }

        }
    }
}
