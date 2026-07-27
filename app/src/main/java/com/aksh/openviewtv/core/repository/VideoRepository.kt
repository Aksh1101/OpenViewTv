package com.aksh.openviewtv.core.repository


import com.aksh.openviewtv.core.model.Video
import com.aksh.openviewtv.core.model.VideoCategory

interface VideoRepository {

    suspend fun searchVideos(query: String): List<Video>

    suspend fun getCategories(): List<VideoCategory>

    suspend fun getVideo(videoId: String): Video?

}

