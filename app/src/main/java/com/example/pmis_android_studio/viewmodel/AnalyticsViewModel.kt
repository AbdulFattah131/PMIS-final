package com.example.pmis_android_studio.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pmis_android_studio.data.repositories.AnalyticsRepository
import com.example.pmis_android_studio.data.storage.DailyTaskStats
import com.example.pmis_android_studio.data.storage.DailyFinanceStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AnalyticsViewModel(private val repository: AnalyticsRepository) : ViewModel() {

    private val _taskStats = MutableStateFlow<List<DailyTaskStats>>(emptyList())
    val taskStats: StateFlow<List<DailyTaskStats>> get() = _taskStats

    private val _financeStats = MutableStateFlow<List<DailyFinanceStats>>(emptyList())
    val financeStats: StateFlow<List<DailyFinanceStats>> get() = _financeStats

    init {
        fetchStats()
    }

    private fun fetchStats() {
        viewModelScope.launch {
            repository.getTaskStats().collect { _taskStats.value = it }
        }
        viewModelScope.launch {
            repository.getFinanceStats().collect { _financeStats.value = it }
        }
    }
}
