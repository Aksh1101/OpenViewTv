package com.aksh.openviewtv.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.aksh.openviewtv.feature.details.DetailsRoute
import com.aksh.openviewtv.feature.details.DetailsScreen
import com.aksh.openviewtv.feature.home.HomeRoute
import com.aksh.openviewtv.feature.home.HomeScreen
import com.aksh.openviewtv.feature.player.PlayerRoute
import com.aksh.openviewtv.feature.player.PlayerScreen
import com.aksh.openviewtv.feature.splash.SplashScreen

@Composable
fun AppNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Destination.Splash.route
    ) {

        composable(Destination.Splash.route) {
            SplashScreen(
                onFinished = {
                    navController.navigate(Destination.Home.route) {
                        popUpTo(Destination.Splash.route) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Destination.Home.route) {
            HomeRoute(
                onVideoClick = { videoId ->
                    navController.navigate(
                        Destination.Details.createRoute(videoId)
                    )
                }
            )
        }

        composable(
            route = Destination.Details.route
        ) { backStackEntry ->

            val videoId =
                backStackEntry.arguments?.getString("videoId").orEmpty()

            DetailsRoute(
                videoId = videoId,
                onWatchNow = {
                    navController.navigate(
                        Destination.Player.createRoute(videoId)
                    )
                }
            )
        }

        composable(
            route = Destination.Player.route
        ) { backStackEntry ->

            val videoId =
                backStackEntry.arguments?.getString("videoId").orEmpty()

            PlayerRoute(
                videoId = videoId
            )
        }
    }
}