package com.example.lewis.data.remote.dto.responses.signupotp


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OtpVerifyItemModel(
    @SerialName("data")
    val `data`: DataModel? = DataModel(),
    @SerialName("message")
    val message: String? = "",
    @SerialName("status")
    val status: String? = "",
    @SerialName("token")
    val token: String? = ""
)