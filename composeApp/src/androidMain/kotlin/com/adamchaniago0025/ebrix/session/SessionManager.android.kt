package com.adamchaniago0025.ebrix.session

import android.content.Context

actual class SessionManager(
    private val context: Context
) {

    private val prefs =
        context.getSharedPreferences(
            "E_BRIX_PREFS",
            Context.MODE_PRIVATE
        )

    actual fun saveLogin(userId: Int) {

        prefs.edit()
            .putBoolean("IS_LOGGED_IN", true)
            .putInt("LOGGED_IN_USER_ID", userId)
            .apply()
    }

    actual fun isLoggedIn(): Boolean {

        return prefs.getBoolean(
            "IS_LOGGED_IN",
            false
        )
    }

    actual fun logout() {

        prefs.edit()
            .clear()
            .apply()
    }

    actual fun getUserId(): Int {

        return prefs.getInt(
            "LOGGED_IN_USER_ID",
            -1
        )
    }
}