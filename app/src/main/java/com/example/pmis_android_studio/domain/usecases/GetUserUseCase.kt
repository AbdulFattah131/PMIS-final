package com.example.pmis_android_studio.domain.usecases

import com.example.pmis_android_studio.data.models.User
import com.example.pmis_android_studio.data.repositories.UserRepository

class GetUserUseCase(private val repository: UserRepository) {
    fun execute(): User {
        return repository.getUser()
    }
}