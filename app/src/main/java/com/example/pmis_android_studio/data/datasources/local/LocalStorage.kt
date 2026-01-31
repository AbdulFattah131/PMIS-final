package com.example.pmis_android_studio.data.datasources.local

import android.content.Context
import android.content.SharedPreferences
import com.example.pmis_android_studio.data.models.Settings

class LocalStorage(context: Context) {

    private val prefs = context.getSharedPreferences("fyp_local_data", Context.MODE_PRIVATE)


    // Save string
    fun saveString(key: String, value: String) {
        prefs.edit().putString(key, value).apply()
    }


    // Get string
    fun getString(key: String, default: String = ""): String {
        return prefs.getString(key, default) ?: default
    }


    // Save boolean
    fun saveBoolean(key: String, value: Boolean) {
        prefs.edit().putBoolean(key, value).apply()
    }


    // Get boolean
    fun getBoolean(key: String, default: Boolean = false): Boolean {
        return prefs.getBoolean(key, default)
    }


    // Remove key
    fun remove(key: String) {
        prefs.edit().remove(key).apply()

    }
}