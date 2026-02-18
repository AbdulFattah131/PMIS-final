package com.example.pmis_android_studio.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wellness")
data class WellnessEntryModel(

    @PrimaryKey
    val date: Long, // One row per day (use start-of-day timestamp)

    val mood: Int,          // 1–5 scale
    val sleepHours: Float,  // hours slept
    val note: String?       // optional note
)
