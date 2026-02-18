package com.example.pmis_android_studio.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pmis_android_studio.data.models.DashboardStatsModel
import com.example.pmis_android_studio.data.storage.AppDatabase
import com.example.pmis_android_studio.data.repositories.DashboardRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DashboardViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val repository = DashboardRepository(db)

    private val _stats = MutableStateFlow(DashboardStatsModel())
    val stats: StateFlow<DashboardStatsModel> get() = _stats

    init {
        refreshStats()
    }

    fun refreshStats() {
        viewModelScope.launch {
            repository.getDashboardStats().collect { dashboardStats ->
                _stats.value = dashboardStats
            }
        }
    }
}
