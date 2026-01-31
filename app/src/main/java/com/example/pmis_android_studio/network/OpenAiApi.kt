package com.example.pmis_android_studio.network

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface OpenAiApi {
    @POST("v1/chat/completions")
    fun chat(
        @Header("Authorization") auth: String,
        @Body body: ChatRequest
    ): Call<ChatResponse>
    data class ChatRequest(
        val model: String,
        val messages: List<Message>
    )


    data class Message(
        val role: String, // "user", "assistant", or "system"
        val content: String
    )


    data class ChatResponse(
        val id: String,
        val choices: List<Choice>
    )


    data class Choice(
        val message: Message)
}