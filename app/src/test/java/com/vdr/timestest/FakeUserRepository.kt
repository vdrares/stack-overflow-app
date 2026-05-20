package com.vdr.timestest

import com.vdr.timestest.data.repository.UserRepository
import com.vdr.timestest.domain.model.User

class FakeUserRepository: UserRepository {
    var getTopUsersResult: Result<List<User>> = Result.success(emptyList())
    val followingUpdates = mutableListOf<Pair<Long, Boolean>>()

    override suspend fun getTopUsers(): Result<List<User>> = getTopUsersResult

    override suspend fun updateFollowingState(userId: Long, isFollowing: Boolean) {
        followingUpdates.add(userId to isFollowing)
    }
}