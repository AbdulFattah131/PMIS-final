package com.example.pmis_android_studio.data.storage

import androidx.room.Dao
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

data class DailyTaskStats(
    val date: Long,
    val completed: Int,
    val pending: Int
)

data class DailyFinanceStats(
    val date: Long,
    val income: Float,
    val expense: Float
)

@Dao
interface AnalyticsDao {

    // Tasks grouped by day
    @Query("""
        SELECT (dueDate / 1000) * 1000 AS date, 
               SUM(CASE WHEN isDone = 1 THEN 1 ELSE 0 END) AS completed,
               SUM(CASE WHEN isDone = 0 THEN 1 ELSE 0 END) AS pending
        FROM tasks
        GROUP BY (dueDate / 1000)
        ORDER BY date ASC
    """)
    fun getDailyTaskStats(): Flow<List<DailyTaskStats>>

    // Finance grouped by day
    @Query("""
        SELECT (date / 1000) * 1000 AS date,
               SUM(CASE WHEN type='income' THEN amount ELSE 0 END) AS income,
               SUM(CASE WHEN type='expense' THEN amount ELSE 0 END) AS expense
        FROM transactions
        GROUP BY (date / 1000)
        ORDER BY date ASC
    """)
    fun getDailyFinanceStats(): Flow<List<DailyFinanceStats>>
}
