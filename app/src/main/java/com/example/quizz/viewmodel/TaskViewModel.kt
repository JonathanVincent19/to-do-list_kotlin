package com.example.quizz.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quizz.data.Task
import com.example.quizz.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Date

class TaskViewModel : ViewModel() {
    private val taskRepository = TaskRepository()
    
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()
    
    init {
        loadTasks()
    }
    
    private fun loadTasks() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                taskRepository.getAllTasks().collect { taskList ->
                    _tasks.value = taskList
                    _isLoading.value = false
                }
            } catch (e: Exception) {
                _error.value = e.message
                _isLoading.value = false
            }
        }
    }
    
    fun addTask(name: String, date: Date) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val task = Task(
                    name = name,
                    date = date,
                    isCompleted = false,
                    createdAt = Date()
                )
                val result = taskRepository.addTask(task)
                if (result.isFailure) {
                    _error.value = result.exceptionOrNull()?.message
                }
                _isLoading.value = false
            } catch (e: Exception) {
                _error.value = e.message
                _isLoading.value = false
            }
        }
    }

    // Tambahkan function ini di TaskViewModel
    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            try {
                val result = taskRepository.toggleTaskCompletion(task.id, !task.isCompleted)
                if (result.isFailure) {
                    _error.value = result.exceptionOrNull()?.message
                }
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
    
    fun deleteTask(task: Task) {
        viewModelScope.launch {
            try {
                val result = taskRepository.deleteTask(task.id)
                if (result.isFailure) {
                    _error.value = result.exceptionOrNull()?.message
                }
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    // Tambahkan function ini di TaskViewModel
    fun updateTask(task: Task, newName: String, newDate: Date) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val updatedTask = task.copy(
                    name = newName,
                    date = newDate
                )
                val result = taskRepository.updateTask(updatedTask)
                if (result.isFailure) {
                    _error.value = result.exceptionOrNull()?.message
                }
                _isLoading.value = false
            } catch (e: Exception) {
                _error.value = e.message
                _isLoading.value = false
            }
        }
    }
    
    fun clearError() {
        _error.value = null
    }
}
