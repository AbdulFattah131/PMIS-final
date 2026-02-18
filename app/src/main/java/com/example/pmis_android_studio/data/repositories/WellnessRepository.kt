package com.example.pmis_android_studio.data.repositories

import com.example.pmis_android_studio.data.models.WellnessEntryModel
import com.example.pmis_android_studio.data.storage.WellnessDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WellnessRepository(private val dao: WellnessDao) {

    suspend fun saveEntry(entry: WellnessEntryModel) {
        dao.insertEntry(entry)
    }
    suspend fun insertEntry(entry: WellnessEntryModel) {
        dao.insertEntry(entry)
    }
    fun getAllEntries(): Flow<List<WellnessEntryModel>> {
        return dao.getAllEntries()
    }

    fun getWeeklyAverageMood(startDate: Long): Flow<Float> {
        return dao.getWeeklyAverageMood(startDate)
            .map { it ?: 0f }
    }

    fun getWeeklyAverageSleep(startDate: Long): Flow<Float> {
        return dao.getWeeklyAverageSleep(startDate)
            .map { it ?: 0f }
    }
}
