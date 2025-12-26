package com.example.lewis.ui.screens.dashboard.product

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lewis.data.remote.api.ApiService
import com.example.lewis.data.remote.dto.request.product.ProductRequestModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val apiService: ApiService
) : ViewModel(){
    private val _uiState= MutableStateFlow(ProductUiState())
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()
    private val _uiEvent = Channel<ProductUiEvent>(Channel.BUFFERED)
    val uiEvent = _uiEvent.receiveAsFlow()

    fun onEvent(event: ProductEvent){
        when(event){
            is ProductEvent.TitleChanged -> {
                _uiState.value = _uiState.value.copy(title = event.title)
            }
            is ProductEvent.PriceChanged -> {
                _uiState.value = _uiState.value.copy(price = event.price)
            }
            is ProductEvent.PictureChanged -> {
                _uiState.value = _uiState.value.copy(picture = event.picture)
            }
            is ProductEvent.UrlChanged ->{
                _uiState.value = _uiState.value.copy(url = event.url)
            }
            is ProductEvent.CreateProduct -> {
                createProduct()
            }
            is ProductEvent.ResetState -> {
                _uiState.value = ProductUiState()
            }
            is ProductEvent.ClearMessages -> {
                _uiState.value = _uiState.value.copy(
                    successMessage = null,
                    errorMessage = null,
                    isSuccess = false
                )
            }
        }
    }

    private fun  createProduct(){
        if (!validateInputs()) return

        _uiState.value= _uiState.value.copy(
            isLoading = true,
            errorMessage = null,
            successMessage = null
        )

        viewModelScope.launch {
            try {
                val request= ProductRequestModel(
                    title = _uiState.value.title,
                    price = _uiState.value.price,
                    picture = _uiState.value.picture,
                    url = _uiState.value.url
                )
                val response = apiService.createProduct(request)
                Log.d("PRODUCT_DEBUG", "Response Body: ${response.body()}")
                Log.d("PRODUCT_DEBUG", "Response Code: ${response.code()}")
                if (response.isSuccessful) {
                    val productResponse = response.body()

                    if (productResponse?.status == "success" && productResponse.data != null){
                        _uiState.value = _uiState.value.copy(isLoading = false)
                        _uiEvent.trySend(ProductUiEvent.ShowSnackbar("Product created successfully!"))

                    }else{
                        _uiState.value = _uiState.value.copy(isLoading = false)
                        _uiEvent.trySend(
                            ProductUiEvent.ShowSnackbar(
                                productResponse?.message ?: "Failed to create product"
                            )
                        )

                    }
                } else{
                    val errorBody = response.errorBody()?.string() ?: "Failed to create product"
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Error: ${response.code()} - $errorBody"
                    )
                }
            }catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Network error: ${e.message}"
                )
            }
        }
    }
    private fun validateInputs(): Boolean {
        val state = _uiState.value

        if (state.title.isBlank()) {
            _uiState.value = state.copy(errorMessage = "Product title is required")
            return false
        }

        if (state.price.isBlank()) {
            _uiState.value = state.copy(errorMessage = "Product price is required")
            return false
        }

        // Validate price is numeric
        if (!state.price.matches(Regex("\\d+(\\.\\d+)?"))) {
            _uiState.value = state.copy(errorMessage = "Price must be a valid number")
            return false
        }

        if (state.picture.isBlank()) {
            _uiState.value = state.copy(errorMessage = "Picture URL is required")
            return false
        }

        if (state.url.isBlank()) {
            _uiState.value = state.copy(errorMessage = "Product URL is required")
            return false
        }

        // Validate URLs
//        val urlPattern = Regex("^(https?|ftp)://[^\\s/$.?#].[^\\s]*\$")
//        if (!urlPattern.matches(state.picture)) {
//            _uiState.value = state.copy(errorMessage = "Please enter a valid picture URL")
//            return false
//        }
//
//        if (!urlPattern.matches(state.url)) {
//            _uiState.value = state.copy(errorMessage = "Please enter a valid product URL")
//            return false
//        }

        return true
    }

}


    data class ProductUiState(
    val title: String="",
    val price: String="",
    val picture: String="",
    val url:String="",
    val isLoading: Boolean=false,
    val isSuccess: Boolean=false,
    val successMessage: String?=null,
    val errorMessage: String?=null,
)

sealed class ProductEvent {
    data class TitleChanged(val title: String) : ProductEvent()
    data class PriceChanged(val price: String) : ProductEvent()
    data class PictureChanged(val picture: String) : ProductEvent()
    data class UrlChanged(val url: String) : ProductEvent()
    object CreateProduct : ProductEvent()
    object ResetState : ProductEvent()
    object ClearMessages: ProductEvent()
}

sealed class ProductUiEvent {
    data class ShowSnackbar(val message: String) : ProductUiEvent()
}
