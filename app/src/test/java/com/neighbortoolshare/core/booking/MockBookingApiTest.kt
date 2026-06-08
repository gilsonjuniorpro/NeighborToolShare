package com.neighbortoolshare.core.booking

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.booking.data.mock.MockBookingApi
import com.neighbortoolshare.core.booking.domain.BookingStatus
import com.neighbortoolshare.core.booking.domain.CreateBookingRequest
import com.neighbortoolshare.core.demo.DemoApiConfig
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.SequentialIdGenerator
import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import java.time.Instant

class MockBookingApiTest {
    private lateinit var api: MockBookingApi

    @Before
    fun setUp() {
        val config = DemoApiConfig().apply { latencyMillis = 0L }
        api = MockBookingApi(
            simulator = DemoNetworkSimulator(config),
            idGenerator = SequentialIdGenerator(),
        )
    }

    @Test
    fun createBooking_computesRentalAndFee() = runTest {
        val result = api.createBooking(sampleRequest(idempotencyKey = "k1"))
        val booking = (result as AppResult.Success).value
        assertThat(booking.status).isEqualTo(BookingStatus.PENDING)
        assertThat(booking.rentalTotal.amountMinor).isEqualTo(5000L)
        assertThat(booking.platformFee.amountMinor).isEqualTo(600L)
        assertThat(booking.depositAmount.amountMinor).isEqualTo(8000L)
    }

    @Test
    fun createBooking_isIdempotent() = runTest {
        val first = (api.createBooking(sampleRequest(idempotencyKey = "same")) as AppResult.Success).value
        val second = (api.createBooking(sampleRequest(idempotencyKey = "same")) as AppResult.Success).value
        assertThat(second.id).isEqualTo(first.id)
    }

    @Test
    fun transition_rejectsIllegalMove() = runTest {
        val booking = (api.createBooking(sampleRequest(idempotencyKey = "t1")) as AppResult.Success).value
        val result = api.transition(booking.id, BookingStatus.COMPLETED)
        assertThat(result).isInstanceOf(AppResult.Failure::class.java)
        assertThat((result as AppResult.Failure).error)
            .isEqualTo(AppError.Domain.InvalidBookingTransition)
    }

    private fun sampleRequest(idempotencyKey: String) = CreateBookingRequest(
        itemId = "tool-1",
        borrowerUserId = "user-ava",
        lenderUserId = "user-marcus",
        startAt = Instant.parse("2026-06-10T12:00:00Z"),
        endAt = Instant.parse("2026-06-12T12:00:00Z"),
        dailyPriceMinor = 2500,
        depositMinor = 8000,
        idempotencyKey = idempotencyKey,
    )
}
