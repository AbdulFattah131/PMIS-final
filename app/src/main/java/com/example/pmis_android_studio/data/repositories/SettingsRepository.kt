package com.example.pmis_android_studio.data.repositories

import com.example.pmis_android_studio.data.models.Settings

class SettingsRepository {

    private var settings = Settings()

    fun getSettings(): Settings {
        return settings
    }

    fun updateSettings(newSettings: Settings) {
        settings = newSettings
    }
}