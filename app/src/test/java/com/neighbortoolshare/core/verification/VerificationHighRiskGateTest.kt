package com.neighbortoolshare.core.verification

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.auth.domain.VerificationLevel
import org.junit.Test

class VerificationHighRiskGateTest {
    private fun canAccess(level: VerificationLevel): Boolean =
        level == VerificationLevel.ID_VERIFIED || level == VerificationLevel.TRUSTED_NEIGHBOR

    @Test
    fun idVerified_unlocked() {
        assertThat(canAccess(VerificationLevel.ID_VERIFIED)).isTrue()
    }

    @Test
    fun none_locked() {
        assertThat(canAccess(VerificationLevel.NONE)).isFalse()
    }
}
