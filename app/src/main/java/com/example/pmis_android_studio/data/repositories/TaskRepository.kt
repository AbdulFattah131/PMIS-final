package com.example.pmis_android_studio.data.repositories

import android.content.Context
import com.example.pmis_android_studio.data.models.TaskModel
import com.example.pmis_android_studio.data.models.TaskItem
import com.example.pmis_android_studio.data.storage.DatabaseProvider
import com.example.pmis_android_studio.data.storage.JsonStorageService
import com.google.gson.reflect.TypeToken

class TaskRepository(context: Context) {

    private val taskDao = DatabaseProvider.getDatabase(context).taskDao()

    suspend fun addTask(task: TaskModel) = taskDao.insert(task)
    suspend fun updateTask(task: TaskModel) = taskDao.update(task)
    suspend fun getAllTasks() = taskDao.getAllTasks()
    suspend fun getPendingCount() = taskDao.getPendingCount()
    suspend fun getCompletedCount() = taskDao.getCompletedCount()

    suspend fun deleteTask(task: TaskModel) = taskDao.delete(task)
    private val storage = JsonStorageService<TaskItem>(
        context = context,
        fileName = "tasks.json",
        typeToken = object : TypeToken<List<TaskItem>>() {}
    )

    private var tasks = storage.load()

    fun getAll(): List<TaskItem> = tasks

    fun add(task: TaskItem) {
        tasks.add(task)
        storage.save(tasks)
    }

    fun toggle(task: TaskItem) {
        task.isDone = !task.isDone
        storage.save(tasks)
    }

    fun delete(task: TaskItem) {
        tasks.remove(task)
        storage.save(tasks)
    }
}