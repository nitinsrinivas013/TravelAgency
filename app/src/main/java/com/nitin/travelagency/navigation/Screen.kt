package com.nitin.travelagency.navigation


sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Home : Screen("home")

    object Explore : Screen("explore")
    object Planner : Screen("planner")
    object Profile : Screen("profile")
    object Details : Screen("details/{destinationId}") {
        fun createRoute(id: String) = "details/$id"
    }
}