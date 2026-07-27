package com.aksh.openviewtv.feature.home

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aksh.openviewtv.core.model.Video
import com.aksh.openviewtv.core.model.VideoCategory
import com.aksh.openviewtv.feature.home.components.CategorySection
import com.aksh.openviewtv.feature.home.components.HomeHeader

@Composable
fun HomeScreen(
    categories: List<VideoCategory>,
    isLoading: Boolean,
    error: String?,
    onVideoClick: (Video) -> Unit,
    modifier: Modifier = Modifier
) {

    when {
        isLoading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        error != null -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = error)
            }
        }

        else -> {
            LazyColumn(
                modifier = modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {

                item {
                    HomeHeader()
                }

                items(
                    items = categories,
                    key = { it.title }
                ) { category ->

                    CategorySection(
                        category = category,
                        onVideoClick = { video ->
                            Log.d("OpenViewTV", "Clicked Video: ${video.id}")
                            onVideoClick(video)
                        }
                    )
                }
            }
        }
    }
}