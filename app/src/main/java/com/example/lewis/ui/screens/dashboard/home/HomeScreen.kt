package com.example.lewis.ui.screens.dashboard.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.lewis.ui.components.AppButton
import com.example.lewis.ui.components.AppText
import com.example.lewis.ui.screens.dashboard.product.composables.ProductCard
import com.example.lewis.ui.screens.dashboard.product.composables.ProductsList

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onLogout: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val scope= rememberCoroutineScope()


    Column(
        modifier= modifier
            .fillMaxSize()
            .padding(16.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
    ) {
        if (uiState.isLoading){
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height((16.dp)))
            AppText(text = "Loading user data", fontSize = 12, fontWeight = FontWeight.Normal)
        }else{
//            AppText(
//                text = "Welcome back, ${uiState.userName}! \uD83D\uDC4B",
//                fontWeight = FontWeight.Bold,
//                fontSize = 24
//            )
//            Spacer(modifier = Modifier.height(18.dp))
            ProductsList()
            Spacer(modifier = Modifier.height(32.dp))
            AppButton(
                text = "Logout",
                onClick = {
                    // Clear tokens and trigger logout navigation
                    viewModel.logout()
                    onLogout()
                }
            )
        }

    }
}