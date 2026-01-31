package com.example.pmis_android_studio.data.repositories

import com.example.pmis_android_studio.data.models.Item

class ItemRepository {

    // Simulate fetching items
    fun getItems(): List<Item> {
        return listOf(
            Item(id = "1", title = "Item 1", description = "Description 1"),
            Item(id = "2", title = "Item 2", description = "Description 2")
        )
    }
}