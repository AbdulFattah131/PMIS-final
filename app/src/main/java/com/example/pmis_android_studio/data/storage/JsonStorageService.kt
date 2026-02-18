package com.example.pmis_android_studio.data.storage

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.File

class JsonStorageService<T>(
    private val context: Context,
    private val fileName: String,
    private val typeToken: TypeToken<List<T>>
) {

    private val gson = Gson()

    fun save(data: List<T>) {
        val json = gson.toJson(data)
        val file = File(context.filesDir, fileName)
        file.writeText(json)
    }

    fun load(): MutableList<T> {
        val file = File(context.filesDir, fileName)
        if (!file.exists()) return mutableListOf()

        val json = file.readText()
        return gson.fromJson(json, typeToken.type) ?: mutableListOf()
    }
}