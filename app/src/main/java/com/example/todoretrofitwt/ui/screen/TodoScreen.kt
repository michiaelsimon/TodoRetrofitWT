package com.example.todoretrofitwt.ui.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todoretrofitwt.ui.component.TodoList
import com.example.todoretrofitwt.viewmodel.TodoViewModel


@Composable
fun TodoScreen(
    modifier: Modifier = Modifier,
    todoViewModel: TodoViewModel = viewModel()
) {
    TodoList(
        modifier = modifier,
        todos = todoViewModel.todos
    )
}