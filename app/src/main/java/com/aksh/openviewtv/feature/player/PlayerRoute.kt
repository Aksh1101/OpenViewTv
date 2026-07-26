package com.aksh.openviewtv.feature.player

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.aksh.openviewtv.core.data.FakeVideoRepository

@Composable
fun PlayerRoute(
    videoId: String
) {

    val video = remember(videoId) {
        FakeVideoRepository.getVideo(videoId)
    }

    if (video == null) {

        Text("Video not found")

        return
    }

    PlayerScreen(video)

}