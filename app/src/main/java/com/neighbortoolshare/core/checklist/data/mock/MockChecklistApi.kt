package com.neighbortoolshare.core.checklist.data.mock

import com.neighbortoolshare.core.checklist.domain.ChecklistRepository
import com.neighbortoolshare.core.checklist.domain.PickupChecklist
import com.neighbortoolshare.core.checklist.domain.ReturnChecklist
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.result.AppResult
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockChecklistApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
) : ChecklistRepository {
    @Volatile
    private var pickups: Map<String, PickupChecklist> = emptyMap()

    @Volatile
    private var returns: Map<String, ReturnChecklist> = emptyMap()

    fun clear() {
        pickups = emptyMap()
        returns = emptyMap()
    }

    override suspend fun getPickup(bookingId: String): AppResult<PickupChecklist> =
        simulator.run { pickups[bookingId] ?: PickupChecklist(bookingId) }

    override suspend fun savePickup(checklist: PickupChecklist): AppResult<PickupChecklist> =
        simulator.run {
            pickups = pickups + (checklist.bookingId to checklist)
            checklist
        }

    override suspend fun getReturn(bookingId: String): AppResult<ReturnChecklist> =
        simulator.run { returns[bookingId] ?: ReturnChecklist(bookingId) }

    override suspend fun saveReturn(checklist: ReturnChecklist): AppResult<ReturnChecklist> =
        simulator.run {
            returns = returns + (checklist.bookingId to checklist)
            checklist
        }
}
