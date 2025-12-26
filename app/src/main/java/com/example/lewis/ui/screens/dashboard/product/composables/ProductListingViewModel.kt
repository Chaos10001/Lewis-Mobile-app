package com.example.lewis.ui.screens.dashboard.product.composables


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lewis.data.remote.api.ApiService
import com.example.lewis.data.remote.dto.responses.product.ProductListing.ProductModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductsViewModel @Inject constructor(
    private val apiService: ApiService
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductsUiState())
    val uiState: StateFlow<ProductsUiState> = _uiState.asStateFlow()

    init {
        loadProducts()
    }

    fun loadProducts() {
        _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

        viewModelScope.launch {
            try {
                val response = apiService.getProducts()

                if (response.isSuccessful) {
                    val productsResponse = response.body()

                    if (productsResponse?.status == "success") {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            products = productsResponse?.data?.products,
                            errorMessage = null
                        )
                    } else {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = "Failed to load products"
                        )
                    }
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Error: ${response.code()}"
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

    fun refreshProducts() {
        loadProducts()
    }
}

data class ProductsUiState(
    val isLoading: Boolean = false,
    val products: List<ProductModel?>? = emptyList(),
    val errorMessage: String? = null
)