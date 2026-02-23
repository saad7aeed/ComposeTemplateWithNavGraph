package com.attock.customer.data.repository

import com.attock.customer.data.remote.ApiService
import com.attock.customer.domain.model.login.SignInResponse
import com.attock.customer.domain.repository.CoinRepository
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val api: ApiService
) : CoinRepository {
    override suspend fun getLogin(url:String): SignInResponse {
        return api.loginApi(url)
    }
}