package com.example.pmis_android_studio.data.repositories

import com.example.pmis_android_studio.data.models.NoteModel
import com.example.pmis_android_studio.data.storage.NoteDao
import kotlinx.coroutines.flow.Flow

class NoteRepository(private val noteDao: NoteDao) {

    fun getAllNotes(): Flow<List<NoteModel>> = noteDao.getAllNotes()

    fun searchNotes(query: String): Flow<List<NoteModel>> = noteDao.searchNotes(query)

    suspend fun insertNote(note: NoteModel) = noteDao.insertNote(note)

    suspend fun updateNote(note: NoteModel) = noteDao.updateNote(note)

    suspend fun deleteNote(note: NoteModel) = noteDao.deleteNote(note)

    fun getTotalCount(): Flow<Int> = noteDao.getTotalCount()
}
