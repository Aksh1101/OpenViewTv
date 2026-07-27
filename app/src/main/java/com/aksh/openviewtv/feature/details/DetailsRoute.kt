package com.aksh.openviewtv.feature.details

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.aksh.openviewtv.feature.home.HomeViewModel

@Composable
fun DetailsRoute(
    homeViewModel: HomeViewModel,
    onWatchNow: () -> Unit
) {

    val selectedVideo =
        homeViewModel.selectedVideo.collectAsStateWithLifecycle()

    val video = selectedVideo.value

    if (video == null) {
        Text("Video not selected")
        return
    }

    DetailsScreen(
        video = video,
        onWatchNow = onWatchNow
    )
}