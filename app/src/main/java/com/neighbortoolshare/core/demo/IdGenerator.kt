package com.neighbortoolshare.core.demo

import java.util.concurrent.atomic.AtomicLong
import javax.inject.Inject
import javax.inject.Singleton

interface IdGenerator {
    fun next(prefix: String): String
    fun reset()
}

@Singleton
class SequentialIdGenerator @Inject constructor() : IdGenerator {
    private val sequence = AtomicLong(1L)

    override fun next(prefix: String): String =
        "$prefix-${sequence.getAndIncrement()}"

    override fun reset() {
        sequence.set(1L)
    }
}
