package com.example.lewis.data.remote.dto.responses.product.ProductListing


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductModel(
    @SerialName("createdAt")
    val createdAt: String? = "",
    @SerialName("createdBy")
    val createdBy: CreatedByModel? = CreatedByModel(),
    @SerialName("_id")
    val id: String? = "",
    @SerialName("picture")
    val picture: String? = "",
    @SerialName("price")
    val price: String? = "",
    @SerialName("title")
    val title: String? = "",
    @SerialName("url")
    val url: String? = "",
    @SerialName("__v")
    val v: Int? = 0
)