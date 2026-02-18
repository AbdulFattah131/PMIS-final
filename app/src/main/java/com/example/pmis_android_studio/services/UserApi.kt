package com.example.pmis_android_studio.services

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

// This defines your backend endpoint for Google login
interface UserApi {

    @POST("users/google-login")
    fun googleLogin(@Body body: Map<String, String>): Call<UserResponse>
}
