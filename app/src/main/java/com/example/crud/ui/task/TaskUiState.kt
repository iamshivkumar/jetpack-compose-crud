package com.example.crud.ui.task

import com.example.crud.domain.model.Task

sealed interface TaskUiState {
    object Loading : TaskUiState
    data class Success(val tasks: List<Task>) : TaskUiState
    data class Error(val message: String) : TaskUiState
}
