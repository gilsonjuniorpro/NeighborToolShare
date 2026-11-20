package com.neighbortoolshare.core.reputation.data.mock

import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.reputation.domain.ReputationRepository
import com.neighbortoolshare.core.reputation.domain.ReputationScore
import com.neighbortoolshare.core.result.AppResult
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockReputationApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
) : ReputationRepository {
    private val seed = mapOf(
        "user-ava" to ReputationScore("user-ava", 4.6, 8, 0.04),
        "user-marcus" to ReputationScore("user-marcus", 4.85, 21, 0.02),
        "user-admin" to ReputationScore("user-admin", 5.0, 0, 0.0),
    )

    override suspend fun getScore(userId: String): AppResult<ReputationScore> =
        simulator.run {
            seed[userId] ?: ReputationScore(userId, 0.0, 0, 0.0)
        }
}
