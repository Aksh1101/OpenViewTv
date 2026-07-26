package com.aksh.openviewtv.feature.home


import com.aksh.openviewtv.core.model.VideoCategory

data class HomeUiState(
    val isLoading: Boolean = false,
    val categories: List<VideoCategory> = emptyList(),
    val error: String? = null
)