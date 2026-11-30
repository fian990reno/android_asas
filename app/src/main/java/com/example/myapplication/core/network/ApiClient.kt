package com.example.myapplication.core.network

import com.example.myapplication.core.datastore.SessionManager
import com.example.myapplication.data.api.PixelForgeApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {

    private var apiService: PixelForgeApiService? = null
    private var currentBaseUrl: String? = null

    fun getApiService(sessionManager: SessionManager): PixelForgeApiService {
        val baseUrl = SessionManager.DEFAULT_BASE_URL
        if (apiService == null || currentBaseUrl != baseUrl) {
            val loggingInterceptor = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }

            val okHttpClient = OkHttpClient.Builder()
                .addInterceptor(AuthInterceptor(sessionManager))
                .addInterceptor(loggingInterceptor)
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build()

            val retrofit = Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            apiService = retrofit.create(PixelForgeApiService::class.java)
            currentBaseUrl = baseUrl
        }
        return apiService!!
    }
}
