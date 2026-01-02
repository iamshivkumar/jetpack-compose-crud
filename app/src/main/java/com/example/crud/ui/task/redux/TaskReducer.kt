package com.example.crud.ui.task.redux

import com.example.crud.domain.model.Task

fun taskReducer(
    state: TaskState,
    action: TaskAction
): TaskState {
    return when (action) {

        TaskAction.LoadTasks ->
            state.copy(loading = true, error = null)

        is TaskAction.TasksLoaded ->
            state.copy(
                loading = false,
                tasks = action.tasks
            )

        is TaskAction.TaskSaved ->
            state.copy(
                tasks = state.tasks.upsert(action.task)
            )

        is TaskAction.TaskDeleted ->
            state.copy(
                tasks = state.tasks.filterNot { it.id == action.id }
            )

        is TaskAction.Error ->
            state.copy(
                loading = false,
                error = action.message
            )

        else -> state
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