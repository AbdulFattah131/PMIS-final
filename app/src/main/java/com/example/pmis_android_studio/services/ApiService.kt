package com.example.pmis_android_studio.services


import com.example.pmis_android_studio.data.models.Item
import com.example.pmis_android_studio.data.models.User


class ApiService {


    // Simulate fetching user from API
    fun fetchUser(): User {
        return User("1", "John Doe", "john@example.com")
    }

    // Simulate fetching list of items
    fun fetchItems(): List<Item> {
        return listOf(
            Item("1", "Item 1", "Description 1"),
            Item("2", "Item 2", "Description 2")
        )
    }
}