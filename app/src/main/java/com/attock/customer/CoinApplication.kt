package com.attock.customer

import android.app.Application
import com.attock.customer.common.utils.SessionManager
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class CoinApplication : Application() {

    companion object {
        lateinit var instance: Application
        lateinit var sessionManager: SessionManager
    }

    override fun onCreate() {
        super.onCreate()
        initialize()
    }

    private fun initialize() {
        instance = this
        sessionManager = SessionManager(applicationContext)
    }
}