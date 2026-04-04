package com.neighbortoolshare.core.catalog.domain

enum class ItemCategory(val storageKey: String) {
    DRILL("drill"),
    LADDER("ladder"),
    SEWING_MACHINE("sewing_machine"),
    SAW("saw"),
    VACUUM("vacuum"),
    GENERATOR("generator"),
    CAMPING("camping"),
    OTHER("other"),
    ;

    companion object {
        fun fromStorage(value: String): ItemCategory =
            entries.firstOrNull { it.storageKey.equals(value, ignoreCase = true) } ?: OTHER
    }
}
