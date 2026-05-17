package com.neighbortoolshare.core.catalog

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.catalog.domain.ItemMedia
import com.neighbortoolshare.core.catalog.domain.ItemMediaRules
import org.junit.Test

class ItemMediaRulesTest {
    @Test
    fun fewerThanTwo_incomplete() {
        val media = listOf(
            ItemMedia("1", "item", "a", 0, true),
        )
        assertThat(ItemMediaRules.isComplete(media)).isFalse()
    }

    @Test
    fun twoPhotos_complete() {
        val media = listOf(
            ItemMedia("1", "item", "a", 0, true),
            ItemMedia("2", "item", "b", 1, false),
        )
        assertThat(ItemMediaRules.isComplete(media)).isTrue()
    }
}
