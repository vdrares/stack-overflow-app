package com.vdr.timestest.data.repository

import com.vdr.timestest.data.local.UserPreferencesDataSource
import com.vdr.timestest.data.remote.UserRemoteDataSource
import com.vdr.timestest.domain.model.User
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val remoteDataSource: UserRemoteDataSource,
    private val preferencesDataSource: UserPreferencesDataSource,
): UserRepository {
    override suspend fun getTopUsers(): Result<List<User>> = runCatching {
        val users = remoteDataSource.fetchTopUsers()
        val followingIds = preferencesDataSource.getFollowingUserIds()
        users.map { it.copy(isFollowing = it.id in followingIds) }
    }

    override suspend fun updateFollowingState(userId: Long, isFollowing: Boolean) {
        preferencesDataSource.updateFollowingState(userId, isFollowing)
    }
}