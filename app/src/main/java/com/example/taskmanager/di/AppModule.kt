package com.example.taskmanager.di

import android.app.Application
import androidx.room.Room
import com.example.taskmanager.data.AppDatabase
import com.example.taskmanager.data.dao.TaskDao
import com.example.taskmanager.data.repository.TaskRepository
import com.example.taskmanager.data.repository.TaskRepositoryImpl
import com.example.taskmanager.domain.usecase.*

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(app: Application): AppDatabase =
        Room.databaseBuilder(app, AppDatabase::class.java, "task_manager_database").build()

    @Provides
    fun provideTaskDao(db: AppDatabase) = db.taskDao()

    @Provides
    @Singleton
    fun provideTaskRepository(taskDao: TaskDao): TaskRepository = TaskRepositoryImpl(taskDao)

    @Provides
    @Singleton
    fun provideTaskUseCases(taskRepository: TaskRepository) = TaskUseCases(
        getTasks = GetTasks(taskRepository),
        createTask = CreateTask(taskRepository),
        toggleStatus = ToggleTaskStatus(taskRepository),
        deleteTask = DeleteTask(taskRepository)
    )

}