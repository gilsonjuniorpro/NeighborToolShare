package com.neighbortoolshare.core.booking.domain

object BookingTransitions {
    private val allowed: Map<BookingStatus, Set<BookingStatus>> = mapOf(
        BookingStatus.DRAFT to setOf(BookingStatus.PENDING, BookingStatus.CANCELLED),
        BookingStatus.PENDING to setOf(BookingStatus.CONFIRMED, BookingStatus.CANCELLED),
        BookingStatus.CONFIRMED to setOf(BookingStatus.READY_FOR_PICKUP, BookingStatus.CANCELLED),
        BookingStatus.READY_FOR_PICKUP to setOf(BookingStatus.ACTIVE, BookingStatus.CANCELLED),
        BookingStatus.ACTIVE to setOf(BookingStatus.RETURN_PENDING, BookingStatus.DISPUTED, BookingStatus.CANCELLED),
        BookingStatus.RETURN_PENDING to setOf(BookingStatus.COMPLETED, BookingStatus.DISPUTED),
        BookingStatus.DISPUTED to setOf(BookingStatus.COMPLETED, BookingStatus.CANCELLED),
        BookingStatus.COMPLETED to emptySet(),
        BookingStatus.CANCELLED to emptySet(),
    )

    fun canTransition(from: BookingStatus, to: BookingStatus): Boolean =
        allowed[from]?.contains(to) == true
}
