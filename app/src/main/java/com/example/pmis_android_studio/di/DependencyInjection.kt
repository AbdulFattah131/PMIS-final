package com.example.pmis_android_studio.di

import android.content.Context
import com.example.pmis_android_studio.data.repositories.ItemRepository
import com.example.pmis_android_studio.data.repositories.SettingsRepository
import com.example.pmis_android_studio.data.repositories.UserRepository
import com.example.pmis_android_studio.domain.usecases.GetItemsUseCase
import com.example.pmis_android_studio.domain.usecases.GetUserUseCase
import com.example.pmis_android_studio.domain.usecases.UpdateSettingsUseCase
import com.example.pmis_android_studio.services.ApiService
import com.example.pmis_android_studio.services.AuthService
import com.example.pmis_android_studio.services.NotificationService
import com.example.pmis_android_studio.services.StorageService

object DependencyInjection {

    // Services
    lateinit var apiService: ApiService
    lateinit var authService: AuthService
    lateinit var notificationService: NotificationService
    lateinit var storageService: StorageService

    // Repositories
    lateinit var userRepository: UserRepository
    lateinit var itemRepository: ItemRepository
    lateinit var settingsRepository: SettingsRepository

    // UseCases
    lateinit var getUserUseCase: GetUserUseCase
    lateinit var getItemsUseCase: GetItemsUseCase
    lateinit var updateSettingsUseCase: UpdateSettingsUseCase

    // Initialize DI
    fun init(context: Context) {
        // Services
        apiService = ApiService()
        authService = AuthService()
        notificationService = NotificationService(context)
        storageService = StorageService(context)

        // Repositories
        userRepository = UserRepository()
        itemRepository = ItemRepository()
        settingsRepository = SettingsRepository()

        // UseCases
        getUserUseCase = GetUserUseCase(userRepository)
        getItemsUseCase = GetItemsUseCase(itemRepository)
        updateSettingsUseCase = UpdateSettingsUseCase(settingsRepository)
    }
}