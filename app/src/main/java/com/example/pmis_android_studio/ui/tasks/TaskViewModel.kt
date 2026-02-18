package com.example.pmis_android_studio.ui.tasks

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.pmis_android_studio.data.models.TaskItem
import com.example.pmis_android_studio.data.repositories.TaskRepository

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = TaskRepository(application)

    private val _tasks = MutableLiveData<List<TaskItem>>()
    val tasks: LiveData<List<TaskItem>> = _tasks

    init {
        loadTasks()
    }

    private fun loadTasks() {
        _tasks.value = repository.getAll()
    }

    fun addTask(title: String) {
        repository.add(TaskItem(title = title))
        loadTasks()
    }

    fun toggleTask(task: TaskItem) {
        repository.toggle(task)
        loadTasks()
    }

    fun deleteTask(task: TaskItem) {
        repository.delete(task)
        loadTasks()
    }
}