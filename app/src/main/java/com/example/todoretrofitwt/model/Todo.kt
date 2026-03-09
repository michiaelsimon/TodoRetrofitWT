package com.example.todoretrofitwt.model

//No need to implement data class Success here,
//it's already implemented in the sealed interface TodoUiState in the TodoViewModel

data class Todo(
    var userID: Int,
    var id: Int,
    var title: String,
    var completed: Boolean
)
