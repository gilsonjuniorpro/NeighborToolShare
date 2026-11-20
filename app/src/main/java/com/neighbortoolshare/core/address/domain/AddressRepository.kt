package com.neighbortoolshare.core.address.domain

import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.flow.Flow

interface AddressRepository {
    fun observeAddresses(userId: String): Flow<List<Address>>
    suspend fun listSeededPins(): AppResult<List<Address>>
    suspend fun saveAddress(userId: String, address: Address): AppResult<Address>
    fun privacyView(address: Address, bookingConfirmed: Boolean): AddressPrivacyView
}
