package com.neighbortoolshare.core.catalog.domain

data class ItemMedia(
    val id: String,
    val itemId: String,
    val uriOrAssetKey: String,
    val sortOrder: Int,
    val isCover: Boolean,
)

object ItemMediaRules {
    const val MIN_PHOTOS = 2
    fun isComplete(media: List<ItemMedia>): Boolean = media.size >= MIN_PHOTOS
}
