package com.example.pmis_android_studio.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pmis_android_studio.data.models.TaskModel
import com.example.pmis_android_studio.data.repositories.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = TaskRepository(application)

    private val _tasks = MutableStateFlow<List<TaskModel>>(emptyList())
    val tasks: StateFlow<List<TaskModel>> get() = _tasks

    private val _pendingCount = MutableStateFlow(0)
    val pendingCount: StateFlow<Int> get() = _pendingCount

    private val _completedCount = MutableStateFlow(0)
    val completedCount: StateFlow<Int> get() = _completedCount

    init {
        refreshTasks()
        observeCounts()
    }

    // Load all tasks once
    fun refreshTasks() {
        viewModelScope.launch {
            _tasks.value = repository.getAllTasks()
        }
    }

    // Collect the flows for pending & completed counts continuously
    private fun observeCounts() {
        viewModelScope.launch {
            repository.getPendingCount().collectLatest { count ->
                _pendingCount.value = count
            }
        }

        viewModelScope.launch {
            repository.getCompletedCount().collectLatest { count ->
                _completedCount.value = count
            }
        }
    }

    fun addTask(task: TaskModel) = viewModelScope.launch {
        repository.addTask(task)
        refreshTasks()
    }

    fun toggleTask(task: TaskModel) = viewModelScope.launch {
        task.isDone = !task.isDone
        repository.updateTask(task)
        refreshTasks()
    }

    fun deleteTask(task: TaskModel) = viewModelScope.launch {
        repository.deleteTask(task)
        refreshTasks()
    }
}
