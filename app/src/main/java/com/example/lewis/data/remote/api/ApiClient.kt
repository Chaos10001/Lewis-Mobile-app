package com.example.lewis.data.remote.api

import android.content.Context
import com.example.lewis.data.local.TokenManager
import javax.inject.Inject

class ApiClient @Inject constructor(
    private val apiService: ApiService,
    private val tokenManager: TokenManager,
    private val context: Context
) {

    fun getApiService(): ApiService{
        return apiService
    }
}