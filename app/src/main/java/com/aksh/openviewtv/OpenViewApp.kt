package com.aksh.openviewtv

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.aksh.openviewtv.navigation.AppNavHost


@Composable
fun OpenViewApp() {
    val navController = rememberNavController()

    AppNavHost(
        navController = navController
    )
}