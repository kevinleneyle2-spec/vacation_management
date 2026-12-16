package com.vacation.tripinmind.login.intent

sealed class LoginIntent {
    data class Login(val email: String, val password: String) : LoginIntent()
    object GuestConnexion : LoginIntent()
}