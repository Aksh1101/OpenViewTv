package com.aksh.openviewtv.core.network.dto

import com.google.gson.annotations.SerializedName


data class VideoFileDto(
    @SerializedName("url")
    val url: String,

    @SerializedName("width")
    val width: Int,

    @SerializedName("height")
    val height: Int,

    @SerializedName("size")
    val size: Long,

    @SerializedName("thumbnail")
    val thumbnail: String
)