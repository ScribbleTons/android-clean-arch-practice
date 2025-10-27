package com.example.taskmanager.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskmanager.domain.model.Task
import com.example.taskmanager.domain.usecase.TaskUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(private val useCases: TaskUseCases) : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    init {
        viewModelScope.launch {
            useCases.getTasks().collect { it ->
                _tasks.value = it
            }
        }
    }

    fun addTask(title: String, desc: String) {
        viewModelScope.launch {
            useCases.createTask(Task(title = title, description = desc, isCompleted = false))
        }
    }

    fun toggleTaskStatus(id: Int) {
        viewModelScope.launch {
            useCases.toggleStatus(id)
        }
    }

    fun deleteTask(id: Int) {
        viewModelScope.launch {
            useCases.deleteTask(id)
        }
    }

}