package com.example.lewis.data.remote.dto.responses.signup


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataModel(
    @SerialName("user")
    val user: UserModel? = UserModel()
)