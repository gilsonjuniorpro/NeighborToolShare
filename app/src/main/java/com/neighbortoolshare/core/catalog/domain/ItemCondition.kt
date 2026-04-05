package com.neighbortoolshare.core.catalog.domain

enum class ItemCondition {
    NEW,
    LIKE_NEW,
    GOOD,
    FAIR,
    ;

    companion object {
        fun fromStorage(value: String): ItemCondition =
            entries.firstOrNull { it.name.equals(value, ignoreCase = true) } ?: GOOD
    }
}
