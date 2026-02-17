package com.neighbortoolshare.core.demo.domain

/**
 * Linked demo experiences that share one mock source of truth.
 */
enum class DemoProfile(val storageKey: String) {
    BORROWER("borrower"),
    LENDER("lender"),
    ADMIN("admin"),
    NEIGHBORHOOD("neighborhood");

    companion object {
        fun fromStorageKey(key: String?): DemoProfile? =
            entries.firstOrNull { it.storageKey == key }
    }
}
