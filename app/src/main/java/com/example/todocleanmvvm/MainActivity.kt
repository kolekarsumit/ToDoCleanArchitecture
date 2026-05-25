package com.example.todocleanmvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import com.example.todocleanmvvm.ui.screens.ToDoListScreen
import com.example.todocleanmvvm.ui.theme.TODOCleanMvvmTheme
import com.example.todocleanmvvm.viewModel.TaskViewModel
import com.example.todocleanmvvm.viewModel.TaskViewModelFactory

class MainActivity : ComponentActivity() {
    private val ViewModel : TaskViewModel by viewModels {
        TaskViewModelFactory(application)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TODOCleanMvvmTheme {
                ToDoListScreen(ViewModel)
            }
        }
    }
}
