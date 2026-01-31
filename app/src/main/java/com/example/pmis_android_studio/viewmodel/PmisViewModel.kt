package com.example.pmis_android_studio.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pmis_android_studio.repository.PmisRepository
import com.example.pmis_android_studio.network.ApiClient
import com.example.pmis_android_studio.network.OpenAiApi.ChatRequest
import com.example.pmis_android_studio.network.OpenAiApi.ChatResponse
import com.example.pmis_android_studio.network.OpenAiApi.Message
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PmisViewModel(private val repository: PmisRepository) : ViewModel() {

    // LiveData to observe AI responses
    val aiResponse = MutableLiveData<String>()

    // Function to request AI task summary via repository (optional)
    fun requestTaskSummary(taskDescription: String) {
        viewModelScope.launch {
            val result = repository.generateTaskSummary(taskDescription)
            aiResponse.value = result
        }
    }

    // Function to make real API call to OpenAI (API key removed for now)
    fun callAi(messageText: String) {
        val request = ChatRequest(
            model = "gpt-3.5-turbo",
            messages = listOf(
                Message(role = "user", content = messageText)
            )
        )

        // Using empty string as placeholder for now
        ApiClient.api.chat("Bearer ", request)
            .enqueue(object : Callback<ChatResponse> {
                override fun onResponse(call: Call<ChatResponse>, response: Response<ChatResponse>) {
                    val reply = response.body()?.choices?.get(0)?.message?.content
                    aiResponse.postValue(reply ?: "No response from AI")
                }

                override fun onFailure(call: Call<ChatResponse>, t: Throwable) {
                    aiResponse.postValue("Error: ${t.message}")
                    t.printStackTrace()
                }
            })
    }
}