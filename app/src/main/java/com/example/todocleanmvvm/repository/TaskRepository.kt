package com.example.todocleanmvvm.repository

import com.example.todocleanmvvm.data.room_database.TaskDao
import com.example.todocleanmvvm.data.room_database.TaskItem
import kotlinx.coroutines.flow.Flow

class TaskRepository(private val dao : TaskDao) {

    fun getAllTask() : Flow<List<TaskItem>>{
        return dao.getAllTask()
    }

    suspend fun insert(task : TaskItem){
        dao.insert(task)
    }

    suspend fun update(task: TaskItem){
        dao.update(task)
    }

    suspend fun delete(task: TaskItem){
        dao.delete(task)
    }
}