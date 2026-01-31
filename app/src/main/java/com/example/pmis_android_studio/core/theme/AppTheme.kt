package com.example.pmis_android_studio.core.theme

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate

object AppTheme {
    fun applyDarkTheme(isDark: Boolean) {
        if (isDark) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }
}