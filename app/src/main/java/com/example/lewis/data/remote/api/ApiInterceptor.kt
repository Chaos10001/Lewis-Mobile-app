package com.example.lewis.data.remote.api

import android.content.Context
import com.example.lewis.data.local.TokenManager
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class ApiInterceptor (context: Context): Interceptor {
    private val tokenManager = TokenManager(context)
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest= chain.request()

        //add headers to every request
        val requestBuilder = originalRequest.newBuilder()
            .addHeader("Accept", "application/json")
            .addHeader("Content-Type", "application/json")

        // Skip adding auth header for login/signup/verify-otp endpoints
        if (!shouldSkipAuth(originalRequest.url.toString())){

            // Get token from storage (runBlocking because this is not a coroutine context)
            val token = runBlocking {
                tokenManager.getToken().firstOrNull()
            }

            if (!token.isNullOrBlank()){
                requestBuilder.addHeader("Authorization", "Bearer $token")
                println("Added token to request: ${originalRequest.url}")
            } else {
                println("No token available for: ${originalRequest.url}")
            }
        }

        val request = requestBuilder.build()
        return chain.proceed(request)
    }

    private fun shouldSkipAuth(url: String): Boolean{
        val skipEndpoints = listOf("auth/login", "auth/signup", "auth/verify-otp")
        return skipEndpoints.any { url.contains(it) }
    }
}