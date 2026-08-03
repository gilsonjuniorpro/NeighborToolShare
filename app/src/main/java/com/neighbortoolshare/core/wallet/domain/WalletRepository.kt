package com.neighbortoolshare.core.wallet.domain

import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.result.AppResult

interface WalletRepository {
    suspend fun getBalance(userId: String): AppResult<WalletBalance>
    suspend fun requestPayout(userId: String, amount: Money): AppResult<WalletBalance>
}
