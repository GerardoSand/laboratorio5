package com.pdm0126.laboratorio5

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.pdm0126.laboratorio5.screens.TaskListScreen
import com.pdm0126.laboratorio5.viewModel.GeneralViewModel
import kotlinx.serialization.Serializable

@Serializable
object TaskListRoute

@Composable
fun AppNavigation(viewModel: GeneralViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = TaskListRoute) {
        composable<TaskListRoute> {
            TaskListScreen(viewModel = viewModel)
        }
    }
}
