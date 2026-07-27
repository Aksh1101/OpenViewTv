package com.aksh.openviewtv.feature.details


import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.aksh.openviewtv.core.model.Video
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun DetailsScreen(
    video: Video,
    onWatchNow: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = Modifier
            .fillMaxSize(),
        shape = RectangleShape
    ) {

        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            // Background Image
            AsyncImage(
                model = video.thumbnailUrl,
                contentDescription = video.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Fit,
                alpha = 0.5f
            )

            // Dark overlay
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Color.Black.copy(alpha = 0.45f)
                    )
            )

            // Content on top
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 72.dp, bottom = 72.dp)
                    .width(550.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = video.title,
                    style = MaterialTheme.typography.displayMedium,
                    color = Color.White
                )

                Text(
                    text = "By ${video.source ?: "Pixabay"}",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.LightGray
                )

                Text(
                    text = video.description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White,
                    maxLines = 3
                )

                Spacer(modifier = Modifier.height(12.dp))

                TvButton(
                    text = "Watch Now",
                    icon = Icons.Default.PlayArrow,
                    onClick = onWatchNow,
                    modifier = Modifier
                        .width(240.dp)
                        .height(56.dp)
                )

                TvButton(
                    text = "Add to Favorites",
                    icon = Icons.Default.Star,
                    onClick = {},
                    modifier = Modifier
                        .width(240.dp)
                        .height(56.dp)
                )
            }
        }
    }
}


@Composable
fun TvButton(
    text: String,
    onClick: () -> Unit,
    icon: ImageVector? = null,
    modifier: Modifier = Modifier
) {
    var isFocused by remember { mutableStateOf(false) }

    val containerColor by animateColorAsState(
        targetValue = if (isFocused) Color(0xFF2196F3) else MaterialTheme.colorScheme.primary,
        label = ""
    )

    val scale by animateFloatAsState(
        targetValue = if (isFocused) 1.08f else 1f,
        label = ""
    )

    val elevation by animateDpAsState(
        targetValue = if (isFocused) 12.dp else 2.dp,
        label = ""
    )

    Button(
        onClick = onClick,
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .onFocusChanged {
                isFocused = it.isFocused
            },
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = elevation
        )
    ) {

        icon?.let {
            Icon(
                imageVector = it,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))
        }

        Text(text)
    }
}