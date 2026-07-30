package com.neighbortoolshare.core.reputation.domain

import com.neighbortoolshare.core.result.AppResult

interface ReputationRepository {
    suspend fun getScore(userId: String): AppResult<ReputationScore>
}
