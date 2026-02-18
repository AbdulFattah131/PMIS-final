package com.example.pmis_android_studio.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pmis_android_studio.data.models.WellnessEntryModel
import com.example.pmis_android_studio.data.repositories.WellnessRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.util.Calendar

class WellnessViewModel(
    private val repository: WellnessRepository
) : ViewModel() {

    // Save today's wellness entry
    fun saveTodayEntry(
        mood: Int,
        sleepHours: Float,
        note: String?
    ) {
        val todayStart = getTodayStartMillis()

        val entry = WellnessEntryModel(
            date = todayStart,
            mood = mood,
            sleepHours = sleepHours,
            note = note
        )

        viewModelScope.launch {
            repository.insertEntry(entry)
        }
    }

    // Get weekly average mood as Flow
    fun getWeeklyAverageMood(): Flow<Float> {
        val sevenDaysAgo = getSevenDaysAgoMillis()
        return repository.getWeeklyAverageMood(sevenDaysAgo)
    }

    // Get weekly average sleep as Flow
    fun getWeeklyAverageSleep(): Flow<Float> {
        val sevenDaysAgo = getSevenDaysAgoMillis()
        return repository.getWeeklyAverageSleep(sevenDaysAgo)
    }

    // Helper: get start-of-day timestamp for today
    private fun getTodayStartMillis(): Long {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }

    // Helper: get timestamp for 7 days ago at start-of-day
    private fun getSevenDaysAgoMillis(): Long {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_YEAR, -7)
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }
}
