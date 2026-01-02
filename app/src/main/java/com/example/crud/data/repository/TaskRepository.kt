package com.example.crud.data.repository

import com.example.crud.data.remote.TaskApi
import com.example.crud.domain.model.Task
import com.example.crud.domain.repository.TaskRepository

class TaskRepositoryImpl(
    private val api: TaskApi
) : TaskRepository {
    override suspend fun getTasks(): List<Task> {
        val response = api.getTasks()
        if (response.isSuccessful) {
            return response.body().orEmpty()
        } else {
            throw Exception("Failed to load tasks")
        }
    }

    override suspend fun createTask(
        task: Task
    ): Task {
        val response = api.createTask(
            task
        )
        return response.body()
            ?: throw Exception("Failed to create task")
    }

    override suspend fun updateTask(
        task: Task
    ): Task {
        val response = api.updateTask(
            task.id,
            task
        )
        return response.body()
            ?: throw Exception("Failed to update task")
    }

    override suspend fun deleteTask(id: String) {
        val response = api.deleteTask(id)
        if (!response.isSuccessful) {
            throw Exception("Failed to delete task")
        }
    }
}