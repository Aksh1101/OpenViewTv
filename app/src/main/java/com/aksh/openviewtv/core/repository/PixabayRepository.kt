package com.aksh.openviewtv.core.repository


import com.aksh.openviewtv.core.model.Video
import com.aksh.openviewtv.core.network.api.PixabayApi
import com.aksh.openviewtv.core.network.mapper.toVideo
import javax.inject.Inject

class PixabayVideoRepository @Inject constructor(
    private val api: PixabayApi
) : VideoRepository {

    override suspend fun searchVideos(
        query: String
    ): List<Video> {

        return api.searchVideos(query)
            .hits
            .map {
                it.toVideo()
            }
    }
}