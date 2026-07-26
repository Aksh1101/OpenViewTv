package com.aksh.openviewtv.core.network.mapper

import com.aksh.openviewtv.core.model.Video
import com.aksh.openviewtv.core.network.dto.PixabayVideoDto

fun PixabayVideoDto.toVideo(): Video {

    val bestVideoUrl =
        videos.large?.url
            ?: videos.medium?.url
            ?: videos.small?.url
            ?: videos.tiny?.url

    val thumbnail =
        videos.large?.thumbnail
            ?: videos.medium?.thumbnail
            ?: videos.small?.thumbnail
            ?: videos.tiny?.thumbnail
            ?: ""

    return Video(
        id = id.toString(),
        title = tags.substringBefore(",").trim()
            .replaceFirstChar { it.uppercase() },
        description = tags,
        source = user,
        thumbnailUrl = thumbnail,
        videoUrl = bestVideoUrl
    )
}