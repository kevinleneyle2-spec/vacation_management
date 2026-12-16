package com.vacation.tripinmind.signup.intent

sealed class SignUpIntent {
    data class CreateAccount(val username: String, val email: String, val password: String) : SignUpIntent()
}