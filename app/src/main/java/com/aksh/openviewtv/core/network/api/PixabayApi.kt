package com.aksh.openviewtv.core.network.api


import com.aksh.openviewtv.core.network.dto.PixabayVideoResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface PixabayApi {

    @GET("videos/")
    suspend fun searchVideos(
        @Query("q") query: String,
        @Query("per_page") perPage: Int = 20
    ): PixabayVideoResponse
}