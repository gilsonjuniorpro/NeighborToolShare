package com.neighbortoolshare.core.escrow.domain

object DepositTransitions {
    private val allowed = mapOf(
        DepositStatus.AUTHORIZED to setOf(DepositStatus.HELD, DepositStatus.DISPUTED),
        DepositStatus.HELD to setOf(
            DepositStatus.RELEASED,
            DepositStatus.PARTIALLY_RETAINED,
            DepositStatus.FULLY_RETAINED,
            DepositStatus.DISPUTED,
        ),
        DepositStatus.DISPUTED to setOf(
            DepositStatus.RELEASED,
            DepositStatus.PARTIALLY_RETAINED,
            DepositStatus.FULLY_RETAINED,
        ),
        DepositStatus.RELEASED to emptySet(),
        DepositStatus.PARTIALLY_RETAINED to emptySet(),
        DepositStatus.FULLY_RETAINED to emptySet(),
    )

    fun canTransition(from: DepositStatus, to: DepositStatus): Boolean =
        allowed[from]?.contains(to) == true
}
