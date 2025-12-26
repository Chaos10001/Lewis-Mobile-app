package com.example.lewis.data.remote.dto.responses.product.ProductListing


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreatedByModel(
    @SerialName("email")
    val email: String? = "",
    @SerialName("_id")
    val id: String? = "",
    @SerialName("name")
    val name: String? = ""
)