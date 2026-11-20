package com.neighbortoolshare.core.checklist

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.checklist.domain.ChecklistPhoto
import com.neighbortoolshare.core.checklist.domain.ChecklistPhotoSlot
import com.neighbortoolshare.core.checklist.domain.ChecklistRules
import com.neighbortoolshare.core.checklist.domain.PickupChecklist
import com.neighbortoolshare.core.checklist.domain.ReturnChecklist
import org.junit.Test

class ChecklistRulesTest {
    @Test
    fun pickup_requiresFourSlotsAndBothConfirmations() {
        val photos = ChecklistRules.PICKUP_REQUIRED.map {
            ChecklistPhoto(it, "demo-$it")
        }
        val incomplete = PickupChecklist("b1", photos)
        assertThat(incomplete.isComplete()).isFalse()
        val complete = incomplete.copy(borrowerConfirmed = true, lenderConfirmed = true)
        assertThat(complete.isComplete()).isTrue()
    }

    @Test
    fun return_withDamage_requiresCloseup() {
        val photos = ChecklistRules.PICKUP_REQUIRED.map {
            ChecklistPhoto(it, "demo-$it")
        }
        val damaged = ReturnChecklist(
            bookingId = "b1",
            photos = photos,
            borrowerConfirmed = true,
            lenderConfirmed = true,
            damageReported = true,
        )
        assertThat(damaged.isComplete()).isFalse()
        val withCloseup = damaged.copy(
            photos = photos + ChecklistPhoto(ChecklistPhotoSlot.DAMAGE_CLOSEUP, "dmg"),
        )
        assertThat(withCloseup.isComplete()).isTrue()
    }
}
