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

        const val ARG_VIDEO_ID = "videoId"

        override val route = "details/{$ARG_VIDEO_ID}"

        fun createRoute(videoId: String): String =
            "details/$videoId"
    }

    data object Player : Destination {

        const val ARG_VIDEO_ID = "videoId"

        override val route = "player/{$ARG_VIDEO_ID}"

        fun createRoute(videoId: String): String =
            "player/$videoId"
    }
}