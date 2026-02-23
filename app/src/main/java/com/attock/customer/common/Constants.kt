package com.attock.customer.common

import androidx.viewbinding.BuildConfig

object Constants {

    const val BASE_URL =
        "http://58.65.161.73:8080/RaadAPIMobile/"
    val SHOW_CONSOLE_LOGS = BuildConfig.DEBUG


    const val USER_AUTHENTICATE = BASE_URL + "Login/User/Login/json?UserID="

}