package com.example.lewis.data.remote.dto.responses.signup


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SignupResponseItemModel(
    @SerialName("data")
    val `data`: DataModel? = DataModel(),
    @SerialName("message")
    val message: String? = "",
    @SerialName("status")
    val status: String? = ""
)