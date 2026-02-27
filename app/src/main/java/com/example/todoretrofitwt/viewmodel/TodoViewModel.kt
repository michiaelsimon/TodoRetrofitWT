package com.example.todoretrofitwt.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoretrofitwt.model.Todo
import com.example.todoretrofitwt.model.TodosApi
import kotlinx.coroutines.launch

class TodoViewModel: ViewModel() {
    /*
    mutableListOf<> did not update the Screen when API data is loaded.
    This made the Screen stay empty, even when the Data was loaded successfully.
    So I changed to mutableStateListOf<>, now it works fine
    */
    val todos = mutableStateListOf<Todo>()

    init {
        getTodosList()
    }

    private fun getTodosList() {
        Log.d("TODOVIEWMODEL", "Loading todos")
        viewModelScope.launch {
            var todosApi: TodosApi? = null
            try {
                todosApi = TodosApi!!.getInstance()
                todos.clear()
                todos.addAll(todosApi.getTodos())
                Log.d("TODOVIEWMODEL", "Loaded ${todos.size} todos")
            } catch (e: Exception) {
                Log.d("TODOVIEWMODEL",e.message.toString())
            }
        }
    }
}