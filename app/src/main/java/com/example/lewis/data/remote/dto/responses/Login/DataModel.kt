package com.example.lewis.data.remote.dto.responses.Login


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataModel(
    @SerialName("user")
    val user: UserModel? = UserModel()
)