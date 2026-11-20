package com.neighbortoolshare.core.neighborhood.data.mock

import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.neighborhood.domain.NeighborhoodGroup
import com.neighbortoolshare.core.neighborhood.domain.NeighborhoodRepository
import com.neighbortoolshare.core.result.AppResult
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockNeighborhoodApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
) : NeighborhoodRepository {
    private val groups = listOf(
        NeighborhoodGroup(
            id = "ng-riverside",
            name = "Riverside Tool Circle",
            cityLabel = "Riverside",
            memberCount = 48,
            trustHint = "Verified neighbors with strong return rates",
        ),
        NeighborhoodGroup(
            id = "ng-hillside",
            name = "Hillside Makers",
            cityLabel = "Hillside",
            memberCount = 27,
            trustHint = "Weekend DIY focus and low dispute rate",
        ),
    )

    override suspend fun listGroups(): AppResult<List<NeighborhoodGroup>> = simulator.run { groups }
}
