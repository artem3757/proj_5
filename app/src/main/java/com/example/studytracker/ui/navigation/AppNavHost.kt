package com.example.studytracker.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

import com.example.studytracker.ui.viewModel.StudyViewModel
import com.example.studytracker.ui.screens.HomeScreen
import com.example.studytracker.ui.screens.DetailsScreen
import com.example.studytracker.ui.screens.SettingsScreen

@Serializable
object Home

@Serializable
data class Details(val id: Int)

@Serializable
object Settings


@Composable
fun AppNavHost(
    viewModel: StudyViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Home
    ) {

        composable<Home> {
            HomeScreen(
                viewModel = viewModel,
                onDetailsClick = { id ->
                    navController.navigate(Details(id))
                },
                onSettingsClick = {
                    navController.navigate(Settings)
                }
            )
        }

        composable<Details> { backStackEntry ->

            val route = backStackEntry.toRoute<Details>()

            DetailsScreen(
                id = route.id,
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Settings> {
            SettingsScreen(
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}