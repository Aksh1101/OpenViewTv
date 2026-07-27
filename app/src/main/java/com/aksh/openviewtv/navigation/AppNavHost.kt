package com.aksh.openviewtv.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.aksh.openviewtv.feature.details.DetailsRoute
import com.aksh.openviewtv.feature.details.DetailsScreen
import com.aksh.openviewtv.feature.home.HomeRoute
import com.aksh.openviewtv.feature.home.HomeScreen
import com.aksh.openviewtv.feature.home.HomeViewModel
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
                onVideoClick = {
                    navController.navigate(Destination.Details.route)
                }
            )
        }

        composable(Destination.Details.route) {

            val parentEntry = remember(it) {
                navController.getBackStackEntry(Destination.Home.route)
            }

            val homeViewModel: HomeViewModel = hiltViewModel(parentEntry)

            DetailsRoute(
                homeViewModel = homeViewModel,
                onWatchNow = {
                    navController.navigate(Destination.Player.route)
                }
            )
        }

        composable(Destination.Player.route) {

            val parentEntry = remember(it) {
                navController.getBackStackEntry(Destination.Home.route)
            }

            val homeViewModel: HomeViewModel = hiltViewModel(parentEntry)

            PlayerRoute(
                homeViewModel = homeViewModel
            )
        }



    }
}