package com.vacation.tripinmind.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val uuid: String = "",
    val username: String = "",
    val email: String = "",
    val photoUrl: String? = null,
    val createdAt: Long? = null,
    val updatedAt: Long? = null,
    val shareCode: String = ""
)