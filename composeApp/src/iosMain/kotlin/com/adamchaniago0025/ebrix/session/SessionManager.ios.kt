package com.adamchaniago0025.ebrix.session

import platform.Foundation.NSUserDefaults

actual class SessionManager {

    private val prefs = NSUserDefaults.standardUserDefaults

    actual fun saveLogin(userId: Int) {
        prefs.setBool(true, "IS_LOGGED_IN")
        prefs.setInteger(userId.toLong(), "LOGGED_IN_USER_ID")
    }

    actual fun isLoggedIn(): Boolean {
        return prefs.boolForKey("IS_LOGGED_IN")
    }

    actual fun logout() {
        prefs.removeObjectForKey("IS_LOGGED_IN")
        prefs.removeObjectForKey("LOGGED_IN_USER_ID")
    }

    actual fun getUserId(): Int {
        return prefs.integerForKey("LOGGED_IN_USER_ID").toInt()
    }
}