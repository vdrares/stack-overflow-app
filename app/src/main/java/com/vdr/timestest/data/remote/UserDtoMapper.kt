package com.vdr.timestest.data.remote

import com.vdr.timestest.domain.model.User

fun UserDto.toDomain(): User = User(
    id = userId,
    displayName = displayName,
    reputation = reputation,
    profileImageUrl = profileImage
)