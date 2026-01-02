package com.example.crud.ui.task.redux

import com.example.crud.domain.model.Task

data class TaskState(
    val loading: Boolean = false,
    val tasks: List<Task> = emptyList(),
    val error: String? = null
)

