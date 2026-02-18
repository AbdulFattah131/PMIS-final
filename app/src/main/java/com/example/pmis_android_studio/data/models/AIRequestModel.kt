package com.example.pmis_android_studio.data.models

import androidx.room.ColumnInfo
import androidx.room.Entity

@Entity(tableName = "ai_requests")
data class AiRequestModel(
    @ColumnInfo(name = "prompt") val prompt: String,
    @ColumnInfo(name = "response") val response: String,
    @ColumnInfo(name = "date") val date: Long
) : BaseModel() // BaseModel has id, createdAt, updatedAt
