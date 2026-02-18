package com.example.pmis_android_studio.data.storage

import androidx.room.*
import com.example.pmis_android_studio.data.models.AiRequestModel
import kotlinx.coroutines.flow.Flow

@Dao
interface AiRequestDao {

    @Query("SELECT * FROM ai_requests ORDER BY date DESC")
    fun getAllRequests(): Flow<List<AiRequestModel>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRequest(request: AiRequestModel)

    @Delete
    suspend fun deleteRequest(request: AiRequestModel)
}
