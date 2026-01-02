package com.example.crud.ui.task.redux

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.crud.domain.model.Task
import com.example.crud.repository.TaskRepository
import com.example.crud.ui.task.TaskUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class TaskViewModel @Inject constructor(
    private val repository: TaskRepository
): ViewModel() {
    private val store = TaskStore(
        initialState = TaskState(),
        reducer = ::taskReducer
    )

    val state = store.state

    fun dispatch(action: TaskAction) {
        when (action) {

            TaskAction.LoadTasks -> {
                store.dispatch(action)
                viewModelScope.launch {
                    try {
                        val tasks = repository.getTasks()
                        store.dispatch(TaskAction.TasksLoaded(tasks))
                    } catch (e: Exception) {
                        store.dispatch(
                            TaskAction.Error(e.message ?: "Error")
                        )
                    }
                }
            }

            is TaskAction.SaveTask -> {
                viewModelScope.launch {
                    try {
                        val saved =
                            if (action.task.id.isBlank())
                                repository.createTask(action.task)
                            else
                                repository.updateTask(action.task)

                        store.dispatch(TaskAction.TaskSaved(saved))
                    } catch (e: Exception) {
                        store.dispatch(
                            TaskAction.Error(e.message ?: "Error")
                        )
                    }
                }
            }

            is TaskAction.DeleteTask -> {
                viewModelScope.launch {
                    try {
                        repository.deleteTask(action.id)
                        store.dispatch(TaskAction.TaskDeleted(action.id))
                    } catch (e: Exception) {
                        store.dispatch(
                            TaskAction.Error(e.message ?: "Error")
                        )
                    }
                }
            }

            else -> store.dispatch(action)
        }
    }


}