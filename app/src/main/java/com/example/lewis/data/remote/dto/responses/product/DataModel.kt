package com.example.lewis.data.remote.dto.responses.product


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataModel(
    @SerialName("product")
    val product: ProductModel? = ProductModel()
)