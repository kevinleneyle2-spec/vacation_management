package com.vacation.tripinmind.data.remote.model

import kotlinx.serialization.Serializable
import java.sql.Timestamp

@Serializable
data class UserProfileDto(
    val uuid: String = "",
    val username: String = "",
    val email: String = "",
    val photoUrl: String? = null,
    val createdAt: Long? = null,
    val updatedAt: Long? = null,
    val shareCode: String = ""
)