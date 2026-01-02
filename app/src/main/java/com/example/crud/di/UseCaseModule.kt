package com.example.crud.di

import com.example.crud.domain.repository.TaskRepository
import com.example.crud.domain.usecase.CreateTaskUseCase
import com.example.crud.domain.usecase.DeleteTaskUseCase
import com.example.crud.domain.usecase.GetTasksUseCase
import com.example.crud.domain.usecase.UpdateTaskUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

// di/UseCaseModule.kt
@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    @Provides
    fun provideGetTasksUseCase(repository: TaskRepository) = GetTasksUseCase(repository)

    @Provides
    fun provideCreateTaskUseCase(repository: TaskRepository) = CreateTaskUseCase(repository)

    @Provides
    fun provideUpdateTaskUseCase(repository: TaskRepository) = UpdateTaskUseCase(repository)

    @Provides
    fun provideDeleteTaskUseCase(repository: TaskRepository) = DeleteTaskUseCase(repository)
}
