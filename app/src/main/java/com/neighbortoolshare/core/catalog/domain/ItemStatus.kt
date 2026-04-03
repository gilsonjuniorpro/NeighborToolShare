package com.neighbortoolshare.core.catalog.domain

enum class ItemStatus {
    DRAFT,
    PUBLISHED,
    PAUSED,
    BORROWED,
    IN_DISPUTE,
    ARCHIVED,
    ;

    companion object {
        fun fromStorage(value: String): ItemStatus =
            entries.firstOrNull { it.name.equals(value, ignoreCase = true) } ?: DRAFT
    }
}
