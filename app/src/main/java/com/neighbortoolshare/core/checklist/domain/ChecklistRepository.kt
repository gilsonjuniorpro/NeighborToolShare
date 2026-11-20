package com.neighbortoolshare.core.checklist.domain

import com.neighbortoolshare.core.result.AppResult

interface ChecklistRepository {
    suspend fun getPickup(bookingId: String): AppResult<PickupChecklist>
    suspend fun savePickup(checklist: PickupChecklist): AppResult<PickupChecklist>
    suspend fun getReturn(bookingId: String): AppResult<ReturnChecklist>
    suspend fun saveReturn(checklist: ReturnChecklist): AppResult<ReturnChecklist>
}
