package com.example.pmis_android_studio.services

import okhttp3.*
import org.json.JSONObject
import java.io.IOException
import okhttp3.MediaType.Companion.toMediaTypeOrNull

fun getAIResponse(prompt: String, onResult: (String) -> Unit) {
    val client = OkHttpClient()
    val json = JSONObject()
    json.put("model", "gpt-3.5-turbo")
    json.put("messages", listOf(JSONObject().put("role", "user").put("content", prompt)))

    val body = RequestBody.create(
        "application/json; charset=utf-8".toMediaTypeOrNull(),
        json.toString()
    )

    val request = Request.Builder()
        .url("https://api.openai.com/v1/chat/completions")
        .post(body)
        .build()

    client.newCall(request).enqueue(object : Callback {
        override fun onFailure(call: Call, e: IOException) {
            onResult("Error: ${e.message}")
        }
        override fun onResponse(call: Call, response: Response) {
            val jsonResponse = JSONObject(response.body!!.string())
            val text = jsonResponse.getJSONArray("choices")
                .getJSONObject(0)
                .getJSONObject("message")
                .getString("content")
            onResult(text)
        }
    })
}
