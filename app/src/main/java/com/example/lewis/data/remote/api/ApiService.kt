package com.example.lewis.data.remote.api

import com.example.lewis.data.remote.dto.request.Login.LoginRequestModel
import com.example.lewis.data.remote.dto.request.SignupRequestModel
import com.example.lewis.data.remote.dto.request.otpRequest.OtpRequestModel
import com.example.lewis.data.remote.dto.request.product.ProductRequestModel
import com.example.lewis.data.remote.dto.responses.Login.LoginResponseItemModel
import com.example.lewis.data.remote.dto.responses.product.ProductListing.ProductListingResponseModel
import com.example.lewis.data.remote.dto.responses.product.ProductResponse
import com.example.lewis.data.remote.dto.responses.product.ProductResponseItemModel
import com.example.lewis.data.remote.dto.responses.signup.SignupResponseItemModel
import com.example.lewis.data.remote.dto.responses.signupotp.OtpVerifyItemModel
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    // Add your endpoints here
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestModel) : Response<LoginResponseItemModel>
    @POST("auth/signup")
    suspend fun signup(@Body request: SignupRequestModel) : Response<SignupResponseItemModel>
    @POST("auth/verify-otp")
    suspend fun verifyOtp(@Body request: OtpRequestModel) : Response<OtpVerifyItemModel>
    @POST("products/create-products")
    suspend fun createProduct(@Body request: ProductRequestModel) : Response<ProductResponseItemModel>
    @GET("products/get-products")
    suspend fun getProducts(): Response<ProductListingResponseModel>
}