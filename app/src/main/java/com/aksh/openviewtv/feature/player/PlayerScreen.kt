package com.aksh.openviewtv.feature.player

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.aksh.openviewtv.core.model.Video

@Composable
fun PlayerScreen(
    video: Video,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val exoPlayer = remember(context) {
        ExoPlayer.Builder(context).build()
    }
    val videoUrl = video.videoUrl ?: return

    LaunchedEffect(video.videoUrl) {
        val mediaItem = MediaItem.fromUri(video.videoUrl)

        exoPlayer.setMediaItem(mediaItem)
        exoPlayer.prepare()
        exoPlayer.play()
    }

    exoPlayer.addListener(object : Player.Listener {

        override fun onPlaybackStateChanged(playbackState: Int) {
            Log.d("Player", "State = $playbackState")
        }

        override fun onPlayerError(error: PlaybackException) {
            Log.e("Player", "Error", error)
        }

        override fun onIsPlayingChanged(isPlaying: Boolean) {
            Log.d("Player", "Playing = $isPlaying")
        }
    })

    AndroidView(
        modifier = modifier.fillMaxSize(),
        factory = {
            PlayerView(it).apply {
                player = exoPlayer
                useController = true
            }
        }
    )

    DisposableEffect(exoPlayer) {
        onDispose {
            exoPlayer.release()
        }
    }
}