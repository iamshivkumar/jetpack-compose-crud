package com.example.crud.domain.usecase

import com.example.crud.domain.model.Task
import com.example.crud.domain.repository.TaskRepository
import javax.inject.Inject

class UpdateTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task: Task) = repository.updateTask(task)
}


