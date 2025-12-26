package com.example.lewis.data.remote.dto.responses.product.ProductListing


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductListingResponseModel(
    @SerialName("data")
    val `data`: DataModel? = DataModel(),
    @SerialName("results")
    val results: Int? = 0,
    @SerialName("status")
    val status: String? = ""
)