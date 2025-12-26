package com.example.lewis.data.remote.dto.responses.product.ProductListing


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataModel(
    @SerialName("products")
    val products: List<ProductModel?>? = listOf()
)