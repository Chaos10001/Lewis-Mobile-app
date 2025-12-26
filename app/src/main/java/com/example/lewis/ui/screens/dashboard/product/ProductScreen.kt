package com.example.lewis.ui.screens.dashboard.product

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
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
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.lewis.ui.components.AppButton
import com.example.lewis.ui.components.AppInput
import com.example.lewis.ui.components.AppText
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@Composable
fun ProductScreen(
    modifier: Modifier = Modifier,
    viewModel: ProductViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val keyboardController = LocalSoftwareKeyboardController.current

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collectLatest { event ->
            when (event) {
                is ProductUiEvent.ShowSnackbar -> {
                    keyboardController?.hide()
                    snackbarHostState.showSnackbar(event.message)
                    println("SNACKBAR Event received")

                }
            }
        }
    }



    // WRAP with Scaffold for Snackbar to work
    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .navigationBarsPadding()
                    .imePadding()
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AppText(
                text = "Add Product",
                fontSize = 21,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(32.dp))

            AppInput(
                value = uiState.title,
                onValueChange = { viewModel.onEvent(ProductEvent.TitleChanged(it)) },
                label = "Title",
                placeholder = "Enter your product name",
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.padding(vertical = 12.dp))

            AppInput(
                value = uiState.price,
                onValueChange = { viewModel.onEvent(ProductEvent.PriceChanged(it)) },
                label = "Price",
                placeholder = "Enter product price",
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.padding(vertical = 12.dp))

            AppInput(
                value = uiState.picture,
                onValueChange = { viewModel.onEvent(ProductEvent.PictureChanged(it)) },
                label = "Picture URL",
                placeholder = "Enter picture URL (https://...)",
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.padding(vertical = 12.dp))

            AppInput(
                value = uiState.url,
                onValueChange = { viewModel.onEvent(ProductEvent.UrlChanged(it)) },
                label = "Product URL",
                placeholder = "Enter product URL (https://...)",
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.height(32.dp))

            // Show loading or button
            if (uiState.isLoading) {
                CircularProgressIndicator()
            } else {
                AppButton(
                    text = "Add Product",
                    onClick = { viewModel.onEvent(ProductEvent.CreateProduct) },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !uiState.isLoading
                )
            }
        }
    }
}