package com.example.pmis_android_studio.services

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    @POST("auth/google") // your backend endpoint
    fun googleLogin(@Body body: Map<String, String>): Call<UserResponse>
}
