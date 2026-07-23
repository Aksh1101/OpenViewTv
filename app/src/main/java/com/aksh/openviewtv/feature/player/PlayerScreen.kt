package com.aksh.openviewtv.feature.player

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun PlayerScreen(
    videoId: String
) {
    Text("Player: $videoId")
}