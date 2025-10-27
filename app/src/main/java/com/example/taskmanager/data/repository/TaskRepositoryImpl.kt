package com.example.taskmanager.data.repository

import com.example.taskmanager.data.dao.TaskDao
import com.example.taskmanager.data.entity.TaskEntity
import com.example.taskmanager.domain.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(private val taskDao: TaskDao) : TaskRepository {

    override fun getTasks(): Flow<List<Task>> {
        return taskDao.getAll().map {
            it.map { entity ->
                Task(entity.id, entity.title, entity.description, entity.isCompleted)
            }
        }

    }

    override suspend fun saveTask(task: Task) {
        taskDao.insert(TaskEntity(task.id, task.title, task.description, task.isCompleted))
    }

    override suspend fun deleteTask(id: Int) {
        val task = taskDao.getTaskById(id)
        task.let {
            taskDao.delete(it)
        }
    }

    override suspend fun toggleCompletionStatus(id: Int) {
        val task = taskDao.getTaskById(id)
        task.let {
            taskDao.updateStatus(id, !it.isCompleted)
        }
    }
}