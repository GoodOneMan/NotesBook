package com.notebook.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.notebook.navigation.Destination

@Composable
fun StartScreen(navController : NavController) {
    Column() {
        Text( text = "start screen")
        Button(
            onClick = {navController.navigate(Destination.RECORDSCREEN.route)}
        ) {
            Text(text = "Record")
        }
    }

}