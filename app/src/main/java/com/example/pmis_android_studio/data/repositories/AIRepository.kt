package com.example.pmis_android_studio.data.repositories

import com.example.pmis_android_studio.data.models.AiRequestModel
import com.example.pmis_android_studio.data.storage.AiRequestDao
import kotlinx.coroutines.flow.Flow

class AiRepository(private val dao: AiRequestDao) {

    fun getAllRequests(): Flow<List<AiRequestModel>> = dao.getAllRequests()

    suspend fun insertRequest(request: AiRequestModel) = dao.insertRequest(request)

    suspend fun deleteRequest(request: AiRequestModel) = dao.deleteRequest(request)
}
