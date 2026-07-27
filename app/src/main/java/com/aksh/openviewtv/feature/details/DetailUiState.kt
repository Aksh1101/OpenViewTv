package com.aksh.openviewtv.feature.details

import com.aksh.openviewtv.core.model.Video

data class DetailsUiState(
    val isLoading: Boolean = true,
    val video: Video? = null,
    val error: String? = null
)