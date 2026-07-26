package com.aksh.openviewtv.core.network.dto


data class PixabayVideoResponse(
    val total: Int,
    val totalHits: Int,
    val hits: List<PixabayVideoDto>
)