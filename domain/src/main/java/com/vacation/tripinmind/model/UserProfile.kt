package com.vacation.tripinmind.model

data class UserProfile(
    val uuid: String = "",
    val username: String = "",
    val email: String = "",
    val photoUrl: String? = null,
    val createdAt: Long? = null,
    val updatedAt: Long? = null,
    val shareCode: String = ""
)