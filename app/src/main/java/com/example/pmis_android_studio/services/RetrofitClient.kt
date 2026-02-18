package com.example.pmis_android_studio.services

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Replace with your backend URL
private const val BASE_URL = "http://10.0.2.2:5000/api/"

object RetrofitClient {

    // Retrofit instance for user API
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val userApi: UserApi = retrofit.create(UserApi::class.java)

    // Another instance if you have general API
    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
