package com.aksh.openviewtv.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aksh.openviewtv.core.data.HomeCategories
import com.aksh.openviewtv.core.model.Video
import com.aksh.openviewtv.core.model.VideoCategory
import com.aksh.openviewtv.core.repository.VideoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: VideoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHome()
    }

    private fun loadHome() {

        viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }

            try {

                val categories = coroutineScope {

                    HomeCategories.categories
                        .map { category ->

                            async {

                                VideoCategory(
                                    title = category.title,
                                    videos = repository.searchVideos(category.query)
                                )

                            }

                        }
                        .awaitAll()

                }

                _uiState.value = HomeUiState(
                    isLoading = false,
                    categories = categories
                )

            } catch (e: Exception) {

                _uiState.value = HomeUiState(
                    isLoading = false,
                    error = e.message ?: "Something went wrong"
                )

            }

        }

    }

    private val _selectedVideo = MutableStateFlow<Video?>(null)
    val selectedVideo: StateFlow<Video?> = _selectedVideo

    fun selectVideo(video: Video) {
        _selectedVideo.value = video
    }
}