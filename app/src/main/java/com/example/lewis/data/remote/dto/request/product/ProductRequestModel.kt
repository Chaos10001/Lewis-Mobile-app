package com.example.lewis.data.remote.dto.request.product

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductRequestModel(
    @SerialName("picture")
    val picture: String? = "",
    @SerialName("price")
    val price: String? = "",
    @SerialName("title")
    val title: String? = "",
    @SerialName("url")
    val url: String? = ""
)