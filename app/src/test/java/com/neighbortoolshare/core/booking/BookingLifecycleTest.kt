package com.neighbortoolshare.core.booking

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.booking.domain.BookingLifecycle
import com.neighbortoolshare.core.booking.domain.BookingStatus
import org.junit.Test

class BookingLifecycleTest {
    @Test
    fun happyPath_confirmedToCompleted() {
        assertThat(BookingLifecycle.markReadyForPickup(BookingStatus.CONFIRMED))
            .isEqualTo(BookingStatus.READY_FOR_PICKUP)
        assertThat(BookingLifecycle.startActive(BookingStatus.READY_FOR_PICKUP))
            .isEqualTo(BookingStatus.ACTIVE)
        assertThat(BookingLifecycle.markReturnPending(BookingStatus.ACTIVE))
            .isEqualTo(BookingStatus.RETURN_PENDING)
        assertThat(BookingLifecycle.complete(BookingStatus.RETURN_PENDING))
            .isEqualTo(BookingStatus.COMPLETED)
    }

    @Test
    fun rejectsIllegalJump() {
        assertThat(BookingLifecycle.complete(BookingStatus.PENDING)).isNull()
    }
}
