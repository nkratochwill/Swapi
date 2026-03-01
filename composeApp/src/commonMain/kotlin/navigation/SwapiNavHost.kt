package navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import org.swapi.feature.home.navigation.homeScreen
import org.swapi.feature.home.navigation.navigateToHomeScreen

@Composable
fun SwapiNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = START_ROUTE,
    ) {
        startScreen(onClick = { navController.navigateToHomeScreen() })
        homeScreen()
    }
}
