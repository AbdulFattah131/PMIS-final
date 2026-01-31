package com.example.pmis_android_studio.data.repositories

import com.example.pmis_android_studio.data.models.User

class UserRepository {

    // Simulate fetching user
    fun getUser(): User {
        return User(id = "1", name = "John Doe", email = "john@example.com")
    }

    fun updateUser(user: User) {
        // Save to local or remote (placeholder)
    }
}