package com.neighbortoolshare.core.booking

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.booking.domain.BookingStatus
import com.neighbortoolshare.core.booking.domain.BookingTransitions
import org.junit.Test

class BookingTransitionsTest {
    @Test
    fun pending_toConfirmed_allowed() {
        assertThat(
            BookingTransitions.canTransition(BookingStatus.PENDING, BookingStatus.CONFIRMED),
        ).isTrue()
    }

    @Test
    fun draft_toActive_notAllowed() {
        assertThat(
            BookingTransitions.canTransition(BookingStatus.DRAFT, BookingStatus.ACTIVE),
        ).isFalse()
    }
}
