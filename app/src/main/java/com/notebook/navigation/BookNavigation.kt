package com.notebook.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.notebook.screens.AddScreen
import com.notebook.screens.MainScreen
import com.notebook.screens.RecordScreen
import com.notebook.screens.StartScreen

class BookNavigation {
}

sealed class NavRoute(val route: String){
    object StartScreen: NavRoute("StartScreen")
    object MainScreen: NavRoute("MainScreen")
    object AddScreen: NavRoute("AddScreen")
    object RecordScreen: NavRoute("RecordScreen")
}

@Composable
fun BookNavigationHost(){

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = NavRoute.StartScreen.route){
        composable(NavRoute.StartScreen.route) { StartScreen(navController) }
        composable(NavRoute.MainScreen.route) { MainScreen(navController) }
        composable(NavRoute.AddScreen.route) { AddScreen(navController) }
        composable(NavRoute.RecordScreen.route) { RecordScreen(navController) }
    }
}