package com.example.crud.ui.task

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.crud.domain.model.Task
import com.example.crud.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class TaskViewModel @Inject constructor(
    private val repository: TaskRepository
): ViewModel() {
    private val _uiState = MutableStateFlow<TaskUiState>(TaskUiState.Loading)

    val uiState: StateFlow<TaskUiState> = _uiState

    init {
        loadTasks()
    }

    fun loadTasks(){
        viewModelScope.launch {
            _uiState.value = TaskUiState.Loading
            try {
               val tasks = repository.getTasks()
                _uiState.value = TaskUiState.Success(tasks)
            } catch (
                e: Exception
            ) {
                _uiState.value = TaskUiState.Error(
                    e.message ?: "Something went wrong"
                )
            }
        }
    }

    fun saveTask(task: Task) {
        viewModelScope.launch {
            val current = _uiState.value
            if (current !is TaskUiState.Success) return@launch

            try {
                val savedTask =
                    if (task.id.isBlank()) repository.createTask(task)
                    else repository.updateTask(task)

                _uiState.value = current.copy(
                    tasks = current.tasks.upsert(savedTask)
                )
            } catch (e: Exception) {
                _uiState.value = TaskUiState.Error(e.message ?: "Error")
            }
        }
    }


    fun deleteTask(id: String) {
        viewModelScope.launch {
            val current = _uiState.value
            if (current !is TaskUiState.Success) return@launch

            try {
                repository.deleteTask(id)

                _uiState.value = current.copy(
                    tasks = current.tasks.filterNot { it.id == id }
                )
            } catch (e: Exception) {
                _uiState.value = TaskUiState.Error(e.message ?: "Error")
            }
        }
    }
}




private fun List<Task>.upsert(task: Task): List<Task> {
    val index = indexOfFirst { it.id == task.id }
    return if (index == -1) {
        this + task
    } else {
        toMutableList().apply { set(index, task) }
    }
}
