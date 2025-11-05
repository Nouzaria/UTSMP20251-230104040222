package id.antasari.uts_mp_230104040222

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import id.antasari.uts_mp_230104040222.ui.screen.DashboardScreen
import id.antasari.uts_mp_230104040222.ui.screen.LoginScreen
import id.antasari.uts_mp_230104040222.ui.screen.SplashScreen

// Definisikan rute/screen kita
object AppRoutes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val DASHBOARD = "dashboard/{username}" // {username} adalah argumen

    // Helper untuk membuat rute dashboard dengan username
    fun dashboardScreen(username: String) = "dashboard/$username"
}

@Composable
fun AppNavigation(userPreferences: UserPreferences) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.SPLASH // Mulai dari Splash Screen
    ) {
        // 1. Splash Screen
        composable(AppRoutes.SPLASH) {
            SplashScreen(navController = navController, userPreferences = userPreferences)
        }

        // 2. Login Screen
        composable(AppRoutes.LOGIN) {
            LoginScreen(navController = navController, userPreferences = userPreferences)
        }

        // 3. Dashboard Screen
        composable(
            route = AppRoutes.DASHBOARD,
            arguments = listOf(navArgument("username") { type = NavType.StringType })
        ) { backStackEntry ->
            // Ambil argumen username
            val username = backStackEntry.arguments?.getString("username") ?: "User"
            DashboardScreen(
                navController = navController,
                userPreferences = userPreferences,
                username = username
            )
        }
    }
}