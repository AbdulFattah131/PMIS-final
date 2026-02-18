package com.example.pmis_android_studio.data.repositories

import com.example.pmis_android_studio.data.storage.AnalyticsDao
import com.example.pmis_android_studio.data.storage.DailyTaskStats
import com.example.pmis_android_studio.data.storage.DailyFinanceStats
import kotlinx.coroutines.flow.Flow

class AnalyticsRepository(private val analyticsDao: AnalyticsDao) {

    fun getTaskStats(): Flow<List<DailyTaskStats>> = analyticsDao.getDailyTaskStats()
    fun getFinanceStats(): Flow<List<DailyFinanceStats>> = analyticsDao.getDailyFinanceStats()
}
