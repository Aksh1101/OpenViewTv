package com.aksh.openviewtv.core.network.dto


import com.google.gson.annotations.SerializedName

data class PixabayVideoDto(

    val id: Long,

    val tags: String,

    val duration: Int,

    val user: String,

    @SerializedName("picture_id")
    val pictureId: String,

    val videos: VideoFilesDto
)