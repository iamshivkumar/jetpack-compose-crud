package com.example.crud.ui.task

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.crud.domain.model.Task
import com.example.crud.ui.task.components.DeleteConfirmDialog
import com.example.crud.ui.task.components.TaskEditorMode
import com.example.crud.ui.task.components.WriteTaskDialog
import com.example.crud.ui.theme.CrudTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksScreen(modifier: Modifier = Modifier, viewModel: TaskViewModel) {

    val uiState by viewModel.uiState.collectAsState()

    var editorMode by remember { mutableStateOf<TaskEditorMode?>(null) }
    var deleteTask by remember { mutableStateOf<Task?>(null) }


    Scaffold(
        containerColor = MaterialTheme.colorScheme.surface,
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                  editorMode = TaskEditorMode.Add
                },

                ) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        },
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                title = {
                    Text("Crud")
                },
            )
        }
    ) { paddingValues ->
        when (uiState) {
            is TaskUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is TaskUiState.Success -> {
                LazyColumn(modifier = Modifier.padding(paddingValues)) {
                    items((uiState as TaskUiState.Success).tasks) { task ->
                        CrudItem(
                            task = task,
                            onEdit = {
                                editorMode = TaskEditorMode.Edit(task)
                            },
                            onDelete = {
                                deleteTask = task
                            }
                        )
                    }
                }
            }

            is TaskUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(PaddingValues(16.dp))
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        (uiState as TaskUiState.Error).message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }

    editorMode?.let {
        WriteTaskDialog(
            mode = it,
            onDismiss = { editorMode = null },
            onSave = { task ->
                viewModel.saveTask(task)
                editorMode = null
            }
        )
    }

    // DELETE dialog
    deleteTask?.let {
        DeleteConfirmDialog(
            taskTitle = it.title,
            onConfirm = {
                viewModel.deleteTask(it.id)
                deleteTask = null
            },
            onDismiss = { deleteTask = null }
        )
    }
}

@Composable
fun CrudItem(
    task: Task,
    onEdit: () -> Unit,
    onDelete: () -> Unit

) {
    ListItem(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onEdit()
            },
        trailingContent = {
            IconButton(
                onClick = onDelete
            ) {
                Icon(Icons.Default.Delete, contentDescription = null)
            }
        },
        headlineContent = {
            Text(task.title)
        },
        supportingContent = {
            Text(task.description)
        },
    )
}


@Preview(showBackground = true)
@Composable
fun TasksPagePreview() {
    CrudTheme {

    }
}