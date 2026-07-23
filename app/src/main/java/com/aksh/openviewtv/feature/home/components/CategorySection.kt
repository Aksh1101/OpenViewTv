package com.aksh.openviewtv.feature.home.components


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aksh.openviewtv.core.model.Video
import com.aksh.openviewtv.core.model.VideoCategory

@Composable
fun CategorySection(
    category: VideoCategory,
    onVideoClick: (Video) -> Unit,
    modifier: Modifier = Modifier
) {

    Column(modifier = modifier) {

        Text(
            text = category.title,
            style = MaterialTheme.typography.headlineSmall,
            modifier = modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {

            items(items = category.videos,
                key = {it.id}
            ) { video ->

                VideoCard(
                    video = video,
                    onClick = onVideoClick
                )

            }
        }
    }
}