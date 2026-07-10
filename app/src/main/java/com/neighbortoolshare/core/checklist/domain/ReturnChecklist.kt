package com.neighbortoolshare.core.checklist.domain

data class ReturnChecklist(
    val bookingId: String,
    val photos: List<ChecklistPhoto> = emptyList(),
    val borrowerConfirmed: Boolean = false,
    val lenderConfirmed: Boolean = false,
    val damageReported: Boolean = false,
) {
    fun isComplete(required: Set<ChecklistPhotoSlot> = ChecklistRules.RETURN_REQUIRED): Boolean {
        val slots = if (damageReported) required else ChecklistRules.PICKUP_REQUIRED
        return ChecklistRules.isSatisfied(photos, slots) && borrowerConfirmed && lenderConfirmed
    }
}
