package com.aksh.openviewtv.feature.home



import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun HomeRoute(
    onVideoClick: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    HomeScreen(
        categories = uiState.categories,
        isLoading = uiState.isLoading,
        error = uiState.error,
        onVideoClick = { video ->
            viewModel.selectVideo(video)
            onVideoClick()
        }
    )
}