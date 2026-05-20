package com.vdr.timestest.domain.model

data class User(
    val id: Long,
    val displayName: String,
    val reputation: Long,
    val profileImageUrl: String?,
    val isFollowing: Boolean = false,
)
