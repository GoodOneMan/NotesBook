package com.notebook.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

@Composable
fun AddScreen(navController : NavController) {

    Column(
        Modifier.fillMaxSize()
    ) {
        var title by remember { mutableStateOf("") }
        var content by remember {mutableStateOf("")}

        OutlinedTextField(
            value = title,
            onValueChange = {
                title = it
            },
            label = {Text("title")}
        )

        OutlinedTextField(
            value = content,
            minLines = 1,
            onValueChange = {
                content = it
            },
            label = {Text("content")}
        )
    }
}