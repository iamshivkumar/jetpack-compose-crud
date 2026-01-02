package com.example.crud.ui.task.redux

import com.example.crud.domain.model.Task
import com.example.crud.domain.usecase.CreateTaskUseCase
import com.example.crud.domain.usecase.DeleteTaskUseCase
import com.example.crud.domain.usecase.GetTasksUseCase
import com.example.crud.domain.usecase.UpdateTaskUseCase

fun taskReducer(
    state: TaskState,
    action: TaskAction,
    getTasks: GetTasksUseCase,
    createTask: CreateTaskUseCase,
    updateTask: UpdateTaskUseCase,
    deleteTask: DeleteTaskUseCase
): ReduceResult<TaskState, TaskAction> {

    return when (action) {

        TaskAction.LoadTasks -> {
            if (state.loading) return RR(state)

            RR(
                state.copy(loading = true, error = null)
            ) { dispatch ->
                try {
                    val tasks = getTasks()
                    dispatch(TaskAction.TasksLoaded(tasks))
                } catch (e: Exception) {
                    dispatch(
                        TaskAction.Error(e.message ?: "Failed to load tasks")
                    )
                }
            }
        }

        is TaskAction.TasksLoaded -> {
            RR(
                state.copy(
                    loading = false,
                    tasks = action.tasks
                )
            )
        }

        is TaskAction.SaveTask -> {
            RR(state) { dispatch ->
                try {
                    val saved =
                        if (action.task.id.isBlank())
                            createTask(action.task)
                        else
                            updateTask(action.task)

                    dispatch(TaskAction.TaskSaved(saved))
                } catch (e: Exception) {
                    dispatch(
                        TaskAction.Error(e.message ?: "Save failed")
                    )
                }
            }
        }

        is TaskAction.TaskSaved -> {
            RR(
                state.copy(
                    tasks = state.tasks.upsert(action.task)
                )
            )
        }

        is TaskAction.DeleteTask -> {
            RR(state) { dispatch ->
                try {
                    deleteTask(action.id)
                    dispatch(TaskAction.TaskDeleted(action.id))
                } catch (e: Exception) {
                    dispatch(
                        TaskAction.Error(e.message ?: "Delete failed")
                    )
                }
            }
        }

        is TaskAction.TaskDeleted -> {
            RR(
                state.copy(
                    tasks = state.tasks.filterNot { it.id == action.id }
                )
            )
        }

        is TaskAction.Error -> {
            RR(
                state.copy(
                    loading = false,
                    error = action.message
                )
            )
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