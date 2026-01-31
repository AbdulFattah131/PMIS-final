package com.example.pmis_android_studio.services

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PmisAiManager {

    // For now, no network call, no API key
    // Just return a static tip to prevent crashes
    suspend fun getAiAdvice(query: String): String? {
        return try {
            // Simulate AI response
            "Remember to take short breaks and stay focused!"
        } catch (e: Exception) {
            null
        }
    }
}