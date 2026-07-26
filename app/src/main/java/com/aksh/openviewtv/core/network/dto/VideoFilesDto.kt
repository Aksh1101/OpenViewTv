package com.aksh.openviewtv.core.network.dto



data class VideoFilesDto(

    val large: VideoFileDto?,

    val medium: VideoFileDto?,

    val small: VideoFileDto?,

    val tiny: VideoFileDto?
)