package com.example.lewis.data.remote.dto.responses.signup


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserModel(
    @SerialName("email")
    val email: String? = "",
    @SerialName("id")
    val id: String? = "",
    @SerialName("name")
    val name: String? = "",
    @SerialName("wallet")
    val wallet: Int? = 0
)