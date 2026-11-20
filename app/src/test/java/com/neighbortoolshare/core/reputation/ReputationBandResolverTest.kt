package com.neighbortoolshare.core.reputation

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.reputation.domain.ReputationBand
import com.neighbortoolshare.core.reputation.domain.ReputationBandResolver
import com.neighbortoolshare.core.reputation.domain.ReputationScore
import org.junit.Test

class ReputationBandResolverTest {
    @Test
    fun newBorrower_staysNew() {
        val band = ReputationBandResolver.resolve(
            ReputationScore("u1", score = 5.0, completedLoans = 1, disputeRate = 0.0),
        )
        assertThat(band).isEqualTo(ReputationBand.NEW)
    }

    @Test
    fun highScore_isTopLender() {
        val band = ReputationBandResolver.resolve(
            ReputationScore("u2", score = 4.9, completedLoans = 12, disputeRate = 0.02),
        )
        assertThat(band).isEqualTo(ReputationBand.TOP_LENDER)
    }
}
