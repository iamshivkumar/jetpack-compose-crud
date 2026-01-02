package com.example.crud.ui.task.redux

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TaskStore(
    initialState: TaskState,
    private val reducer: (TaskState, TaskAction) -> TaskState
) {
    private val _state = MutableStateFlow(initialState)
    val state: StateFlow<TaskState> = _state

    fun dispatch(action: TaskAction) {
        _state.value = reducer(_state.value, action)
    }
}


