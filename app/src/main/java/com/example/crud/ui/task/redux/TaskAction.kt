package com.example.crud.ui.task.redux

import com.example.crud.domain.model.Task

sealed interface TaskAction {

    // UI intents
    object LoadTasks : TaskAction
    data class SaveTask(val task: Task) : TaskAction
    data class DeleteTask(val id: String) : TaskAction

    // Results (from repository)
    data class TasksLoaded(val tasks: List<Task>) : TaskAction
    data class TaskSaved(val task: Task) : TaskAction
    data class TaskDeleted(val id: String) : TaskAction
    data class Error(val message: String) : TaskAction
}
