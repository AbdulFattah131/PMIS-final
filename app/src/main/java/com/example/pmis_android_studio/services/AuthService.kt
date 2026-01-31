package com.example.pmis_android_studio.services


import com.example.pmis_android_studio.data.models.User


class AuthService {


    private var loggedInUser: User? = null


    fun login(email: String, password: String): Boolean {
// Simple check placeholder
        loggedInUser = User("1", "John Doe", email)
        return true
    }


    fun logout() {
        loggedInUser = null
    }


    fun register(name: String, email: String, password: String): User {
        loggedInUser = User("2", name, email)
        return loggedInUser!!
    }


    fun getLoggedInUser(): User? {
        return loggedInUser
    }
}