package com.example.pmis_android_studio.services

import com.example.pmis_android_studio.data.models.AuthModels
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface AuthApiService {
    @POST("auth/google") // your backend endpoint
    fun googleLogin(@Body body: Map<String, String>): Call<UserResponse>

    @GET("users/{email}")
    suspend fun getUser(@Path("email") email: String): UserResponse

    @POST("/auth/login") // This must match your Node.js route
    suspend fun login(@Body request: AuthModels.LoginRequest): Response<com.google.android.gms.games.gamessignin.AuthResponse>

}

