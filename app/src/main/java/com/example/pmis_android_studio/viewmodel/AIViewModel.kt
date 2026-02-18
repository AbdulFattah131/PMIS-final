package com.example.pmis_android_studio.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pmis_android_studio.data.models.AiRequestModel
import com.example.pmis_android_studio.data.repositories.AiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AiViewModel(private val repository: AiRepository) : ViewModel() {

    private val _requests = MutableStateFlow<List<AiRequestModel>>(emptyList())
    val requests: StateFlow<List<AiRequestModel>> get() = _requests

    init {
        fetchRequests()
    }

    fun fetchRequests() {
        viewModelScope.launch {
            repository.getAllRequests().collect { _requests.value = it }
        }
    }

    fun sendPrompt(prompt: String, response: String) {
        val entry = AiRequestModel(
            prompt = prompt,
            response = response,
            date = System.currentTimeMillis()
        )
        viewModelScope.launch {
            repository.insertRequest(entry)
            fetchRequests()
        }
    }

    fun deleteRequest(request: AiRequestModel) {
        viewModelScope.launch {
            repository.deleteRequest(request)
            fetchRequests()
        }
    }
}
