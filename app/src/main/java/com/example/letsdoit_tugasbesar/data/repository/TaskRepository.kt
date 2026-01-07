package com.example.letsdoit_tugasbesar.data.repository

import com.example.letsdoit_tugasbesar.data.api.RetrofitClient
import com.example.letsdoit_tugasbesar.data.api.TaskApiService
import com.example.letsdoit_tugasbesar.data.model.Task
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TaskRepository {
    private val apiService: TaskApiService = RetrofitClient.taskApiService
    
    suspend fun getAllTasks(): Result<List<Task>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getAllTasks()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to fetch tasks: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getTaskById(id: String): Result<Task> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getTaskById(id)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to fetch task: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createTask(task: Task): Result<Task> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.createTask(task)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to create task: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun updateTask(id: String, task: Task): Result<Task> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.updateTask(id, task)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to update task: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun deleteTask(id: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.deleteTask(id)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Failed to delete task: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

