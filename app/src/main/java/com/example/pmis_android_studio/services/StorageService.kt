package com.example.pmis_android_studio.services


import android.content.Context
import android.content.SharedPreferences
import com.example.pmis_android_studio.data.models.Settings


class StorageService(context: Context) {


    private val prefs: SharedPreferences =
        context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)


    fun saveSettings(settings: Settings) {
        prefs.edit()
            .putBoolean("notificationsEnabled", settings.notificationsEnabled)
            .putBoolean("darkModeEnabled", settings.darkModeEnabled)
            .apply()
    }


    fun getSettings(): Settings {
        return Settings(
            notificationsEnabled = prefs.getBoolean("notificationsEnabled", true),
            darkModeEnabled = prefs.getBoolean("darkModeEnabled", false)
        )
    }
}