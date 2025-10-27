package com.example.taskmanager.domain.usecase

import com.example.taskmanager.data.repository.TaskRepository
import com.example.taskmanager.domain.model.Task

data class TaskUseCases(
    val getTasks: GetTasks,
    val createTask: CreateTask,
    val toggleStatus: ToggleTaskStatus,
    val deleteTask: DeleteTask
)

class GetTasks(
    private val taskRepository: TaskRepository){
    operator fun invoke() = taskRepository.getTasks()
}

class CreateTask(private val taskRepository: TaskRepository){
    suspend operator fun invoke(task: Task) = taskRepository.saveTask(task)
}

class ToggleTaskStatus(private val taskRepository: TaskRepository){
    suspend operator fun invoke(id: Int) = taskRepository.toggleCompletionStatus(id)
}

class DeleteTask (private val taskRepository: TaskRepository){
    suspend operator fun invoke(id: Int) = taskRepository.deleteTask(id)
}