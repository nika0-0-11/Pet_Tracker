package com.gvozdeva.pet_tracker.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.gvozdeva.pet_tracker.ui_model.ActionHistoryScreen
import com.gvozdeva.pet_tracker.ui_model.HomeScreen
import com.gvozdeva.pet_tracker.ui_model.PetProfileScreen
import com.gvozdeva.pet_tracker.ui_model.SettingsScreen

@Composable
fun PetTrackerNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen(
                onProfileClick = { navController.navigate(Screen.PetProfile.route) },
                onHistoryClick = { navController.navigate(Screen.ActionHistory.route) },
                onSettingsClick = { navController.navigate(Screen.Settings.route) }
            )
        }

        composable(route = Screen.PetProfile.route) {
            PetProfileScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(route = Screen.ActionHistory.route) {
            ActionHistoryScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(route = Screen.Settings.route) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}