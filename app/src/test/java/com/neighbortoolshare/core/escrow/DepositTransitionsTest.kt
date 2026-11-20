package com.neighbortoolshare.core.escrow

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.escrow.domain.DepositStatus
import com.neighbortoolshare.core.escrow.domain.DepositTransitions
import org.junit.Test

class DepositTransitionsTest {
    @Test
    fun held_toReleased_allowed() {
        assertThat(
            DepositTransitions.canTransition(DepositStatus.HELD, DepositStatus.RELEASED),
        ).isTrue()
    }

    @Test
    fun authorized_toReleased_notAllowed() {
        assertThat(
            DepositTransitions.canTransition(DepositStatus.AUTHORIZED, DepositStatus.RELEASED),
        ).isFalse()
    }
}
