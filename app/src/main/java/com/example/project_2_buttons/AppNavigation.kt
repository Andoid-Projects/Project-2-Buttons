package com.example.project_2_buttons

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation(modifier: Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "Intro_Button", modifier = modifier) {
        composable("Intro_Button") { Intro_Button(navController = navController) }
        composable("page2") { page2() }
    }
}
