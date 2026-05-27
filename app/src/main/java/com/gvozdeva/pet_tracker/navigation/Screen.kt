package com.gvozdeva.pet_tracker.navigation

sealed class Screen(val route: String) {
    object Home: Screen("home")
    object PetProfile: Screen("pet_profile")
    object ActionHistory: Screen("action_history")
    object Settings: Screen("settings")
}