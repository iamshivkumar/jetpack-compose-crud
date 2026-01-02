package com.example.crud.ui.task.redux

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TaskStore(
    initialState: TaskState,
    private val scope: CoroutineScope,
    private val reducer: (
        TaskState,
        TaskAction
    ) -> ReduceResult<TaskState, TaskAction>
) {
    private val _state = MutableStateFlow(initialState)
    val state: StateFlow<TaskState> = _state

    fun dispatch(action: TaskAction) {
        val result = reducer(_state.value, action)
        _state.value = result.state

        result.effect?.let { effect ->
            scope.launch {
                effect(::dispatch)
            }
        }
    }
}

