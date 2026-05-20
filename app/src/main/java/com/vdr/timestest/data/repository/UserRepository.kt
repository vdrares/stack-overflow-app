package com.vdr.timestest.data.repository

import com.vdr.timestest.domain.model.User

interface UserRepository {
    suspend fun getTopUsers(): Result<List<User>>
    suspend fun updateFollowingState(userId: Long, isFollowing: Boolean)
}