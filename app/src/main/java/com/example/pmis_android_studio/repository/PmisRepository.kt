package com.example.pmis_android_studio.repository

import com.example.pmis_android_studio.BuildConfig
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PmisRepository {

    // Initialize the AI model
    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = BuildConfig.API_KEY
    )

    // Suspend function to call the AI
    suspend fun generateTaskSummary(prompt: String): String {
        return withContext(Dispatchers.IO) {
            try {
                val response = generativeModel.generateContent(prompt)
                response.text ?: "No response from AI" // default if null
            } catch (e: Exception) {
                "Error: ${e.message}"
            }
        }
    }
}