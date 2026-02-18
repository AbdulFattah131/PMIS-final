package com.example.pmis_android_studio.data.models

import androidx.room.PrimaryKey

open class BaseModel {
    @PrimaryKey(autoGenerate = true)
    var id: Long = 0
    var createdAt: Long = System.currentTimeMillis()
    var updatedAt: Long = System.currentTimeMillis()
}