package com.example.crud.domain.repository

import com.example.crud.domain.model.Task

interface TaskRepository {
    suspend fun getTasks(): List<Task>

    suspend fun createTask(
        task: Task
    ): Task

    suspend fun updateTask(
        task: Task
    ): Task

    suspend fun deleteTask(id: String)
}