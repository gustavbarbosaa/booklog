package br.com.mentis.logbook.app.navigation.hosts
import android.window.SplashScreen
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import br.com.mentis.logbook.app.navigation.MainScreen
import br.com.mentis.logbook.app.navigation.enums.Destination
import br.com.mentis.logbook.app.navigation.enums.RootDestination
import br.com.mentis.logbook.feature.home.HomeScreen
import br.com.mentis.logbook.feature.splash.SplashScreen

@Composable
fun RootNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = RootDestination.SPLASH.route,
        modifier = modifier
    ) {
        composable(RootDestination.SPLASH.route) {
            SplashScreen(
                onContinue = {
                    navController.navigate(Destination.HOME.route) {
                        popUpTo(RootDestination.SPLASH.route) {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Destination.HOME.route) {
            MainScreen()
        }
    }
}