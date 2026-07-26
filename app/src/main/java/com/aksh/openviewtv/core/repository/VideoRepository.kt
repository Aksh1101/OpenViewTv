package com.aksh.openviewtv.core.repository


import com.aksh.openviewtv.core.model.Video

interface VideoRepository {

    suspend fun searchVideos(
        query: String
    ): List<Video>

}