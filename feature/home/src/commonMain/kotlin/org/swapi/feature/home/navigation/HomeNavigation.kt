package org.swapi.feature.home.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import org.swapi.feature.home.HomeRoute

const val HOME_ROUTE = "home_route"

fun NavController.navigateToHomeScreen() {
    if (this.currentDestination?.route !== HOME_ROUTE) {
        this.navigate(route = HOME_ROUTE) {
            launchSingleTop = true
        }
    }
}

fun NavGraphBuilder.homeScreen() {
    composable(route = HOME_ROUTE) {
        HomeRoute()
    }
}