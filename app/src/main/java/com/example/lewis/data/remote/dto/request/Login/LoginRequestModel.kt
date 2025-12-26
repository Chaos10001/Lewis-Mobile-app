package com.example.lewis.data.remote.dto.request.Login


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestModel(
    @SerialName("email")
    val email: String? = "",
    @SerialName("password")
    val password: String? = ""
)