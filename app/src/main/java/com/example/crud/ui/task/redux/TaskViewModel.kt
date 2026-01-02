package com.example.crud.ui.task.redux

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.crud.domain.usecase.CreateTaskUseCase
import com.example.crud.domain.usecase.DeleteTaskUseCase
import com.example.crud.domain.usecase.GetTasksUseCase
import com.example.crud.domain.usecase.UpdateTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject


@HiltViewModel
class TaskViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val createTaskUseCase: CreateTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {

    private val store = TaskStore(
        initialState = TaskState(),
        scope = viewModelScope
    ) { state, action ->
        taskReducer(
            state,
            action,
            getTasksUseCase,
            createTaskUseCase,
            updateTaskUseCase,
            deleteTaskUseCase
        )
    }

    val state = store.state

    fun dispatch(action: TaskAction) {
        store.dispatch(action)
    }
}
