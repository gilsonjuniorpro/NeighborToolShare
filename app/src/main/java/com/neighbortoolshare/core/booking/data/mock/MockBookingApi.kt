package com.neighbortoolshare.core.booking.data.mock

import com.neighbortoolshare.core.booking.domain.Booking
import com.neighbortoolshare.core.booking.domain.BookingRepository
import com.neighbortoolshare.core.booking.domain.BookingStatus
import com.neighbortoolshare.core.booking.domain.BookingTransitions
import com.neighbortoolshare.core.booking.domain.CreateBookingRequest
import com.neighbortoolshare.core.booking.domain.ExtendBookingRequest
import com.neighbortoolshare.core.booking.domain.ExtendBookingRules
import com.neighbortoolshare.core.catalog.domain.PlatformFeeCalculator
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.IdGenerator
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import java.time.temporal.ChronoUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockBookingApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
    private val idGenerator: IdGenerator,
) : BookingRepository {
    @Volatile
    private var bookings: List<Booking> = emptyList()

    fun clear() {
        bookings = emptyList()
    }

    override suspend fun createBooking(request: CreateBookingRequest): AppResult<Booking> {
        if (request.endAt.isBefore(request.startAt) || request.endAt == request.startAt) {
            return AppResult.failure(AppError.Validation(message = "End must be after start", field = "endAt"))
        }
        val existing = bookings.firstOrNull { it.idempotencyKey == request.idempotencyKey }
        if (existing != null) {
            return AppResult.success(existing)
        }
        val days = ChronoUnit.DAYS.between(request.startAt, request.endAt).coerceAtLeast(1)
        val rental = Money(request.dailyPriceMinor * days, request.currencyCode)
        val fee = PlatformFeeCalculator.feeFor(rental)
        val booking = Booking(
            id = idGenerator.next("booking"),
            itemId = request.itemId,
            borrowerUserId = request.borrowerUserId,
            lenderUserId = request.lenderUserId,
            status = BookingStatus.PENDING,
            startAt = request.startAt,
            endAt = request.endAt,
            rentalTotal = rental,
            platformFee = fee,
            depositAmount = Money(request.depositMinor, request.currencyCode),
            idempotencyKey = request.idempotencyKey,
            messageToLender = request.messageToLender,
        )
        return simulator.run {
            bookings = bookings + booking
            booking
        }
    }

    override suspend fun getBooking(bookingId: String): AppResult<Booking> {
        val found = bookings.firstOrNull { it.id == bookingId }
            ?: return AppResult.failure(AppError.NotFound(resourceId = bookingId))
        return simulator.run { found }
    }

    override suspend fun listBookingsForBorrower(userId: String): AppResult<List<Booking>> =
        simulator.run { bookings.filter { it.borrowerUserId == userId } }

    override suspend fun listBookingsForLender(userId: String): AppResult<List<Booking>> =
        simulator.run { bookings.filter { it.lenderUserId == userId } }

    override suspend fun transition(bookingId: String, to: BookingStatus): AppResult<Booking> {
        val existing = bookings.firstOrNull { it.id == bookingId }
            ?: return AppResult.failure(AppError.NotFound(resourceId = bookingId))
        if (!BookingTransitions.canTransition(existing.status, to)) {
            return AppResult.failure(AppError.Domain.InvalidBookingTransition)
        }
        return simulator.run {
            val updated = existing.copy(status = to)
            bookings = bookings.map { if (it.id == bookingId) updated else it }
            updated
        }
    }

    override suspend fun extendBooking(request: ExtendBookingRequest): AppResult<Booking> {
        val existing = bookings.firstOrNull { it.id == request.bookingId }
            ?: return AppResult.failure(AppError.NotFound(resourceId = request.bookingId))
        if (!ExtendBookingRules.canRequest(existing, request.newEndAt, request.requesterUserId)) {
            return AppResult.failure(AppError.Validation(message = "Cannot extend booking", field = "newEndAt"))
        }
        return simulator.run {
            val updated = existing.copy(endAt = request.newEndAt)
            bookings = bookings.map { if (it.id == request.bookingId) updated else it }
            updated
        }
    }
}
