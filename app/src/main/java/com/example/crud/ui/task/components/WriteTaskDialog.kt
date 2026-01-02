package com.example.crud.ui.task.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.crud.domain.model.Task


sealed class TaskEditorMode {
    object Add : TaskEditorMode()
    data class Edit(val task: Task) : TaskEditorMode()
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WriteTaskDialog(
    mode: TaskEditorMode,
    onDismiss: () -> Unit,
    onSave: (Task) -> Unit
) {
    val isEdit = mode is TaskEditorMode.Edit
    val task = (mode as? TaskEditorMode.Edit)?.task

    var title by remember { mutableStateOf(task?.title.orEmpty()) }
    var description by remember { mutableStateOf(task?.description.orEmpty()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (isEdit) "Edit Task" else "Add Task")
        },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") }
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") }
                )
            }
        },
        confirmButton = {
            TextButton(
                enabled = title.isNotBlank() && description.isNotBlank(),
                onClick = {
                    onSave(
                        Task(
                            id = task?.id ?: "",
                            title = title,
                            description = description,
                            isCompleted = task?.isCompleted ?: false
                        )
                    )
                }
            ) {
                Text(if (isEdit) "Update" else "Create")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
