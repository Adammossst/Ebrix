package com.adamchaniago0025.ebrix.session

expect class SessionManager {

    fun saveLogin(userId: Int)

    fun isLoggedIn(): Boolean

    fun logout()

    fun getUserId(): Int
}