package com.aksh.openviewtv.feature.details


import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.aksh.openviewtv.core.data.FakeVideoRepository

@Composable
fun DetailsRoute(
    videoId: String,
    onWatchNow: () -> Unit
) {
    val video = remember(videoId) {
        FakeVideoRepository.getVideo(videoId)
    }

    if (video == null) {
        Text("Video not found")
        return
    }

    DetailsScreen(
        video = video,
        onWatchNow = onWatchNow
    )
}