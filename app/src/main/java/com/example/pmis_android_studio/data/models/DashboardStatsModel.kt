package com.example.pmis_android_studio.data.models

data class DashboardStatsModel(
    val totalTasks: Int = 0,
    val pendingTasks: Int = 0,
    val completedTasks: Int = 0,
    val totalNotes: Int = 0,
    val totalIncome: Float = 0f,
    val totalExpenses: Float = 0f,
    val balance: Float = 0f
)