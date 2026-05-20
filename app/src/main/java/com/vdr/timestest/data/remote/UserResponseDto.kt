package com.vdr.timestest.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class UserResponseDto(
    val items: List<UserDto>
)
