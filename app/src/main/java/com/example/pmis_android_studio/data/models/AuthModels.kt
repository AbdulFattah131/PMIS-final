package com.example.pmis_android_studio.data.models

class AuthModels {
    data class LoginRequest(val email: String, val password: String)
    data class AuthResponse(val token: String, val message: String, val user: User?)
    data class User(val id: String, val name: String, val email: String)
}