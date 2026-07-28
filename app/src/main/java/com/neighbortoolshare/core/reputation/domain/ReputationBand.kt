package com.neighbortoolshare.core.reputation.domain

enum class ReputationBand {
    NEW,
    GOOD_NEIGHBOR,
    TRUSTED,
    TOP_LENDER,
}

object ReputationBandResolver {
    fun resolve(score: ReputationScore): ReputationBand = when {
        score.completedLoans < 3 -> ReputationBand.NEW
        score.score >= 4.7 && score.disputeRate <= 0.05 -> ReputationBand.TOP_LENDER
        score.score >= 4.3 && score.disputeRate <= 0.1 -> ReputationBand.TRUSTED
        else -> ReputationBand.GOOD_NEIGHBOR
    }
}
