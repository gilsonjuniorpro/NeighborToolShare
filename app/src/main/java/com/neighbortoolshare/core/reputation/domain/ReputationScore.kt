package com.neighbortoolshare.core.reputation.domain

data class ReputationScore(
    val userId: String,
    val score: Double,
    val completedLoans: Int,
    val disputeRate: Double,
)
