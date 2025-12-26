package com.example.lewis.di

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import com.example.lewis.data.local.TokenManager
import com.example.lewis.data.remote.api.ApiClient
import com.example.lewis.data.remote.api.ApiInterceptor
import com.example.lewis.data.remote.api.ApiService
import com.example.lewis.utils.AuthStateManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import java.util.concurrent.TimeUnit

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    private const val BASE_URL= "https://12b9c92d5260.ngrok-free.app/api/"

    @Provides
    @Singleton
    fun provideOkHttpClient(@ApplicationContext context: Context): OkHttpClient{
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        val apiInterceptor = ApiInterceptor(context)
        return OkHttpClient.Builder()
            .addInterceptor(apiInterceptor)
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(OkHttpClient: OkHttpClient) : Retrofit{
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(OkHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService{
        return retrofit.create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideTokenManger(@ApplicationContext context: Context): TokenManager{
        return TokenManager(context)
    }

    @Provides
    @Singleton
    fun provideAuthStateManger(@ApplicationContext context: Context): AuthStateManager{
        return AuthStateManager(context)
    }

    // Remove ApiClient and use dependency injection instead
    @Provides
    @Singleton
    fun provideApiClient(
        apiService: ApiService,
        tokenManager: TokenManager,
        @ApplicationContext context: Context
    ): ApiClient{
        return ApiClient(apiService, tokenManager, context)
    }

}