package com.aksh.openviewtv.navigation

sealed interface Destination {

    val route: String

    data object Splash : Destination {
        override val route = "splash"
    }

    data object Home : Destination {
        override val route = "home"
    }

    data object Details : Destination {
        override val route = "details"
    }

    data object Player : Destination {
        override val route = "player"
    }
}