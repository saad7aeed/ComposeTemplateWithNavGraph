package com.attock.customer.common.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(
    // Context
    var _context: Context,
) {
    var pref: SharedPreferences

    // Editor for Shared preferences
    var editor: SharedPreferences.Editor

    // Shared pref mode
    var PRIVATE_MODE = 0

    /**
     * Create login session
     *
     * @param id is identification number of record data in database
     * @param name of user
     * @param work is title or role in company
     * @param about is simple description of user
     * @param username is a account id for credential
     * @param token is a secret key which generated from id and username
     */


    fun saveIsLogIn(isLogIn: Boolean) {
        editor.remove(IS_LOGIN)
        editor.putBoolean(IS_LOGIN, isLogIn)
        editor.commit()
    }

    fun logoutUser() {


        // Clearing all data from Shared Preferences
        editor.remove(IS_LOGIN)
        editor.clear()
        editor.commit()
    }

    val isLoggedIn: Boolean
        get() = pref.getBoolean(IS_LOGIN, false)

    companion object {
        // Shared pref file name
        private const val PREF_NAME = "SPF_PREF"

        // All Shared Preferences Keys
        private const val IS_LOGIN = "IsLoggedIn"
    }

    init {
        pref = _context.getSharedPreferences(PREF_NAME, PRIVATE_MODE)
        editor = pref.edit()
        editor.apply()
    }
}