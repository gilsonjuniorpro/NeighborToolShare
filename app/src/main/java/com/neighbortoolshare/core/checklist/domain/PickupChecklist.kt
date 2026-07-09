package com.neighbortoolshare.core.checklist.domain

data class ChecklistPhoto(
    val slot: ChecklistPhotoSlot,
    val uriOrDemoKey: String,
)

data class PickupChecklist(
    val bookingId: String,
    val photos: List<ChecklistPhoto> = emptyList(),
    val borrowerConfirmed: Boolean = false,
    val lenderConfirmed: Boolean = false,
) {
    fun isComplete(required: Set<ChecklistPhotoSlot> = ChecklistRules.PICKUP_REQUIRED): Boolean =
        ChecklistRules.isSatisfied(photos, required) && borrowerConfirmed && lenderConfirmed
}
