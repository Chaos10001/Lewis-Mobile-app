package com.example.lewis.data.remote.dto.responses.product


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductResponseItemModel(
    @SerialName("data")
    val `data`: DataModel? = DataModel(),
    @SerialName("message")
    val message: String? = "",
    @SerialName("status")
    val status: String? = ""
)