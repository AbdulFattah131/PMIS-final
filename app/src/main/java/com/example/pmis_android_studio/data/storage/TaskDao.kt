package com.example.pmis_android_studio.data.storage

import androidx.room.*
import com.example.pmis_android_studio.data.models.TaskModel
import kotlinx.coroutines.flow.Flow


@Dao
interface TaskDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: TaskModel)

    @Update
    suspend fun update(task: TaskModel)

    @Delete
    suspend fun delete(task: TaskModel)

    @Query("SELECT * FROM tasks ORDER BY dueDate ASC")
    suspend fun getAllTasks(): List<TaskModel>

    @Query("SELECT COUNT(*) FROM tasks")
    fun getTotalCount(): Flow<Int>
    @Query("SELECT COUNT(*) FROM tasks WHERE isDone = 0")
    fun getPendingCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM tasks WHERE isDone = 1")
    fun getCompletedCount(): Flow<Int>
}
