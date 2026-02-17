package com.neighbortoolshare.core.time

import java.time.Clock
import java.time.Instant
import java.time.ZoneId
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Injectable clock for deterministic tests and demo scenario control.
 */
interface ClockProvider {
    fun now(): Instant
    fun zoneId(): ZoneId
}

@Singleton
class SystemClockProvider @Inject constructor() : ClockProvider {
    private val clock: Clock = Clock.systemDefaultZone()

    override fun now(): Instant = clock.instant()

    override fun zoneId(): ZoneId = clock.zone
}

/** Mutable clock used by demo scenarios and unit tests. */
class FakeClockProvider(
    private var instant: Instant,
    private var zoneId: ZoneId = ZoneId.of("America/New_York"),
) : ClockProvider {
    override fun now(): Instant = instant

    override fun zoneId(): ZoneId = zoneId

    fun advanceBySeconds(seconds: Long) {
        instant = instant.plusSeconds(seconds)
    }

    fun set(instant: Instant) {
        this.instant = instant
    }
}
