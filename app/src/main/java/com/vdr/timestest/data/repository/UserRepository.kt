package com.vdr.timestest.data.repository

import com.vdr.timestest.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun getTopUsers(): Flow<Result<List<User>>>
    suspend fun setFollowed(userId: Long, followed: Boolean)
}