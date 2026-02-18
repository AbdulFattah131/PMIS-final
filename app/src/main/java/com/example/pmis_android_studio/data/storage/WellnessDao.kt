package com.example.pmis_android_studio.data.storage

import androidx.room.*
import com.example.pmis_android_studio.data.models.WellnessEntryModel
import kotlinx.coroutines.flow.Flow

@Dao
interface WellnessDao {

    // Insert or replace (ensures one per day)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: WellnessEntryModel)

    @Update
    suspend fun updateEntry(entry: WellnessEntryModel)

    // Get all entries
    @Query("SELECT * FROM wellness ORDER BY date DESC")
    fun getAllEntries(): Flow<List<WellnessEntryModel>>

    // Weekly average mood (last 7 days)
    @Query("""
        SELECT AVG(mood) 
        FROM wellness 
        WHERE date >= :startDate
    """)
    fun getWeeklyAverageMood(startDate: Long): Flow<Float?>

    // Weekly average sleep (last 7 days)
    @Query("""
        SELECT AVG(sleepHours) 
        FROM wellness 
        WHERE date >= :startDate
    """)
    fun getWeeklyAverageSleep(startDate: Long): Flow<Float?>
}
