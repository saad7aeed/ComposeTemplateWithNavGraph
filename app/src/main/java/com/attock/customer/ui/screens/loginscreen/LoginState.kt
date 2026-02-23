package com.attock.customer.ui.screens.loginscreen

import com.attock.customer.domain.model.login.SignInResponse

data class LoginState(
    val isLoading: Boolean = false,
    var loginResponse: SignInResponse? = null,
    val error: String? = null
)