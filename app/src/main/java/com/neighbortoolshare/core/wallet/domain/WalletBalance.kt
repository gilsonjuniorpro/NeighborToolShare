package com.neighbortoolshare.core.wallet.domain

import com.neighbortoolshare.core.money.Money

data class WalletBalance(
    val userId: String,
    val available: Money,
    val pendingPayout: Money,
)
