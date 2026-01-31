package com.example.pmis_android_studio.domain.usecases


import com.example.pmis_android_studio.data.models.Settings
import com.example.pmis_android_studio.data.repositories.SettingsRepository


class UpdateSettingsUseCase(private val repository: SettingsRepository) {
    fun execute(settings: Settings) {
        repository.updateSettings(settings)
    }
}