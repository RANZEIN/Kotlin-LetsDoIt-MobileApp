package com.example.letsdoit_tugasbesar.data.api

import com.example.letsdoit_tugasbesar.data.model.Task
import retrofit2.Response
import retrofit2.http.*

interface TaskApiService {
    @GET("tasks")
    suspend fun getAllTasks(): Response<List<Task>>
    
    @GET("tasks/{id}")
    suspend fun getTaskById(@Path("id") id: String): Response<Task>
    
    @POST("tasks")
    suspend fun createTask(@Body task: Task): Response<Task>
    
    @PUT("tasks/{id}")
    suspend fun updateTask(@Path("id") id: String, @Body task: Task): Response<Task>
    
    @DELETE("tasks/{id}")
    suspend fun deleteTask(@Path("id") id: String): Response<Unit>
}

