package com.notebook.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlaylistAddCircle
import androidx.compose.material.icons.filled.School
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.notebook.screens.AddScreen
import com.notebook.screens.MainScreen
import com.notebook.screens.RecordScreen
import com.notebook.screens.StartScreen


enum class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val contentDescription: String
) {
    STARTSCREEN("StartScreen", "Start", Icons.Default.Home, "StartScreen"),
    MAINSCREEN("MainScreen", "Main", Icons.Default.School, "MainScreen"),
    ADDSCREEN("AddScreen", "Add", Icons.Default.Add, "AddScreen"),
    RECORDSCREEN("RecordScreen", "Record", Icons.AutoMirrored.Filled.List, "RecordScreen")
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: Destination,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController,
        startDestination = startDestination.route
    ) {
        Destination.entries.forEach { destination ->
            composable(destination.route) {
                when (destination) {
                    Destination.STARTSCREEN -> StartScreen(navController)
                    Destination.MAINSCREEN -> MainScreen(navController)
                    Destination.ADDSCREEN -> AddScreen(navController)
                    Destination.RECORDSCREEN -> RecordScreen(navController)
                }
            }
        }
    }
}