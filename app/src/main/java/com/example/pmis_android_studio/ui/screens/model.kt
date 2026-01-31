package com.example.pmis_android_studio.ui.screens.home.model

data class DashboardCard(
    val title: String,
    val progress: Int,
    val subText: String
)

data class SuggestionCard(
    val title: String,
    val progress: Int
)