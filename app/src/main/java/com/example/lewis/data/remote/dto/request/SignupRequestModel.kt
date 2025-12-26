package com.example.lewis.data.remote.dto.request


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SignupRequestModel(
    @SerialName("email")
    val email: String? = "",
    @SerialName("name")
    val name: String? = "",
    @SerialName("password")
    val password: String? = ""
)