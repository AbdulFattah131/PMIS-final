package com.example.pmis_android_studio.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pmis_android_studio.data.models.NoteModel
import com.example.pmis_android_studio.data.repositories.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class NoteViewModel(private val repository: NoteRepository) : ViewModel() {

    private val _notes = MutableStateFlow<List<NoteModel>>(emptyList())
    val notes: StateFlow<List<NoteModel>> get() = _notes

    init {
        fetchNotes()
    }

    fun fetchNotes() {
        viewModelScope.launch {
            repository.getAllNotes().collect { _notes.value = it }
        }
    }

    fun searchNotes(query: String) {
        viewModelScope.launch {
            repository.searchNotes(query).collect { _notes.value = it }
        }
    }

    fun saveNote(note: NoteModel) {
        viewModelScope.launch {
            repository.insertNote(note)
            fetchNotes()
        }
    }

    fun updateNote(note: NoteModel) {
        viewModelScope.launch {
            note.updatedAt = System.currentTimeMillis()
            repository.updateNote(note)
            fetchNotes()
        }
    }

    fun deleteNote(note: NoteModel) {
        viewModelScope.launch {
            repository.deleteNote(note)
            fetchNotes()
        }
    }
}
