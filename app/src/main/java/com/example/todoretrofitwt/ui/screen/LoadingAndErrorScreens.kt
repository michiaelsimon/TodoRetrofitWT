package com.example.todoretrofitwt.ui.screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Text(modifier = modifier, text = "Loading...")
}
@Composable
fun ErrorScreen(modifier: Modifier = Modifier) {
    Text(modifier = modifier, text = "Error retrieving data from API.")
}