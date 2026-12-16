package com.vacation.tripinmind.data.mapper

import com.vacation.tripinmind.data.local.model.UserProfileEntity
import com.vacation.tripinmind.data.remote.model.UserProfileDto
import com.vacation.tripinmind.model.UserProfile

fun UserProfile.toDto(): UserProfileDto {
    return UserProfileDto(
        uuid = uuid,
        username = username,
        email = email,
        photoUrl = photoUrl,
        createdAt = createdAt,
        updatedAt = updatedAt,
        shareCode = shareCode
    )
}

fun UserProfile.toEntity(): UserProfileEntity {
    return UserProfileEntity(
        uuid = uuid,
        username = username,
        email = email,
        photoUrl = photoUrl,
        createdAt = createdAt,
        updatedAt = updatedAt,
        shareCode = shareCode
    )
}

fun UserProfileDto.toDomain(): UserProfile {
    return UserProfile(
        uuid = uuid,
        username = username,
        email = email,
        photoUrl = photoUrl,
        createdAt = createdAt,
        updatedAt = updatedAt,
        shareCode = shareCode
    )
}

fun UserProfileEntity.toDomain(): UserProfile {
    return UserProfile(
        uuid = uuid,
        username = username,
        email = email,
        photoUrl = photoUrl,
        createdAt = createdAt,
        updatedAt = updatedAt,
        shareCode = shareCode
    )
}