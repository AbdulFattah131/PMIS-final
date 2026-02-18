package com.example.pmis_android_studio.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskModel(
    @PrimaryKey(autoGenerate = true)
    var id: Long = 0,           // primary key
    var title: String,           // task title
    var isDone: Boolean = false, // task status
    var dueDate: Long? = null,   // optional due date
    var createdAt: Long = System.currentTimeMillis(),
    var updatedAt: Long = System.currentTimeMillis()
)
