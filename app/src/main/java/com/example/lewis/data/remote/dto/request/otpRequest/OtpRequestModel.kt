package com.example.lewis.data.remote.dto.request.otpRequest


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OtpRequestModel(
    @SerialName("email")
    val email: String? = "",
    @SerialName("otp")
    val otp: String? = ""
)