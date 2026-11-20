package com.neighbortoolshare.core.checklist.domain

object ChecklistRules {
    val PICKUP_REQUIRED: Set<ChecklistPhotoSlot> = setOf(
        ChecklistPhotoSlot.FRONT,
        ChecklistPhotoSlot.SIDE,
        ChecklistPhotoSlot.SERIAL_OR_LABEL,
        ChecklistPhotoSlot.ACCESSORIES,
    )

    val RETURN_REQUIRED: Set<ChecklistPhotoSlot> = PICKUP_REQUIRED + ChecklistPhotoSlot.DAMAGE_CLOSEUP

    fun isSatisfied(
        photos: List<ChecklistPhoto>,
        required: Set<ChecklistPhotoSlot>,
    ): Boolean {
        val present = photos.map { it.slot }.toSet()
        return required.all { it in present }
    }

    fun missingSlots(
        photos: List<ChecklistPhoto>,
        required: Set<ChecklistPhotoSlot>,
    ): Set<ChecklistPhotoSlot> {
        val present = photos.map { it.slot }.toSet()
        return required - present
    }
}
