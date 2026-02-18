package com.example.pmis_android_studio.data.storage

import androidx.room.*
import com.example.pmis_android_studio.data.models.NoteModel
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    // Get all notes ordered by last updated
    @Query("SELECT * FROM notes ORDER BY updatedAt DESC")
    fun getAllNotes(): Flow<List<NoteModel>>

    // Search notes by title or content
    @Query("""
        SELECT * FROM notes 
        WHERE title LIKE '%' || :query || '%' 
        OR content LIKE '%' || :query || '%' 
        ORDER BY updatedAt DESC
    """)
    fun searchNotes(query: String): Flow<List<NoteModel>>

    // Insert a new note
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: NoteModel)

    // Update an existing note
    @Update
    suspend fun updateNote(note: NoteModel)

    // Get total notes count (FOR DASHBOARD)
    @Query("SELECT COUNT(*) FROM notes")
    fun getTotalCount(): Flow<Int>

    // Delete a note
    @Delete
    suspend fun deleteNote(note: NoteModel)
}
