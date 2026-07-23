package com.aksh.openviewtv.core.model

data class Video(
    val id: String,
    val title: String,
    val description: String,
    val source: String,
    val thumbnailUrl: String?,
    val videoUrl: String?
)