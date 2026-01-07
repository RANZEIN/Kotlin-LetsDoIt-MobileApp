package com.example.letsdoit_tugasbesar.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.letsdoit_tugasbesar.data.model.Task
import com.example.letsdoit_tugasbesar.data.model.TaskStatus
import com.example.letsdoit_tugasbesar.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {
    
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()
    
    private val _selectedTask = MutableStateFlow<Task?>(null)
    val selectedTask: StateFlow<Task?> = _selectedTask.asStateFlow()
    
    private val _uiState = MutableStateFlow<TaskUiState>(TaskUiState.Idle)
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()
    
    private val _filterStatus = MutableStateFlow<TaskFilter?>(null)
    val filterStatus: StateFlow<TaskFilter?> = _filterStatus.asStateFlow()
    
    init {
        loadTasks()
    }
    
    fun loadTasks() {
        viewModelScope.launch {
            _uiState.value = TaskUiState.Loading
            repository.getAllTasks()
                .fold(
                    onSuccess = { taskList ->
                        _tasks.value = taskList
                        _uiState.value = TaskUiState.Success
                    },
                    onFailure = { error ->
                        _uiState.value = TaskUiState.Error(error.message ?: "Unknown error")
                    }
                )
        }
    }
    
    fun getTaskById(id: String) {
        viewModelScope.launch {
            _uiState.value = TaskUiState.Loading
            repository.getTaskById(id)
                .fold(
                    onSuccess = { task ->
                        _selectedTask.value = task
                        _uiState.value = TaskUiState.Success
                    },
                    onFailure = { error ->
                        _uiState.value = TaskUiState.Error(error.message ?: "Unknown error")
                    }
                )
        }
    }
    
    fun createTask(task: Task) {
        viewModelScope.launch {
            _uiState.value = TaskUiState.Loading
            repository.createTask(task)
                .fold(
                    onSuccess = { createdTask ->
                        // Update state langsung supaya UI tidak perlu refresh manual
                        _tasks.value = _tasks.value + createdTask
                        _uiState.value = TaskUiState.Success
                    },
                    onFailure = { error ->
                        _uiState.value = TaskUiState.Error(error.message ?: "Failed to create task")
                    }
                )
        }
    }
    
    fun updateTask(id: String, task: Task) {
        viewModelScope.launch {
            _uiState.value = TaskUiState.Loading
            repository.updateTask(id, task)
                .fold(
                    onSuccess = { updatedTask ->
                        // Ganti task lama di list dengan yang baru
                        _tasks.value = _tasks.value.map { existing ->
                            if (existing.id == updatedTask.id) updatedTask else existing
                        }
                        _selectedTask.value = null
                        _uiState.value = TaskUiState.Success
                    },
                    onFailure = { error ->
                        _uiState.value = TaskUiState.Error(error.message ?: "Failed to update task")
                    }
                )
        }
    }
    
    fun deleteTask(id: String) {
        viewModelScope.launch {
            _uiState.value = TaskUiState.Loading
            repository.deleteTask(id)
                .fold(
                    onSuccess = {
                        // Hapus dari state saat ini
                        _tasks.value = _tasks.value.filterNot { it.id == id }
                        _uiState.value = TaskUiState.Success
                    },
                    onFailure = { error ->
                        _uiState.value = TaskUiState.Error(error.message ?: "Failed to delete task")
                    }
                )
        }
    }
    
    fun toggleTaskStatus(task: Task) {
        val newStatus = if (task.status == TaskStatus.PENDING) {
            TaskStatus.COMPLETED
        } else {
            TaskStatus.PENDING
        }
        val updatedTask = task.copy(status = newStatus)
        if (task.id != null) {
            updateTask(task.id, updatedTask)
        }
    }
    
    fun setFilter(filter: TaskFilter?) {
        _filterStatus.value = filter
    }
    
    fun getFilteredTasks(): List<Task> {
        val allTasks = _tasks.value
        return when (_filterStatus.value) {
            TaskFilter.TODAY -> {
                val today = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault())
                    .format(java.util.Date())
                allTasks.filter { it.dueDate == today }
            }
            TaskFilter.PENDING -> allTasks.filter { it.status == TaskStatus.PENDING }
            TaskFilter.COMPLETED -> allTasks.filter { it.status == TaskStatus.COMPLETED }
            null -> allTasks
        }
    }
    
    fun clearSelectedTask() {
        _selectedTask.value = null
    }
}

sealed class TaskUiState {
    object Idle : TaskUiState()
    object Loading : TaskUiState()
    object Success : TaskUiState()
    data class Error(val message: String) : TaskUiState()
}

enum class TaskFilter {
    TODAY,
    PENDING,
    COMPLETED
}

