package com.attock.customer.domain.repository

import com.attock.customer.domain.model.login.SignInResponse

interface CoinRepository {
    suspend fun getLogin(url: String): SignInResponse
}