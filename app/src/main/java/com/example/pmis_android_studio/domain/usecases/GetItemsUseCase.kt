package com.example.pmis_android_studio.domain.usecases


import com.example.pmis_android_studio.data.models.Item
import com.example.pmis_android_studio.data.repositories.ItemRepository


class GetItemsUseCase(private val repository: ItemRepository) {
    fun execute(): List<Item> {
        return repository.getItems()
    }
}