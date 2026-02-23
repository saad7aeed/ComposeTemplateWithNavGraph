package com.attock.customer.data.remote


import com.attock.customer.domain.model.login.SignInResponse
import retrofit2.http.GET
import retrofit2.http.Url

interface ApiService {

    @GET
    suspend fun loginApi(
        @Url url: String,
    ): SignInResponse
}