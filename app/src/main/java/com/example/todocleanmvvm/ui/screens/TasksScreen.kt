package com.example.todocleanmvvm.ui.screens

import android.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.room.util.copy
import com.example.todocleanmvvm.data.room_database.TaskItem
import com.example.todocleanmvvm.ui.theme.grey
import com.example.todocleanmvvm.viewModel.TaskViewModel

@Composable
fun ToDoListScreen(viewModel: TaskViewModel){

    val tasks by  viewModel.allTasks.collectAsState()
    var taskToEdit by remember { mutableStateOf<TaskItem?>(null) }
    var showEditorDialog by remember { mutableStateOf(false) }
    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { taskToEdit = null
                          showEditorDialog=true},
                shape = RoundedCornerShape(20.dp),
                containerColor = Color(0xFF212529),
                contentColor = Color.White,
                elevation = FloatingActionButtonDefaults.elevation(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Task"
                )
                Text(
                    text = "New Task",
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
        ) {
            Text(
                text = "My Task",
                modifier = Modifier.padding(top = 32.dp),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF212529)
            )

            Text(
                text = "${tasks.filter { !it.isDone }.size} remaining today",
                color = Color.Gray
            )

            if (tasks.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                    Text(text = "No Task for today!",
                        color = grey
                    )
                }
            }
            else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(
                        items = tasks,
                        key = { it.id }
                    ){ task ->
                        ToDOItem(
                            item = task,
                            onEditClick = {
                                taskToEdit = task
                                showEditorDialog = true },
                            onDeleteClick = {viewModel.deleteTask(task)},
                            onCheckedChange = {checked -> viewModel.updateTask(task.copy(isDone = checked))}
                        )

                    }
                }
            }
        }
    }

    if( showEditorDialog ){
        TaskEditorDialog(
            task = taskToEdit,
            onSave = { newTask ->
               if(taskToEdit == null){
                   viewModel.addTask(TaskItem(taskName = newTask, isDone = false))
               }
                else{
                   taskToEdit?.let { viewModel.updateTask(it.copy(taskName = newTask)) }
               }
                showEditorDialog = false
                taskToEdit = null
            },
            onCancel = {
                showEditorDialog = false
                taskToEdit = null
            }
        )
    }

}