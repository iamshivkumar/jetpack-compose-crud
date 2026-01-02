package com.example.crud

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.crud.ui.demo.CoroutineDemoScreen
import com.example.crud.ui.task.TaskViewModel
import com.example.crud.ui.task.TasksScreen
import com.example.crud.ui.theme.CrudTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CrudApp()
        }
    }
}




@Composable
fun CrudApp() {
    CrudTheme {
        val viewModel: TaskViewModel = hiltViewModel()
        TasksScreen(viewModel = viewModel)
    }
}



//
//@Preview(showBackground = true)
//@Composable
//fun CrudPreview() {
//    CrudTheme {
//
//    }
//}