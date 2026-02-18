package com.example.pmis_android_studio.data.models

data class TaskItem(
    val title: String,
    var isDone: Boolean = false,
    val dueDate: Long? = null
)