package com.neighbortoolshare.core.catalog.domain

import com.neighbortoolshare.core.money.Money

data class Pricing(
    val itemId: String,
    val rates: Map<BillingPeriod, Money>,
    val currencyCode: String = Money.DEFAULT_CURRENCY_CODE,
) {
    fun rateFor(period: BillingPeriod): Money? = rates[period]
}
