package com.example.lewis.ui.screens.splashscreen


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.lewis.ui.components.AppButton
import com.example.lewis.ui.components.AppText
import com.example.lewis.ui.components.SecondaryButton


@Composable
fun SplashScreen(
    viewModel: SplashViewModel,
    modifier: Modifier = Modifier,
    onGetStartedClick: () -> Unit = {},
    onLoginClick: () -> Unit = {},
    checkTokenAndNavigate: () -> Unit = {},
) {
    val uiState by viewModel.uiState.collectAsState()

    // Navigate based on token status
    LaunchedEffect(uiState.hasToken) {
        if (uiState.hasToken) {
            checkTokenAndNavigate()
        }
    }

    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 32.dp)
                .fillMaxSize()
        ) {
            // Show splash content only if no token (otherwise auto-navigate)
            if (!uiState.hasToken) {
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AppText(
                        text = "Welcome to Lewis your most reliable Digital Product Marketplace",
                        fontSize = 24,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                    )
                }
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    AppButton(
                        text = "Get Started",
                        onClick = onGetStartedClick
                    )
                    SecondaryButton(
                        text = "Login",
                        onClick = onLoginClick
                    )
                }
            } else{
                androidx.compose.material3.CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}