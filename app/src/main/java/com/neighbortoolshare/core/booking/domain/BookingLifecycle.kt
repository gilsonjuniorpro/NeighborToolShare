package com.neighbortoolshare.core.booking.domain

object BookingLifecycle {
    fun markReadyForPickup(status: BookingStatus): BookingStatus? =
        if (BookingTransitions.canTransition(status, BookingStatus.READY_FOR_PICKUP)) {
            BookingStatus.READY_FOR_PICKUP
        } else {
            null
        }

    fun startActive(status: BookingStatus): BookingStatus? =
        if (BookingTransitions.canTransition(status, BookingStatus.ACTIVE)) {
            BookingStatus.ACTIVE
        } else {
            null
        }

    fun markReturnPending(status: BookingStatus): BookingStatus? =
        if (BookingTransitions.canTransition(status, BookingStatus.RETURN_PENDING)) {
            BookingStatus.RETURN_PENDING
        } else {
            null
        }

    fun complete(status: BookingStatus): BookingStatus? =
        if (BookingTransitions.canTransition(status, BookingStatus.COMPLETED)) {
            BookingStatus.COMPLETED
        } else {
            null
        }
}
