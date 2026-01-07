package com.example.letsdoit_tugasbesar.data.model

import com.google.gson.annotations.SerializedName

data class Task(
    @SerializedName("id")
    val id: String? = null,
    
    @SerializedName("title")
    val title: String,
    
    @SerializedName("description")
    val description: String,
    
    @SerializedName("dueDate")
    val dueDate: String,
    
    @SerializedName("status")
    val status: TaskStatus = TaskStatus.PENDING,
    
    @SerializedName("priority")
    val priority: TaskPriority = TaskPriority.MEDIUM
)

enum class TaskStatus(val displayName: String) {
    @SerializedName("pending")
    PENDING("Belum Selesai"),
    
    @SerializedName("completed")
    COMPLETED("Selesai")
}

enum class TaskPriority(val displayName: String, val color: String) {
    @SerializedName("low")
    LOW("Rendah", "#4CAF50"),
    
    @SerializedName("medium")
    MEDIUM("Sedang", "#FF9800"),
    
    @SerializedName("high")
    HIGH("Tinggi", "#F44336")
}

