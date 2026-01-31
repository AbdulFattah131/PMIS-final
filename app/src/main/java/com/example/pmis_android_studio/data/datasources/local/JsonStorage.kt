package com.example.pmis_android_studio.data.datasources.local

import android.content.Context
import org.json.JSONObject
import java.io.File


class JsonStorage(private val context: Context) {


    private val fileName = "fyp_data.json"


    private fun getFile(): File {
        return File(context.filesDir, fileName)
    }


    // Save JSON object
    fun saveData(key: String, value: String) {
        val file = getFile()
        val json = if(file.exists()) {
            JSONObject(file.readText())
        } else {
            JSONObject()
        }
        json.put(key, value)
        file.writeText(json.toString())
    }


    // Read JSON object
    fun getData(key: String, default: String = ""): String {
        val file = getFile()
        if(!file.exists()) return default
        val json = JSONObject(file.readText())
        return json.optString(key, default)
    }
}