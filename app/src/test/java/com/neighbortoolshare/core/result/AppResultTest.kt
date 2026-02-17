package com.neighbortoolshare.core.result

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class AppResultTest {
    @Test
    fun map_transformsSuccess() {
        val result = AppResult.success(2).map { it * 3 }
        assertThat(result.getOrNull()).isEqualTo(6)
    }

    @Test
    fun map_preservesFailure() {
        val error = AppError.Domain.ItemUnavailable
        val result: AppResult<Int> = AppResult.failure(error).map { it }
        assertThat(result.errorOrNull()).isEqualTo(error)
    }

    @Test
    fun flatMap_chainsSuccess() {
        val result = AppResult.success(5).flatMap { AppResult.success(it + 1) }
        assertThat(result.getOrNull()).isEqualTo(6)
    }

    @Test
    fun flatMap_shortCircuitsOnFailure() {
        val result = AppResult.failure(AppError.Domain.SlotConflict)
            .flatMap<Int> { AppResult.success(1) }
        assertThat(result.errorOrNull()).isEqualTo(AppError.Domain.SlotConflict)
    }
}
