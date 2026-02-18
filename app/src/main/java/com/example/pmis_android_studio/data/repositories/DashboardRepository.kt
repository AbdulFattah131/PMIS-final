package com.example.pmis_android_studio.data.repositories

import com.example.pmis_android_studio.data.models.DashboardStatsModel
import com.example.pmis_android_studio.data.storage.AppDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class DashboardRepository(private val db: AppDatabase) {

    fun getDashboardStats(): Flow<DashboardStatsModel> {

        return combine(
            listOf(
                db.taskDao().getTotalCount().map { it as Number? },
                db.taskDao().getPendingCount().map { it as Number? },
                db.taskDao().getCompletedCount().map { it as Number? },
                db.noteDao().getTotalCount().map { it as Number? },
                db.transactionDao().getTotalIncome().map { it as Number? },
                db.transactionDao().getTotalExpenses().map { it as Number? }
            )
        ) { values ->

            val totalTasks = values[0]?.toInt() ?: 0
            val pendingTasks = values[1]?.toInt() ?: 0
            val completedTasks = values[2]?.toInt() ?: 0
            val totalNotes = values[3]?.toInt() ?: 0
            val income = values[4]?.toFloat() ?: 0f
            val expenses = values[5]?.toFloat() ?: 0f

            DashboardStatsModel(
                totalTasks = totalTasks,
                pendingTasks = pendingTasks,
                completedTasks = completedTasks,
                totalNotes = totalNotes,
                totalIncome = income,
                totalExpenses = expenses,
                balance = income - expenses
            )
        }
    }

}
